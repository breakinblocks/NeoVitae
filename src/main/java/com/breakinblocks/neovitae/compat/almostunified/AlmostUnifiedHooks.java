package com.breakinblocks.neovitae.compat.almostunified;

import com.almostreliable.unified.api.AlmostUnified;
import net.minecraft.world.item.Item;

import javax.annotation.Nullable;

final class AlmostUnifiedHooks {

    private AlmostUnifiedHooks() {
    }

    @Nullable
    static Item variantTarget(Item item) {
        return AlmostUnified.INSTANCE.getVariantItemTarget(item);
    }
}
