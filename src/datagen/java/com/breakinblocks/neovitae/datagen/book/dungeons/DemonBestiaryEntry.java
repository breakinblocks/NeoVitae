package com.breakinblocks.neovitae.datagen.book.dungeons;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookEntityPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class DemonBestiaryEntry extends EntryProvider {

    public DemonBestiaryEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Bestiary");
        this.pageText("Some of the creatures behind a dungeon seal will chase you. Others are content to shoot from across the room. Learn their attacks and check which trophies they can drop.");

        // --- Slime of Vitae ---
        addMob("slime_vitae", "neovitae:slime_vitae", "Slime of Vitae", 0.4f,
                "A blood-red Slime of Vitae slows what it touches. When it dies, it gives nearby creatures Instant Damage II. Other Slimes of Vitae are spared. It resists magic damage, so bring a physical weapon. Four small slimes close together can merge into a larger one.");

        // --- Daemonium Cruoris ---
        addMob("cruoris", "neovitae:daemonium_cruoris", "Daemonium Cruoris", 0.5f,
                "The [#](8B0000)Blood Demon[#]() has 30 HP. Watch for its claw swipes in close quarters and a running leap if you back away.\\\n\\\n[#](2E8B57)Drops[#](): Gore-Clotted Fang, Tainted Flesh, Rotten Flesh");

        // --- Daemonium Pestis ---
        addMob("pestis", "neovitae:daemonium_pestis", "Daemonium Pestis", 0.5f,
                "The [#](2E8B57)Pestilence Spider[#]() has 30 HP. Its fang bite and shadow lunge both inflict Poison II for five seconds.\\\n\\\n[#](2E8B57)Drops[#](): Venomgland Sac, Tainted Flesh, Spider Eye, String");

        // --- Daemonium Rancoris ---
        addMob("rancoris", "neovitae:daemonium_rancoris", "Daemonium Rancoris", 0.4f,
                "The [#](4A0080)Spite Phantom[#]() has 45 HP. Its spectral bolt slows one target. Watch the ground under your feet for its stronger ectoplasmic burst.\\\n\\\n[#](2E8B57)Drops[#](): Ectoplasmic Residue, Tainted Flesh, Arrows, Bone");

        // --- Daemonium Animaris ---
        addMob("animaris", "neovitae:daemonium_animaris", "Daemonium Animaris", 0.6f,
                "The [#](4A0080)Soul Wraith[#]() has 30 HP. It flies through walls and charges through its target.\\\n\\\n[#](2E8B57)Drops[#](): Animus Mote, Phantom Membrane (rare)");

        // --- Daemonium Voraxis ---
        addMob("voraxis", "neovitae:daemonium_voraxis", "Daemonium Voraxis", 0.4f,
                "The [#](8B0000)Voracious Oni[#]() has 60 HP and 6 armor. Both slashes inflict Hunger II, and it recovers health as it attacks.\\\n\\\n[#](2E8B57)Drops[#](): Hollow Gut, Tainted Flesh, Leather, Raw Demonite (rare)");

        // --- Daemonium Corrodis ---
        addMob("corrodis", "neovitae:daemonium_corrodis", "Daemonium Corrodis", 0.35f,
                "The [#](8B0000)Wither Knight[#]() has 100 HP and 15 armor. Its sweep, double sweep and slam can all inflict Wither. The slam can also give you Weakness.\\\n\\\n[#](2E8B57)Drops[#](): Blight Marrow, Raw Demonite, Tainted Flesh, Bone, Wither Skeleton Skull (rare)");

        // --- Daemonium Ignis ---
        addMob("ignis", "neovitae:daemonium_ignis", "Daemonium Ignis", 0.3f,
                "The [#](8B0000)Fire Demon[#]() fights with fireballs, ground slams and rapid sword strikes. A sword combo starts with Slowness V and can set you on fire.\\\n\\\n[#](2E8B57)Drops[#](): Cinder Heart Fragment, Tainted Flesh, Raw Demonite, Blaze Rod (rare)");

        // --- Daemonium Fervidis ---
        addMob("fervidis", "neovitae:daemonium_fervidis", "Daemonium Fervidis", 0.3f,
                "The [#](B8860B)Undying Brute[#]() has 150 HP. Step clear of its leaping smash. When it takes its bear stance, wait before attacking. For 2.5 seconds it has Resistance III and heals 5 HP each time a hit lands.\\\n\\\n[#](2E8B57)Drops[#](): Revenant Plate, Gore-Clotted Fang (rare), Raw Demonite, Tainted Flesh, Gold Ingot");

        // --- Daemonium Doloris ---
        addMob("doloris", "neovitae:daemonium_doloris", "Daemonium Doloris", 0.3f,
                "The [#](4A0080)Wendigo of Pain[#]() has 200 HP. Below half health it can add a third combo and a ghost howl to its slashes and leap slams.\\\n\\\nThe [#](8B0000)Foreman[#]() is a Doloris with 600 HP, 25 attack damage and 16 armor. Open his chamber with a Mine Entrance Key. He drops two to four Mine Dungeon Keys.\\\n\\\n[#](2E8B57)Drops[#](): Frozen Marrow Shard, Ectoplasmic Residue (rare), Raw Demonite, Tainted Flesh, Ice");

        // --- Daemonium Glaciaris ---
        addMob("glaciaris", "neovitae:daemonium_glaciaris", "Daemonium Glaciaris", 0.25f,
                "The [#](4A0080)Ice Colossus[#]() has 250 HP. Its beam and ice bursts slow you. When snow and sparks flare around it in its defensive move, it heals 20 HP. In its mist phase, ordinary attacks can't damage it for nearly 20 seconds.\\\n\\\n[#](2E8B57)Drops[#](): Permafrost Core, Frozen Marrow Shard (rare), Raw Demonite, Blue Ice");
    }

    private void addMob(String id, String entityId, String name, float scale, String description) {
        this.page(id + "_entity", () -> BookEntityPageModel.create()
                .withEntityId(entityId)
                .withEntityName(name)
                .withScale(scale)
                .withText(this.context().pageText()));
        this.pageText(description);
    }

    @Override
    protected String entryName() {
        return "Bestiary";
    }

    @Override
    protected String entryDescription() {
        return "Recognize dungeon creatures by their attacks and trophies.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.GORE_CLOTTED_FANG.get());
    }

    @Override
    protected String entryId() {
        return "demon_bestiary";
    }
}
