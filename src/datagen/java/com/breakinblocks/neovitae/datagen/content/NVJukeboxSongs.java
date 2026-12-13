package com.breakinblocks.neovitae.datagen.content;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.NVSounds;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.JukeboxSong;

public class NVJukeboxSongs {
    public static final ResourceKey<JukeboxSong> BLOOD_SWEAT_AND_TEARS = ResourceKey.create(Registries.JUKEBOX_SONG, NeoVitae.rl("blood_sweat_and_tears"));

    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        context.register(BLOOD_SWEAT_AND_TEARS, new JukeboxSong(
                NVSounds.BLOOD_SWEAT_AND_TEARS_MUSIC,
                Component.translatable("jukebox_song.neovitae.blood_sweat_and_tears"),
                206.0F,
                1));
    }
}
