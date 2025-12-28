package kr.jmo.primal

import net.fabricmc.api.ClientModInitializer
import org.slf4j.LoggerFactory

object PrimalClient : ClientModInitializer {
    val logger = LoggerFactory.getLogger("primal")

    override fun onInitializeClient() {
        logger.info("Primal Client initialized!")

        // Register client-side features here
        // - Key bindings
        // - Client events
        // - Rendering hooks
        // - HUD elements
    }
}
