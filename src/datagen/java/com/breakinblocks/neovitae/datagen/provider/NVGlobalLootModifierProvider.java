package com.breakinblocks.neovitae.datagen.provider;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.loot.GlobalLootModifiers;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class NVGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public NVGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, NeoVitae.MODID);
    }

    @Override
    protected void start() {
        add("smelting", new GlobalLootModifiers.SmeltingModifier(hasTool(), IGlobalLootModifier.DEFAULT_PRIORITY));
        add("voiding", new GlobalLootModifiers.VoidingModifier(hasTool(), IGlobalLootModifier.DEFAULT_PRIORITY));
    }

    private static Optional<Holder<LootItemCondition>> hasTool() {
        return Optional.of(Holder.direct(MatchTool.toolMatches(ItemPredicate.Builder.item()).build()));
    }
}
