package com.breakinblocks.neovitae.client.widgets;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class DigitEditBox extends EditBox {

    public DigitEditBox(Font font, int x, int y, int width, int height, Component narration) {
        super(font, x, y, width, height, narration);
    }

    @Override
    public void insertText(String input) {
        String digits = input.chars()
                .filter(Character::isDigit)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
        if (!digits.isEmpty()) {
            super.insertText(digits);
        }
    }
}
