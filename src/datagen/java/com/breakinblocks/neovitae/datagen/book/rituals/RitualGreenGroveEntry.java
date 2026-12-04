package com.breakinblocks.neovitae.datagen.book.rituals;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookMultiblockPageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.datagen.book.page.BookRitualInfoPageModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class RitualGreenGroveEntry extends EntryProvider {

    public RitualGreenGroveEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("multiblock", () -> BookMultiblockPageModel.create()
                .withMultiblockId(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "ritual/green_grove"))
                .withMultiblockName("Ritual of Overgrowth")
                .withText(this.context().pageText()));
        this.pageText("[#](2E8B57)Use your Diviner on the Master Ritual Stone to lay out this circle.[#]()");

        this.page("stats", () -> BookRitualInfoPageModel.create()
                .withText(RitualStatsHelper.generateStats("green_grove")));

        this.page("info", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Verdant Awakening");
        this.pageText("Plant crops or saplings in the 9x9x9 area above the Master Ritual Stone. The ritual speeds their growth and helps budding blocks produce mature crystal clusters. Use a [#](8B0000)Ritual Configurator[#]() to move the growing area over your garden.");

        this.page("spiritus_effects", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Spiritus Resonance");
        this.pageText("- [#](8B0000)Raw Spiritus[#](): Hastens the growth rate further."
                + "\n\n- [#](8B0000)Spiritus Invictus[#](): Hydrates nearby farmland, ensuring fertile soil."
                + "\n\n- [#](8B0000)Spiritus Ruina[#](): Afflicts nearby mobs with Plant Leech."
                + "\n\n- [#](8B0000)Spiritus Vindicta[#](): Raises the chance that each plant is grown."
                + "\n\n- [#](8B0000)Spiritus Nihilum[#](): Feeds [#](8B0000)Tau[#]() in range, so it ripens as "
                + "Strong Tau with no creature standing on it.");
    }

    @Override
    protected String entryName() {
        return "Ritual of Overgrowth";
    }

    @Override
    protected String entryDescription() {
        return "Suffuses the earth with life, hastening all growth.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.BONE_MEAL);
    }

    @Override
    protected String entryId() {
        return "ritual_green_grove";
    }
}
