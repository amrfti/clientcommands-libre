package net.kloet.clientcommandslibre.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.earthcomputer.clientcommands.command.ClientCommandHelper", remap = false)
public class ClientCommandHelperMixin {
	@Inject(method = "requirePrivileges", at = @At("HEAD"), cancellable = true, remap = false)
	private static void bypassRequirePrivileges(CallbackInfo ci) {
		ci.cancel();
	}
}
