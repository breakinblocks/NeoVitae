package com.breakinblocks.neovitae.gametest;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.gametest.base.NVTestRegistrar;

import java.util.List;
import java.util.UUID;

public final class CommandAccessTests {

    private CommandAccessTests() {}

    public static void register(NVTestRegistrar r) {
        r.add("command/allowed_uuid_uses_every_command", 20, CommandAccessTests::allowedUuidUsesEveryCommand);
    }

    private static void allowedUuidUsesEveryCommand(GameTestHelper helper) {
        ServerPlayer allowed = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "Allowed"));
        ServerPlayer other = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "Other"));
        List<? extends String> previous = NeoVitae.SERVER_CONFIG.COMMAND_ALLOWED_UUIDS.get();
        int blockedByDefault = countBlocked(helper, allowed);
        try {
            NeoVitae.SERVER_CONFIG.COMMAND_ALLOWED_UUIDS.set(List.of(allowed.getUUID().toString().toUpperCase()));
            helper.assertTrue(blockedByDefault >= 12, "Commands are blocked for a player who is not listed");
            helper.assertTrue(countBlocked(helper, allowed) == 0, "A listed player can use every subcommand");
            helper.assertTrue(countBlocked(helper, other) == blockedByDefault, "Listing one player does not open commands to others");
        } finally {
            NeoVitae.SERVER_CONFIG.COMMAND_ALLOWED_UUIDS.set(previous);
        }
        helper.succeed();
    }

    private static int countBlocked(GameTestHelper helper, ServerPlayer player) {
        var root = helper.getLevel().getServer().getCommands().getDispatcher().getRoot().getChild("neovitae");
        return countBlocked(root, player.createCommandSourceStack());
    }

    private static int countBlocked(CommandNode<CommandSourceStack> node, CommandSourceStack source) {
        int blocked = node.canUse(source) ? 0 : 1;
        for (var child : node.getChildren()) {
            blocked += countBlocked(child, source);
        }
        return blocked;
    }
}
