package com.github.toukencraft.bringin.mixin;

import com.github.toukencraft.bringin.util.ServerPlayerHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ExitEyeItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Consumer;


@Mixin(ExitEyeItem.class)
public class ExitEyeItemMixin {
    @ModifyArg(
            method = "use",
            at = @At(
                    value = "INVOKE",
                    target =
                            "Lnet/minecraft/server/level/ServerLevel;" +
                            "respawnPlayerIntoHub(Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V"
            ),
            index = 1
    )
    private Consumer<ServerPlayer> replaceArg(Consumer<ServerPlayer> original) {
        return ServerPlayerHelper::cleanInventoryWithoutReward;
    }
}
