package com.github.toukencraft.bringin.mixin;

import com.github.toukencraft.bringin.util.ServerPlayerHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Consumer;


@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    @ModifyArg(
            method = "handleCompletedMine",
            at = @At(
                    value = "INVOKE",
                    target =
                            "Lnet/minecraft/server/level/ServerLevel;" +
                            "respawnPlayersIntoHub(Ljava/util/function/Consumer;)V"
            ),
            index = 0
    )
    private Consumer<ServerPlayer> replaceArg(Consumer<ServerPlayer> original) {
        return ServerPlayerHelper::cleanInventoryWithoutReward;
    }
}
