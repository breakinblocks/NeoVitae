package com.breakinblocks.neovitae.datagen.provider;

import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.NVSounds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class NVSoundDefinitionsProvider extends SoundDefinitionsProvider {

    public NVSoundDefinitionsProvider(PackOutput output) {
        super(output, NeoVitae.MODID);
    }

    @Override
    public void registerSounds() {
        add(NVSounds.BLOOD_SWEAT_AND_TEARS_MUSIC, definition().with(nv("bloodsweatandtears").stream()));
        add(NVSounds.BLOOD_LAMP, definition().with(nv("blood_lamp")));
        add(NVSounds.BLOOD_ALTAR_AMBIENT, definition().with(nv("blood_altar_ambient")));
        add(NVSounds.BLOOD_ALTAR_CRAFT_START, definition().with(nv("blood_altar_craft_start")));
        add(NVSounds.BLOOD_ALTAR_CRAFT_COMPLETE, definition().with(nv("blood_altar_craft_complete")));
        add(NVSounds.BLOOD_ALTAR_FAIL, definition().with(nv("blood_altar_fail")));
        add(NVSounds.RITUAL_ACTIVATE, definition().with(nv("ritual_activate")));
        add(NVSounds.RITUAL_AMBIENT, definition().with(nv("ritual_ambient")));
        add(NVSounds.RITUAL_COMPLETE, definition().with(nv("ritual_complete")));
        add(NVSounds.OVERGROWTH, definition().with(nv("overgrowth")));
        add(NVSounds.ALCHEMY_ARRAY_ACTIVATE, definition().with(nv("alchemy_array_activate")));
        add(NVSounds.ALCHEMY_ARRAY_CRAFT, definition().with(nv("alchemy_array_craft")));
        add(NVSounds.HELLFIRE_FORGE_AMBIENT, definition().with(nv("hellfire_forge_ambient")));
        add(NVSounds.HELLFIRE_FORGE_CRAFT, definition().with(nv("hellfire_forge_craft")));
        add(NVSounds.HELLFIRE_FORGE_COMPLETE, definition().with(nv("hellfire_forge_complete")));
        add(NVSounds.ATHANOR_BUBBLE, definition().with(nv("athanor_bubble")));
        add(NVSounds.ATHANOR_COMPLETE, definition().with(nv("athanor_complete")));
        add(NVSounds.TABULA_VITAE_ACTIVATE, definition().with(nv("tabula_vitae_activate")));
        add(NVSounds.TABULA_VITAE_CRAFT, definition().with(nv("tabula_vitae_craft")));
        add(NVSounds.SANGUINE_CRAFTER_WORKING, definition().with(sound(Identifier.withDefaultNamespace("block/beacon/ambient")).pitch(0.7F).volume(0.6F)));
        add(NVSounds.TABULA_VITAE_COMPLETE, definition().with(nv("tabula_vitae_complete")));
        add(NVSounds.TELEPOSER_ACTIVATE, definition().with(nv("teleposer_activate")));
        add(NVSounds.TELEPOSER_ARRIVAL, definition().with(nv("teleposer_arrival")));
        add(NVSounds.BLOOD_SIPHON, definition().with(nv("blood_siphon"), nv("blood_siphon_2"), nv("blood_siphon_3"), nv("blood_siphon_4")));
        add(NVSounds.BLOOD_SHIELD_ABSORB, definition().with(nv("blood_shield_absorb")));
        add(NVSounds.SIGIL_ACTIVATE, definition().with(nv("sigil_activate")));
        add(NVSounds.SIGIL_TOGGLE_ON, definition().with(nv("sigil_toggle_on")));
        add(NVSounds.SIGIL_TOGGLE_OFF, definition().with(nv("sigil_toggle_off")));
        add(NVSounds.INCENSE_IGNITE, definition().with(nv("incense_ignite")));
        add(NVSounds.INCENSE_AMBIENT, definition().with(nv("incense_ambient")));
        add(NVSounds.BLOOD_TANK_FILL, definition().with(nv("tank_drain")));
        add(NVSounds.BLOOD_TANK_DRAIN, definition().with(nv("blood_tank_drain")));
        add(NVSounds.INSCRIPTION_TOOL_SCRIBE, definition().with(nv("inscription_tool_scribe")));
    }

    private static SoundDefinition.Sound nv(String path) {
        return sound(NeoVitae.rl(path));
    }
}
