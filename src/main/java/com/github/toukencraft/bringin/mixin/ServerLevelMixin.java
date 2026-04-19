package com.github.toukencraft.bringin.mixin;

import com.github.toukencraft.bringin.tags.ItemTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.Consumer;


@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    @Shadow
    protected abstract void respawnPlayersIntoHub(Consumer<ServerPlayer> consumer);

    // In the vanilla code, all items are deleted upon death.
    // This has been modified so that items tagged with KEEP_ON_DEATH are carried back to the hub even after the player dies.
    @Redirect(
            method = "handleCompletedMine",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;respawnPlayersIntoHub(Ljava/util/function/Consumer;)V",
                    ordinal = 0
            )
    )
    private void handleCompletedMine(
            ServerLevel instance,
            Consumer<ServerPlayer> consumer
    ) {
        this.respawnPlayersIntoHub(this::cleanInventoryWithoutReward);
    }

    @Unique
    private void cleanInventoryWithoutReward(ServerPlayer serverPlayer) {
        for (int i = 0; i < serverPlayer.getInventory().getContainerSize(); i++) {
            ItemStack itemStack = serverPlayer.getInventory().getItem(i);

            if (itemStack.is(ItemTags.KEEP_ON_DEATH)) {
                serverPlayer.addHubReward(itemStack);
            }
            serverPlayer.getInventory().setItem(i, ItemStack.EMPTY);
        }
    }
}
