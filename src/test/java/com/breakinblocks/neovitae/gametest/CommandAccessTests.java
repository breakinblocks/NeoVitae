package com.breakinblocks.neovitae.gametest;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.minecraft.gametest.framework.GameTest;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

@GameTestHolder("neovitae")
@PrefixGameTestTemplate(false)
public class CommandAccessTests {

    @GameTest(template = "empty_5x5x7", timeoutTicks = 20)
    public void gamemasterUsesEveryCommand(GameTestHelper helper) {
        ServerPlayer player = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "Player"));
        var root = helper.getLevel().getServer().getCommands().getDispatcher().getRoot().getChild("neovitae");
        CommandSourceStack source = player.createCommandSourceStack();
        helper.assertTrue(countBlocked(root, source) >= 12, "Ordinary players cannot use privileged subcommands");
        helper.assertTrue(countBlocked(root, source.withPermission(Commands.LEVEL_GAMEMASTERS)) == 0,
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
