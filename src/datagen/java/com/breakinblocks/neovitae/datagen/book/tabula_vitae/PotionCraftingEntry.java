package com.breakinblocks.neovitae.datagen.book.tabula_vitae;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.datagen.book.page.BookFlaskRecipePageModel;
import com.breakinblocks.neovitae.common.item.NVItems;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class PotionCraftingEntry extends EntryProvider {

    public PotionCraftingEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Alchemist's Craft");
        this.pageText("A hedge-witch may be content with a single potion. At the [#](8B0000)Tabula Vitae[#](), you can "
                + "put several effects in the same flask and take them together in one dose.");

        this.page("intro2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Before you start, seat a bound orb in the table and fill its owner's [#](4A0080)Anima[#](). The "
                + "table draws EV from the owner's Anima Network as it brews. Each recipe specifies the orb tier it needs.");

        this.page("flask", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Alchemy Flask");
        this.pageText("Offer a glass bottle and [#](8B0000)4,000 EV[#]() at a tier 1 [#](8B0000)Ara Vitae[#]() to make "
                + "an [#](8B0000)Alchemy Flask[#](). A full flask holds eight doses.");

        this.page("effects", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A golden carrot makes [#](8B0000)Night Vision[#](), a ghast tear makes "
                + "[#](8B0000)Regeneration[#](), and a pufferfish makes [#](8B0000)Water Breathing[#](). Each of "
                + "these brews also needs a Simple Catalyst.");

        this.page("refill", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Use a spent flask on a water source, water cauldron or tank that supplies water to rinse away "
                + "the old effects. Sneak if there are still doses inside. You can also craft the flask with a "
                + "water bucket.");

        this.page("splash_linger", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Add a Simple Catalyst and gunpowder to make a [#](8B0000)Throwable Alchemy Flask[#](). For a "
                + "[#](8B0000)Lingering Alchemy Flask[#](), use a Simple Catalyst and dragon's breath. Throw the "
                + "splash flask to affect nearby targets at once, or use a lingering flask to leave a cloud.");

        this.page("splash_linger_recipes", () -> BookFlaskRecipePageModel.create()
                .withRecipeId1("neovitae:flask/flask_splash")
                .withRecipeId2("neovitae:flask/flask_lingering"));

        this.page("multi_effects", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("To carry two effects together, brew the second into the flask that already holds the first. For "
                + "example, add a Simple Catalyst and a golden carrot to a [#](8B0000)Bounce[#]() flask. Each dose "
                + "then gives you Bounce and Night Vision.");

        this.page("catalysts_intro", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Choose a catalyst for the change you want. A [#](8B0000)Simple Catalyst[#]() adds a new effect "
                + "with its ingredient. Power and Lengthening Catalysts modify effects already in the flask.");

        this.page("simple_catalyst", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Simple Catalyst");
        this.pageText("Pair a [#](8B0000)Simple Catalyst[#]() with sugar for a Speed flask or obsidian for Hard Cloak.");

        this.page("power_catalyst", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Mundane Power Catalyst");
        this.pageText("A [#](8B0000)Mundane Power Catalyst[#]() raises an eligible effect to level II. On a basic Speed "
                + "flask that halves the duration from three minutes to 90 seconds.");

        this.page("lengthening_catalyst", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Mundane Lengthening Catalyst");
        this.pageText("A [#](8B0000)Mundane Lengthening Catalyst[#]() extends an eligible effect. For basic Speed, each "
                + "dose goes from three minutes to eight.");

        this.page("combinational_catalyst", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Combinational Catalyst");
        this.pageText("Use a [#](8B0000)Combinational Catalyst[#]() when the flask contains both effects a recipe calls "
                + "for. For example, Suspended and Levitation combine into [#](8B0000)Flight[#]().");

        this.page("filling_agent", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Weak Filling Agent");
        this.pageText("A [#](8B0000)Weak Filling Agent[#]() restores all eight doses but keeps only the first effect in "
                + "the flask's list. Check the order before refilling a mixture.");

        this.page("cycling_catalyst", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Cycling Catalyst");
        this.pageText("A [#](8B0000)Cycling Catalyst[#]() rotates the order of the flask's effects. Use it "
                + "before modifying a flask with several eligible effects.");

        this.page("advanced_intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Advanced Catalysis");
        this.pageText("A tier 4 orb unlocks the [#](8B0000)Strengthened Catalyst[#]() recipe. This is the base for "
                + "Average Power and Lengthening Catalysts.");

        this.page("strengthened_catalyst", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Strengthened Catalyst");
        this.pageText("Brew a Simple Catalyst with copper dust, glow berries and cobbled deepslate to make a "
                + "[#](8B0000)Strengthened Catalyst[#](). The recipe costs [#](8B0000)1,000 EV[#]().");

        this.page("avg_lengthening", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Average Lengthening");
        this.pageText("With a [#](8B0000)Average Lengthening Catalyst[#](), a basic three-minute Speed effect lasts 21 "
                + "minutes and 20 seconds per dose. Effects with a different starting duration give different "
                + "times.");

        this.page("avg_power", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Average Power Catalyst");
        this.pageText("Use a [#](8B0000)Average Power Catalyst[#]() to brew [#](8B0000)Speed III[#](). From an "
                + "unmodified Speed flask, each dose lasts 45 seconds.");
    }

    @Override
    protected String entryName() {
        return "The Alchemist's Craft";
    }

    @Override
    protected String entryDescription() {
        return "Flask-brewing, catalysts, and the layering of effects.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVItems.ALCHEMY_FLASK.get());
    }

    @Override
    protected String entryId() {
        return "potion_crafting";
    }
}
