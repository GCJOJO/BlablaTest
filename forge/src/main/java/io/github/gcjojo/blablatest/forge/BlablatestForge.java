package io.github.gcjojo.blablatest.forge;

import io.github.gcjojo.blablatest.Blablatest;
import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Blablatest.MOD_ID)
public final class BlablatestForge {
    public BlablatestForge() {
        // Submit our event bus to let Architectury API register our content on the right time.
        EventBuses.registerModEventBus(Blablatest.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());

        // Run our common setup.
        Blablatest.init();
    }
}
