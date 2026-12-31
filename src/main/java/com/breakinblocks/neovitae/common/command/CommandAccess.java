package com.breakinblocks.neovitae.common.command;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public final class CommandAccess {

    private CommandAccess() {}

    public static boolean canUse(CommandSourceStack source) {
        return Commands.hasPermission(Commands.LEVEL_GAMEMASTERS).test(source);
    }
}
