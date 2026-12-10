package net.physaero.config.mixin.compat;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Locale;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "com.sk89q.worldedit.neoforge.internal.NeoForgeTransmogrifier", remap = false)
abstract class WorldEditBlockStateMixin {
    @ModifyExpressionValue(
        method = "transmogToMinecraftProperties",
        at = @At(value = "INVOKE", target = "Ljava/util/Map$Entry;getValue()Ljava/lang/Object;"),
        require = 0
    )
    private static Object physaeroconfig$normalizeFacing(Object value, @Local Property<?> property) {
        // Some modded facing properties serialize a custom enum rather than Minecraft's Direction.
        if (property instanceof EnumProperty<?> && !(property instanceof DirectionProperty)
                && value instanceof Enum<?> direction
                && direction.getDeclaringClass().getName().equals("com.sk89q.worldedit.util.Direction")) {
            String name = direction.name().toLowerCase(Locale.ROOT);
            if (property.getValue(name).isPresent()) {
                return name;
            }
        }
        return value;
    }
}
