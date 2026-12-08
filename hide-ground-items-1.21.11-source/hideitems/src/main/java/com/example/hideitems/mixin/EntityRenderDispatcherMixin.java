package com.example.hideitems.mixin;

import com.example.hideitems.HideItemsConfig;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private <E extends Entity> void hideitems$skipItems(E entity, Frustum frustum, double x, double y, double z,
                                                        CallbackInfoReturnable<Boolean> cir) {
        if (HideItemsConfig.hideItems && entity instanceof ItemEntity) {
            cir.setReturnValue(false);
        }
    }
}
