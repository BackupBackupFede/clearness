package net.emeraude.clearness.compat;

import net.minecraft.server.MinecraftServer;

/** Self-test helper: is a top-level command registered? (lines up to 26.3: the dispatcher is public) */
public final class CommandTree {
    private CommandTree() {}

    public static boolean has(MinecraftServer server, String name) {
        return server.getCommands().getDispatcher().getRoot().getChild(name) != null;
    }
}
