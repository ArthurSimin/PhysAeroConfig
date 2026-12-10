package net.physaero.config;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.physaero.config.client.ClientSetupEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(PhysAeroConfig.MOD_ID)
public class PhysAeroConfig {
    public static final String MOD_ID = "physaeroconfig";
    public static final Logger LOGGER = LoggerFactory.getLogger(PhysAeroConfig.class);

    public PhysAeroConfig(IEventBus modBus, ModContainer container) {
        modBus.addListener(PhysAeroConfig::addCompatibilityPack);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientSetupEvents.registerConfiguration(container);
        }
    }

    private static void addCompatibilityPack(AddPackFindersEvent event) {
        event.addPackFinders(
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "compat"),
            PackType.SERVER_DATA,
            Component.literal("PhysAero compatibility fixes"),
            PackSource.BUILT_IN,
            true,
            Pack.Position.TOP
        );
    }
}
