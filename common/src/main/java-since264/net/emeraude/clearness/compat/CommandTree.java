package net.emeraude.clearness.compat;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.server.MinecraftServer;

/**
 * Self-test helper: is a top-level command registered? 26.4+ no longer exposes the dispatcher, so
 * this reads the full tree the server would dump for {@code /reload}-style reports.
 */
public final class CommandTree {
    private CommandTree() {}

    public static boolean has(MinecraftServer server, String name) {
        JsonElement report = server.getCommands().suggestionBox().dumpReport();
        if (!report.isJsonObject()) return false;
        JsonObject children = report.getAsJsonObject().getAsJsonObject("children");
        return children != null && children.has(name);
    }
}
