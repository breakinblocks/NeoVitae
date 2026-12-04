package com.breakinblocks.neovitae.datagen.book.utility;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.common.fluid.NVFluids;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;

public class EssentiaVitaeBucketEntry extends EntryProvider {

    public EssentiaVitaeBucketEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Collecting the Essence");
        this.pageText("You can bucket [#](4A0080)Essentia Vitae[#]() to place around your Incense Altar or for decoration. Fill buckets at the Ara Vitae but placing them in like any other craft. One EV is one millibucket, so you'll need 1,000 EV per bucket.");

        this.page("recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("A Bucket of Liquid Life");
        this.pageText("Place a Bucket in the Ara Vitae with at least 1,000 EV to receive a "
                + "[#](8B0000)Bucket of Essentia Vitae[#]().\\\n\\\n"
                + "It is emphatically not blood. Blood would have coagulated long ago.\\\n\\\n"
                + "...Why are you looking at me like that, apprentice?");
    }

    @Override
    protected String entryName() {
        return "Bucket of Essentia Vitae";
    }

    @Override
    protected String entryDescription() {
        return "Drawing the refined essence from the altar in liquid form.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVFluids.ESSENTIA_VITAE_BUCKET.get());
    }

    @Override
    protected String entryId() {
        return "essentia_vitae_bucket";
    }
}
