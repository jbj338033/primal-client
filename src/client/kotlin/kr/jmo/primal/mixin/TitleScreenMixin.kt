package kr.jmo.primal.mixin

import kr.jmo.primal.PrimalClient
import net.minecraft.client.gui.screen.TitleScreen
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(TitleScreen::class)
abstract class TitleScreenMixin {
    @Inject(at = [At("HEAD")], method = ["init"])
    private fun onInit(ci: CallbackInfo) {
        PrimalClient.logger.info("Primal Client - Title Screen loaded!")
    }
}
