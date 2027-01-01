package com.breakinblocks.neovitae.datagen.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.tag.NVTags;

import java.util.concurrent.CompletableFuture;

public class NVEntityTagProvider extends EntityTypeTagsProvider {

    public NVEntityTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, ExistingFileHelper existingFileHelper) {
        super(output, provider, NeoVitae.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(NVTags.Entities.TELEPOSE_BLACKLIST);

        tag(NVTags.Entities.LOYAL_FRIENDS_BLACKLIST);

        tag(NVTags.Entities.VORTEX_BLACKLIST)
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "nightfox"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "trex"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "mini_player"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "baby_dragon"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "quokka"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "gremlin"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "direwolf"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("kindredspirits", "muaddib"));

        tag(NVTags.Entities.RITUAL_BOSS_BLACKLIST)
                .add(EntityType.ENDER_DRAGON)
                .add(EntityType.WITHER)
                .add(EntityType.WARDEN);

        tag(NVTags.Entities.NO_SENTIENT_TRAINING)
                .addOptional(ResourceLocation.fromNamespaceAndPath("dummmmmmy", "target_dummy"));

        tag(NVTags.Entities.WARD_RETRIEVABLE)
                .add(EntityType.TRIDENT);
        getOrCreateRawBuilder(NVTags.Entities.WARD_RETRIEVABLE)
                .addOptionalElement(ResourceLocation.fromNamespaceAndPath("nautec", "neptunes_trident"));

        tag(NVTags.Entities.DENY_IMPRISONMENT)
                .add(EntityType.ENDER_DRAGON)
                .add(EntityType.WITHER)
                .add(EntityType.WARDEN);

        tag(NVTags.Entities.NEXUS_CUSTOM_DEATH_LOOT)
                .addOptional(ResourceLocation.fromNamespaceAndPath("thaumaturge", "wisp"));
    }
}
