package net.emeraude.clearness.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.emeraude.clearness.command.ClearnessCommand;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Registers our commands on both loaders, with no Fabric API - 26.4+ version. The dispatcher is
 * private and copied into the parse / suggestion boxes inside the constructor, so we add to it at
 * the end of registerVanillaCommands, while it is still being filled.
 */
@Mixin(Commands.class)
public abstract class CommandsMixin {

    @Inject(method = "registerVanillaCommands", at = @At("TAIL"))
    private static void clearness$register(CommandDispatcher<CommandSourceStack> dispatcher, Commands.CommandSelection selection,
                                          CommandBuildContext context, CallbackInfo ci) {
        ClearnessCommand.register(dispatcher);
    }
}
