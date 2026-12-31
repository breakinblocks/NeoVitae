package com.breakinblocks.neovitae.gametest;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;

import java.util.UUID;

public final class CommandAccessTests {

    private CommandAccessTests() {}

    public static void register(NVTestRegistrar r) {
        r.add("command/gamemaster_uses_every_command", 20, CommandAccessTests::gamemasterUsesEveryCommand);
    }

    private static void gamemasterUsesEveryCommand(GameTestHelper helper) {
        ServerPlayer player = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "Player"));
        var root = helper.getLevel().getServer().getCommands().getDispatcher().getRoot().getChild("neovitae");
        CommandSourceStack source = player.createCommandSourceStack();
        helper.assertTrue(countBlocked(root, source) >= 12, "Ordinary players cannot use privileged subcommands");
        helper.assertTrue(countBlocked(root, source.withPermission(Permissions.COMMANDS_GAMEMASTER::equals)) == 0,
                "Gamemasters can use every subcommand");
        helper.succeed();
    }

    private static int countBlocked(CommandNode<CommandSourceStack> node, CommandSourceStack source) {
        int blocked = node.canUse(source) ? 0 : 1;
        for (var child : node.getChildren()) {
            blocked += countBlocked(child, source);
        }
        return blocked;
    }
}
