package com.breakinblocks.neovitae.gametest;

import java.util.UUID;
import com.mojang.authlib.GameProfile;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.datacomponent.NVDataComponents;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.breakinblocks.neovitae.common.effect.NVMobEffects;
import com.breakinblocks.neovitae.common.registry.NVRegistries;
import com.breakinblocks.neovitae.common.sentient.SentientArmorAbilities;
import com.breakinblocks.neovitae.common.sentient.SentientHelper;
import com.breakinblocks.neovitae.common.sentient.SentientUpgrade;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.minecraft.gametest.framework.GameTest;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class SentientAbilitiesTests {
    private static ServerPlayer wearer(GameTestHelper helper) {
        ServerPlayer player = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "ArmorTester"));
        ItemStack chest = new ItemStack(NVItems.SENTIENT_PLATE.get());
        SentientHelper.setDefaultSentient(chest, helper.getLevel().registryAccess());
        chest.set(NVDataComponents.CURRENT_MAX_UPGRADE_POINTS, 1000);
        player.setItemSlot(EquipmentSlot.CHEST, chest);
        player.setItemSlot(EquipmentSlot.HEAD, new ItemStack(NVItems.SENTIENT_HELMET.get()));
        player.setItemSlot(EquipmentSlot.LEGS, new ItemStack(NVItems.SENTIENT_LEGGINGS.get()));
        player.setItemSlot(EquipmentSlot.FEET, new ItemStack(NVItems.SENTIENT_BOOTS.get()));
        player.setPos(helper.absoluteVec(new Vec3(2.5, 1, 2.5)));
        player.setNoGravity(true);
        return player;
    }

    private static Holder<SentientUpgrade> upgrade(GameTestHelper helper, String name) {
        return helper.getLevel().registryAccess().registryOrThrow(NVRegistries.Keys.SENTIENT_UPGRADES)
                .getHolderOrThrow(ResourceKey.create(NVRegistries.Keys.SENTIENT_UPGRADES, NeoVitae.rl(name)));
    }

    @GameTest(template = "empty_5x5x7", timeoutTicks = 40)
    public static void armorAbilities(GameTestHelper helper) {
        ServerPlayer player = wearer(helper);
        var chest = SentientHelper.getChest(player);
        helper.assertTrue(SentientArmorAbilities.toggleStep(player) == 0, "Untrained armor must refuse Step Assist");
        var jumps = Stats.CUSTOM.get(Stats.JUMP);
        player.getStats().increment(player, jumps, 20);
        player.getStats().increment(player, jumps, 10);
        helper.assertTrue(SentientArmorAbilities.toggleStep(player) == 0, "Training must count jumps, not cumulative statistics");
        player.getStats().increment(player, jumps, 10);
        helper.assertTrue(SentientArmorAbilities.toggleStep(player) == 1 && player.getAttributeValue(Attributes.STEP_HEIGHT) >= 1,
                "Forty jumps should unlock one-block steps");

        SentientHelper.applyExpToCap(player, upgrade(helper, "night_vision"), 200, true);
        SentientArmorAbilities.toggleVision(player);
        helper.assertTrue(player.hasEffect(MobEffects.NIGHT_VISION), "Toggling on should grant Night Vision");
        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 40));
        SentientArmorAbilities.toggleVision(player);
        helper.assertTrue(!player.hasEffect(MobEffects.NIGHT_VISION), "A shorter effect should leave the armor in control");
        SentientArmorAbilities.toggleVision(player);
        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 4000));
        SentientArmorAbilities.toggleVision(player);
        helper.assertTrue(player.getEffect(MobEffects.NIGHT_VISION).getDuration() == 4000, "Switching off should preserve a potion");

        SentientHelper.applyExpToCap(player, upgrade(helper, "fire_resist"), 30000, true);
        SentientHelper.applyExpToCap(player, upgrade(helper, "poison_resist"), 30000, true);
        SentientHelper.applyExpToCap(player, upgrade(helper, "wither_resist"), 80, true);
        player.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 3));
        SentientArmorAbilities.update(player);
        helper.assertTrue(!player.hasEffect(MobEffects.WITHER), "Wither Resistance V should cure Wither IV");
        player.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 3));
        SentientArmorAbilities.update(player);
        helper.assertTrue(player.hasEffect(MobEffects.WITHER), "Wither cure should respect its cooldown");
        helper.assertTrue(!player.hasEffect(MobEffects.FIRE_RESISTANCE) && SentientArmorAbilities.purify(player) == 0,
                "Ordinary chestplates should not receive Hellforged benefits");

        chest.set(NVDataComponents.HELLFORGED, true);
        SentientArmorAbilities.update(player);
        helper.assertTrue(player.hasEffect(MobEffects.FIRE_RESISTANCE), "Hellforged Ignis V should protect before catching fire");
        player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 600));
        SentientHelper.applyExpToCap(player, upgrade(helper, "poisoned_blood"), 1, true);
        player.addEffect(new MobEffectInstance(MobEffects.POISON, 100));
        player.addEffect(new MobEffectInstance(NVMobEffects.SOUL_FRAY, 100));
        helper.assertTrue(SentientArmorAbilities.purify(player) == 2 && !player.hasEffect(MobEffects.WEAKNESS)
                && player.hasEffect(MobEffects.NIGHT_VISION), "Cleanse eligible debuffs and preserve beneficial effects");
        player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 600));
        helper.assertTrue(SentientArmorAbilities.purify(player) == 0 && player.hasEffect(MobEffects.WEAKNESS), "Cleanse has a cooldown");
        helper.assertTrue(player.hasEffect(MobEffects.POISON) && player.hasEffect(NVMobEffects.SOUL_FRAY),
                "Purification must preserve Poisoned Blood and ritual penalties");
        player.removeEffect(MobEffects.NIGHT_VISION);
        SentientArmorAbilities.toggleVision(player);
        var respawned = wearer(helper);
        helper.assertTrue(respawned != player, "Respawn requires a distinct player");
        respawned.setItemSlot(EquipmentSlot.CHEST, chest.copy());
        SentientArmorAbilities.onClone(new PlayerEvent.Clone(respawned, player, true));
        respawned.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 3));
        respawned.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 600));
        SentientArmorAbilities.update(respawned);
        helper.assertTrue(respawned.hasEffect(MobEffects.NIGHT_VISION), "Night Vision should stay enabled after respawn");
        helper.assertTrue(respawned.getAttributeValue(Attributes.STEP_HEIGHT) >= 1, "Step Assist should stay enabled after respawn");
        helper.assertTrue(respawned.hasEffect(MobEffects.WITHER) && SentientArmorAbilities.purify(respawned) == 0
                && respawned.hasEffect(MobEffects.WEAKNESS),
                "Respawning must preserve both cure cooldowns");
        var returned = wearer(helper);
        returned.setItemSlot(EquipmentSlot.CHEST, chest.copy());
        returned.addEffect(new MobEffectInstance(player.getEffect(MobEffects.NIGHT_VISION)));
        SentientArmorAbilities.onClone(new PlayerEvent.Clone(returned, player, false));
        SentientArmorAbilities.toggleVision(returned);
        helper.assertTrue(!returned.hasEffect(MobEffects.NIGHT_VISION), "Switching off after End return should clear armor vision");
        player.setItemSlot(EquipmentSlot.FEET, ItemStack.EMPTY);
        SentientArmorAbilities.update(player);
        helper.assertTrue(player.getAttributeValue(Attributes.STEP_HEIGHT) < 1, "Breaking the set should remove Step Assist");
        helper.succeed();
    }
}
