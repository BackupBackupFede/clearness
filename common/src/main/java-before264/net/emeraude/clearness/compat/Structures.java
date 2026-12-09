package net.emeraude.clearness.compat;

import net.minecraft.world.level.levelgen.structure.StructureStart;

/** Up to 26.3 a missing structure is the StructureStart.INVALID_START sentinel. */
public final class Structures {
    private Structures() {}

    public static boolean isReal(StructureStart start) {
        return start != null && start.isValid();
    }
}
