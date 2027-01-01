package com.breakinblocks.neovitae.datagen.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.entity.NVEntities;
import com.breakinblocks.neovitae.common.tag.NVTags;

import java.util.concurrent.CompletableFuture;

public class NVEntityTagProvider extends EntityTypeTagsProvider {

    public NVEntityTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, NeoVitae.MODID);
    }

    @Override
    protected NVTagAppender<EntityType<?>> tag(TagKey<EntityType<?>> tag) {
        return new NVTagAppender<>(super.tag(tag), BuiltInRegistries.ENTITY_TYPE);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(NVTags.Entities.TELEPOSE_BLACKLIST);

        tag(NVTags.Entities.NO_SACRIFICE)
                .add(NVEntities.NECROMANCY_SUMMON.get())
                .add(NVEntities.NECROMANCY_SUMMON_HUSK.get())
                .add(NVEntities.NECROMANCY_SUMMON_SKELETON.get())
                .add(NVEntities.NECROMANCY_SUMMON_STRAY.get());

        tag(NVTags.Entities.LOYAL_FRIENDS_BLACKLIST);

        getOrCreateRawBuilder(NVTags.Entities.VORTEX_BLACKLIST)
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "nightfox"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "trex"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "mini_player"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "baby_dragon"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "quokka"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "gremlin"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "direwolf"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("kindredspirits", "muaddib"));

        tag(NVTags.Entities.RITUAL_BOSS_BLACKLIST)
                .add(EntityTypes.ENDER_DRAGON)
                .add(EntityTypes.WITHER)
                .add(EntityTypes.WARDEN);

        getOrCreateRawBuilder(NVTags.Entities.NO_SENTIENT_TRAINING)
                .addOptionalElement(Identifier.fromNamespaceAndPath("dummmmmmy", "target_dummy"));

        tag(NVTags.Entities.WARD_RETRIEVABLE)
                .add(EntityTypes.TRIDENT);
        getOrCreateRawBuilder(NVTags.Entities.WARD_RETRIEVABLE)
                .addOptionalElement(Identifier.fromNamespaceAndPath("nautec", "neptunes_trident"));

        tag(NVTags.Entities.DENY_IMPRISONMENT)
                .add(EntityTypes.ENDER_DRAGON)
                .add(EntityTypes.WITHER)
                .add(EntityTypes.WARDEN);

        getOrCreateRawBuilder(NVTags.Entities.NEXUS_CUSTOM_DEATH_LOOT)
                .addOptionalElement(Identifier.fromNamespaceAndPath("thaumaturge", "wisp"));
    }
}
