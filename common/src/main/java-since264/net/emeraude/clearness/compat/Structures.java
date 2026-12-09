package net.emeraude.clearness.compat;

import net.minecraft.world.level.levelgen.structure.StructureStart;

/** 26.4+: the INVALID_START sentinel and isValid() are gone, a missing structure is null. */
public final class Structures {
    private Structures() {}

    public static boolean isReal(StructureStart start) {
        return start != null;
    }
}
