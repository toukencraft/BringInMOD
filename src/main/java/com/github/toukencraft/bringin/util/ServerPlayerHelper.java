package com.github.toukencraft.bringin.util;

import com.github.toukencraft.bringin.tags.ItemTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;


public class ServerPlayerHelper {
    public static void cleanInventoryWithoutReward(ServerPlayer serverPlayer) {
        for (int i = 0; i < serverPlayer.getInventory().getContainerSize(); i++) {
            ItemStack itemStack = serverPlayer.getInventory().getItem(i);

            if (itemStack.is(ItemTags.KEEP_ON_DEATH)) {
                serverPlayer.addHubReward(itemStack);
            }
            serverPlayer.getInventory().setItem(i, ItemStack.EMPTY);
        }
    }
}
