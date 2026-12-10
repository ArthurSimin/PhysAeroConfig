package net.physaero.config.client;

import net.minecraft.client.gui.screens.TitleScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.physaero.config.PhysAeroConfig;
import net.physaero.config.client.screen.YaclConfigScreen;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.physaero.config.config.ModConfig;
import net.physaero.config.client.screen.WizardIntroScreen;

@EventBusSubscriber(modid = "physaeroconfig", value = Dist.CLIENT)
public class ClientSetupEvents {

    public static void registerConfiguration(ModContainer container) {
        container.registerConfig(Type.CLIENT, ModConfig.CLIENT_SPEC);
        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, parentScreen) -> {
            if (ModList.get().isLoaded("yet_another_config_lib_v3") || ModList.get().isLoaded("yacl")) {
                try {
                    return YaclConfigScreen.createScreen(parentScreen);
                } catch (Throwable t) {
                    PhysAeroConfig.LOGGER.warn("YACL screen failed to instantiate: {}", t.getMessage());
                }
            }
            return new WizardIntroScreen(parentScreen);
        });
    }

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {
        if (event.getScreen() instanceof TitleScreen && !ModConfig.isSetupCompleted()) {
            event.setNewScreen(new WizardIntroScreen(event.getScreen()));
        }
    }
}
