package com.custom_world_height.hindustani_gamer_fardin.mixin;

import com.custom_world_height.hindustani_gamer_fardin.CustomWorldHeight;
import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DimensionType.class)
public class DimensionTypeMixin {
    @Inject(method = "height", at = @At("HEAD"), cancellable = true)
    private void getCustomHeight(CallbackInfoReturnable<Integer> cir) {
        if (CustomWorldHeight.config == null || CustomWorldHeight.config.dimensionHeights.isEmpty()) {
            return;
        }
        
        DimensionType type = (DimensionType) (Object) this;
        String dimensionKey = getDimensionKeyFromType(type);
        
        if (dimensionKey != null && CustomWorldHeight.config.dimensionHeights.containsKey(dimensionKey)) {
            cir.setReturnValue(CustomWorldHeight.config.dimensionHeights.get(dimensionKey));
        } else {
            // If no specific dimension key set, use first available height
            cir.setReturnValue(CustomWorldHeight.config.dimensionHeights.values().iterator().next());
        }
    }

    @Inject(method = "minY", at = @At("HEAD"), cancellable = true)
    private void getCustomMinY(CallbackInfoReturnable<Integer> cir) {
        DimensionType type = (DimensionType) (Object) this;
        
        if (isOverworld(type)) {
            cir.setReturnValue(-64); // Overworld: start at -64
        } else {
            cir.setReturnValue(0); // Nether/End: start at 0
        }
    }
    
    private static String getDimensionKeyFromType(DimensionType type) {
        if (isOverworld(type)) {
            return "minecraft:overworld";
        } else if (isNether(type)) {
            return "minecraft:the_nether";
        } else if (isEnd(type)) {
            return "minecraft:the_end";
        }
        return null;
    }
    
    private static boolean isOverworld(DimensionType type) {
        return type.hasSkyLight() && !type.hasCeiling();
    }
    
    private static boolean isNether(DimensionType type) {
        return !type.hasSkyLight() && type.hasCeiling();
    }
    
    private static boolean isEnd(DimensionType type) {
        return type.hasSkyLight() && type.hasCeiling();
    }
}
