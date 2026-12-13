package com.breakinblocks.neovitae.datagen.content;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.advancement.BloodMendingCraftedTrigger;
import com.breakinblocks.neovitae.common.advancement.CatalystTransmuteTrigger;
import com.breakinblocks.neovitae.common.advancement.ImperfectRitualActivatedTrigger;
import com.breakinblocks.neovitae.common.advancement.NVCriteriaTriggers;
import com.breakinblocks.neovitae.common.advancement.RitualActivatedTrigger;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.breakinblocks.neovitae.common.datacomponent.SpiritusType;
import com.breakinblocks.neovitae.common.item.NVItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class NVAdvancements extends AdvancementSubProvider {

    public NVAdvancements(BootstrapContext<Advancement> output) {
        super(output);
    }

    @Override
    public void generate() {
        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/weak_blood_orb"))
                .display(NVItems.ORB_APPRENTICE.get(), title("apprentice_blood_orb"), description("apprentice_blood_orb"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_orb", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ORB_APPRENTICE.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/apprentice_blood_orb");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/weak_blood_orb"))
                .display(NVItems.ARCANE_SCRIBE_TOOL.get(), title("arcane_scribe"), description("arcane_scribe"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_scribe", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ARCANE_SCRIBE_TOOL.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/arcane_scribe");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/master_blood_orb"))
                .display(NVItems.ORB_ARCHMAGE.get(), title("archmage_blood_orb"), description("archmage_blood_orb"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_orb", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ORB_ARCHMAGE.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/archmage_blood_orb");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/transmute_ruina"))
                .display(NVItems.SPIRITUS_INVICTUS_CATALYST.get(), title("aspectum_omnia"), description("aspectum_omnia"), AdvancementType.CHALLENGE, true, true, true)
                .addCriterion("ruina", transmute(SpiritusType.RUINA))
                .addCriterion("nihilum", transmute(SpiritusType.NIHILUM))
                .addCriterion("vindicta", transmute(SpiritusType.VINDICTA))
                .addCriterion("invictus", transmute(SpiritusType.INVICTUS))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/aspectum_omnia");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_vitae"))
                .display(NVBlocks.ATHANOR_BLOCK.item().get(), title("athanor"), description("athanor"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_athanor", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.ATHANOR_BLOCK.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/athanor");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/hellfire_forge"))
                .display(NVItems.TABULA_ROBUR.get(), title("blood_mending"), description("blood_mending"), AdvancementType.GOAL, true, true, false)
                .addCriterion("craft", bloodMending())
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/blood_mending");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/transcendent_blood_orb"))
                .display(NVItems.BLOOD_SWEAT_AND_TEARS.get(), title("blood_sweat_and_tears"), description("blood_sweat_and_tears"), AdvancementType.CHALLENGE, true, true, true)
                .addCriterion("get_record", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.BLOOD_SWEAT_AND_TEARS.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/blood_sweat_and_tears");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/first_ritual"))
                .display(NVItems.RAW_SPIRITUS_CRYSTAL_ITEM.get(), title("crystallum_fractura"), description("crystallum_fractura"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("activate", ritual("neovitae:crystallum_fractura"))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/crystallum_fractura");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/hellfire_forge"))
                .display(NVItems.DEMONITE_RAW.get(), title("demonite"), description("demonite"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_demonite", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.DEMONITE_RAW.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/demonite");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/first_ritual"))
                .display(NVBlocks.MASTER_RITUAL_STONE.item().get(), title("edge_of_hidden_realm"), description("edge_of_hidden_realm"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("activate", ritual("neovitae:simple_dungeon"))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/edge_of_hidden_realm");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/master_ritual_stone"))
                .display(NVBlocks.MASTER_RITUAL_STONE.item().get(), title("first_ritual"), description("first_ritual"), AdvancementType.GOAL, true, true, false)
                .addCriterion("activate", ritual())
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/first_ritual");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_rasa"))
                .display(NVItems.SIGIL_DIVINATION.get(), title("first_sigil"), description("first_sigil"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_sigil", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SIGIL_DIVINATION.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/first_sigil");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/spiritus_gem_petty"))
                .display(NVBlocks.HELLFIRE_FORGE.item().get(), title("hellfire_forge"), description("hellfire_forge"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_forge", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.HELLFIRE_FORGE.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/hellfire_forge");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/demonite"))
                .display(NVItems.HELLFORGED_INGOT.get(), title("hellforged_ingot"), description("hellforged_ingot"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("get_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.HELLFORGED_INGOT.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/hellforged_ingot");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/ritual_diviner"))
                .display(NVBlocks.IMPERFECT_RITUAL_STONE.item().get(), title("imperfect_ritual"), description("imperfect_ritual"), AdvancementType.TASK, true, false, false)
                .addCriterion("activate", imperfectRitual())
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/imperfect_ritual");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_vitae"))
                .display(NVBlocks.INCENSE_ALTAR.item().get(), title("incense_altar"), description("incense_altar"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_altar", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.INCENSE_ALTAR.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/incense_altar");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/apprentice_blood_orb"))
                .display(NVItems.ORB_MAGICIAN.get(), title("magician_blood_orb"), description("magician_blood_orb"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_orb", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ORB_MAGICIAN.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/magician_blood_orb");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/magician_blood_orb"))
                .display(NVItems.ORB_MASTER.get(), title("master_blood_orb"), description("master_blood_orb"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_orb", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ORB_MASTER.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/master_blood_orb");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/first_ritual"))
                .display(NVBlocks.MASTER_RITUAL_STONE.item().get(), title("master_of_ceremonies"), description("master_of_ceremonies"), AdvancementType.CHALLENGE, true, true, true)
                .addCriterion("suffering", ritual("neovitae:well_of_suffering"))
                .addCriterion("dungeon", ritual("neovitae:simple_dungeon"))
                .addCriterion("crystallum_fractura", ritual("neovitae:crystallum_fractura"))
                .addCriterion("lava", ritual("neovitae:lava"))
                .addCriterion("meteor", ritual("neovitae:meteor"))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/master_of_ceremonies");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/ritual_diviner"))
                .display(NVBlocks.MASTER_RITUAL_STONE.item().get(), title("master_ritual_stone"), description("master_ritual_stone"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_stone", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.MASTER_RITUAL_STONE.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/master_ritual_stone");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/first_ritual"))
                .display(NVBlocks.MASTER_RITUAL_STONE.item().get(), title("meteor"), description("meteor"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("activate", ritual("neovitae:meteor"))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/meteor");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/first_sigil"))
                .display(NVItems.RITUAL_DIVINER.get(), title("ritual_diviner"), description("ritual_diviner"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_diviner", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.RITUAL_DIVINER.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/ritual_diviner");

        Advancement.Builder.advancement()
                .rootDisplay(NVBlocks.ARA_VITAE.item().get(), title("root"), description("root"), Identifier.withDefaultNamespace("block/nether_bricks"), AdvancementType.TASK, true, true, false)
                .addCriterion("get_ara_vitae", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.ARA_VITAE.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/root");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/root"))
                .display(NVItems.ORB_WEAK.get(), title("self_sacrifice"), description("self_sacrifice"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_orb", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ORB_WEAK.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/self_sacrifice");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/hellfire_forge"))
                .display(NVItems.SENTIENT_PLATE.get(), title("sentient_armor"), description("sentient_armor"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_armor", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SENTIENT_PLATE.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/sentient_armor");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/sentient_armor"))
                .display(NVItems.SENTIENT_PLATE.get(), title("sentient_evolution"), description("sentient_evolution"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("activate", ritual("neovitae:armour_evolve"))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/sentient_evolution");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/spiritus_gem_petty"))
                .display(NVItems.SENTIENT_SWORD.get(), title("sentient_sword"), description("sentient_sword"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_sword", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SENTIENT_SWORD.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/sentient_sword");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/first_ritual"))
                .display(NVBlocks.MASTER_RITUAL_STONE.item().get(), title("serenade_of_nether"), description("serenade_of_nether"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("activate", ritual("neovitae:lava"))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/serenade_of_nether");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/root"))
                .display(NVItems.MONSTER_SOUL_RAW.get(), title("spiritus"), description("spiritus"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_soul", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.MONSTER_SOUL_RAW.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/spiritus");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/spiritus_gem_lesser"))
                .display(NVItems.SPIRITUS_GEM_COMMON.get(), title("spiritus_gem_common"), description("spiritus_gem_common"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_gem", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SPIRITUS_GEM_COMMON.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/spiritus_gem_common");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/spiritus_gem_greater"))
                .display(NVItems.SPIRITUS_GEM_GRAND.get(), title("spiritus_gem_grand"), description("spiritus_gem_grand"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("get_gem", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SPIRITUS_GEM_GRAND.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/spiritus_gem_grand");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/spiritus_gem_common"))
                .display(NVItems.SPIRITUS_GEM_GREATER.get(), title("spiritus_gem_greater"), description("spiritus_gem_greater"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_gem", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SPIRITUS_GEM_GREATER.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/spiritus_gem_greater");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/spiritus_gem_petty"))
                .display(NVItems.SPIRITUS_GEM_LESSER.get(), title("spiritus_gem_lesser"), description("spiritus_gem_lesser"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_gem", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SPIRITUS_GEM_LESSER.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/spiritus_gem_lesser");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/spiritus"))
                .display(NVItems.SPIRITUS_GEM_PETTY.get(), title("spiritus_gem_petty"), description("spiritus_gem_petty"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_gem", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.SPIRITUS_GEM_PETTY.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/spiritus_gem_petty");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_spiritus"))
                .display(NVItems.TABULA_AETHEREA.get(), title("tabula_aetherea"), description("tabula_aetherea"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("get_slate", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.TABULA_AETHEREA.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/tabula_aetherea");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_robur"))
                .display(NVItems.TABULA_ANIMATA.get(), title("tabula_animata"), description("tabula_animata"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_slate", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.TABULA_ANIMATA.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/tabula_animata");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/weak_blood_orb"))
                .display(NVItems.TABULA_RASA.get(), title("tabula_rasa"), description("tabula_rasa"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_slate", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.TABULA_RASA.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/tabula_rasa");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_rasa"))
                .display(NVItems.TABULA_ROBUR.get(), title("tabula_robur"), description("tabula_robur"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_slate", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.TABULA_ROBUR.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/tabula_robur");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_animata"))
                .display(NVItems.TABULA_SPIRITUS.get(), title("tabula_spiritus"), description("tabula_spiritus"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_slate", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.TABULA_SPIRITUS.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/tabula_spiritus");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/weak_blood_orb"))
                .display(NVBlocks.TABULA_VITAE.item().get(), title("tabula_vitae"), description("tabula_vitae"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_table", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.TABULA_VITAE.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/tabula_vitae");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/tabula_spiritus"))
                .display(NVBlocks.TELEPOSER.item().get(), title("teleposer"), description("teleposer"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_teleposer", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.TELEPOSER.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/teleposer");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/archmage_blood_orb"))
                .display(NVItems.ORB_TRANSCENDENT.get(), title("transcendent_blood_orb"), description("transcendent_blood_orb"), AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("get_orb", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ORB_TRANSCENDENT.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/transcendent_blood_orb");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/transmute_ruina"))
                .display(NVItems.SPIRITUS_INVICTUS_CATALYST.get(), title("transmute_invictus"), description("transmute_invictus"), AdvancementType.TASK, true, false, false)
                .addCriterion("transmute", transmute(SpiritusType.INVICTUS))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/transmute_invictus");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/transmute_ruina"))
                .display(NVItems.SPIRITUS_NIHILUM_CATALYST.get(), title("transmute_nihilum"), description("transmute_nihilum"), AdvancementType.TASK, true, false, false)
                .addCriterion("transmute", transmute(SpiritusType.NIHILUM))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/transmute_nihilum");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/crystallum_fractura"))
                .display(NVItems.SPIRITUS_RUINA_CATALYST.get(), title("transmute_ruina"), description("transmute_ruina"), AdvancementType.TASK, true, false, false)
                .addCriterion("transmute", transmute(SpiritusType.RUINA))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/transmute_ruina");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/transmute_ruina"))
                .display(NVItems.SPIRITUS_VINDICTA_CATALYST.get(), title("transmute_vindicta"), description("transmute_vindicta"), AdvancementType.TASK, true, false, false)
                .addCriterion("transmute", transmute(SpiritusType.VINDICTA))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/transmute_vindicta");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/hellfire_forge"))
                .display(NVBlocks.VAS_MALEFICUM.item().get(), title("vas_maleficum"), description("vas_maleficum"), AdvancementType.GOAL, true, true, false)
                .addCriterion("get_crucible", InventoryChangeTrigger.TriggerInstance.hasItems(NVBlocks.VAS_MALEFICUM.item().get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/vas_maleficum");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/root"))
                .display(NVItems.ORB_WEAK.get(), title("weak_blood_orb"), description("weak_blood_orb"), AdvancementType.TASK, true, false, false)
                .addCriterion("get_orb", InventoryChangeTrigger.TriggerInstance.hasItems(NVItems.ORB_WEAK.get()))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/weak_blood_orb");

        Advancement.Builder.advancement()
                .parent(NeoVitae.rl("neovitae/first_ritual"))
                .display(NVBlocks.MASTER_RITUAL_STONE.item().get(), title("well_of_suffering"), description("well_of_suffering"), AdvancementType.GOAL, true, true, false)
                .addCriterion("activate", ritual("neovitae:well_of_suffering"))
                .sendsTelemetryEvent()
                .save(this.output, NeoVitae.MODID + ":neovitae/well_of_suffering");
    }

    private static Component title(String name) {
        return Component.translatable("advancements.neovitae." + name + ".title");
    }

    private static Component description(String name) {
        return Component.translatable("advancements.neovitae." + name + ".description");
    }

    private static Criterion<RitualActivatedTrigger.TriggerInstance> ritual() {
        return NVCriteriaTriggers.RITUAL_ACTIVATED.get().createCriterion(new RitualActivatedTrigger.TriggerInstance(Optional.empty(), Optional.empty()));
    }

    private static Criterion<RitualActivatedTrigger.TriggerInstance> ritual(String ritualId) {
        return NVCriteriaTriggers.RITUAL_ACTIVATED.get().createCriterion(new RitualActivatedTrigger.TriggerInstance(Optional.empty(), Optional.of(ritualId)));
    }

    private static Criterion<ImperfectRitualActivatedTrigger.TriggerInstance> imperfectRitual() {
        return NVCriteriaTriggers.IMPERFECT_RITUAL_ACTIVATED.get().createCriterion(new ImperfectRitualActivatedTrigger.TriggerInstance(Optional.empty(), Optional.empty()));
    }

    private static Criterion<CatalystTransmuteTrigger.TriggerInstance> transmute(SpiritusType aspect) {
        return NVCriteriaTriggers.CATALYST_TRANSMUTE.get().createCriterion(new CatalystTransmuteTrigger.TriggerInstance(Optional.empty(), Optional.of(aspect)));
    }

    private static Criterion<BloodMendingCraftedTrigger.TriggerInstance> bloodMending() {
        return NVCriteriaTriggers.BLOOD_MENDING_CRAFTED.get().createCriterion(new BloodMendingCraftedTrigger.TriggerInstance(Optional.empty()));
    }
}
