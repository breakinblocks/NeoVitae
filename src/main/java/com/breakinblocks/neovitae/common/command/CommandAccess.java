package com.breakinblocks.neovitae.common.command;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import com.breakinblocks.neovitae.NeoVitae;

public final class CommandAccess {

    private CommandAccess() {}

    public static boolean canUse(CommandSourceStack source) {
        return Commands.hasPermission(Commands.LEVEL_GAMEMASTERS).test(source) || isAllowed(source.getPlayer());
    }

    private static boolean isAllowed(ServerPlayer player) {
        if (player == null) return false;
        String id = player.getUUID().toString();
        return NeoVitae.SERVER_CONFIG.COMMAND_ALLOWED_UUIDS.get().stream().anyMatch(id::equalsIgnoreCase);
    }
}
