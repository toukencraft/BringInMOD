package com.github.toukencraft.bringin.mixin;


import com.github.toukencraft.bringin.tags.ItemTags;
import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.PlayerHubInventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.function.Consumer;


@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends Player {
    @Shadow
    private PlayerHubInventory hubInventory;

    public ServerPlayerMixin(Level level, BlockPos blockPos, float f, GameProfile gameProfile) {
        super(level, blockPos, f, gameProfile);
    }

    // In vanilla code, items are lost when the inventory is full.
    // Modify this so that items are dropped on the ground instead.
    @Redirect(
            method = "swapInventoryToHub",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/List;forEach(Ljava/util/function/Consumer;)V"
            )
    )
    public void swapInventoryToHub(List<ItemStack> instance, Consumer<? extends ItemStack> consumer) {
         instance.forEach(this::addOrDropItem);
    }

    // Changed so that items tagged with BRING_IN can be carried from the hub into the mine.
    @Inject(method = "swapInventoryFromHub", at = @At("HEAD"), cancellable = true)
    public void swapInventoryFromHub(CallbackInfo ci) {
        this.hubInventory.clearContent();

        for (int i = 0; i < this.getInventory().getContainerSize(); i++) {
            ItemStack itemStack = this.getInventory().getItem(i);
            // Removed
            // this.hubInventory.setItem(i, itemStack);

            // Added
            if (!itemStack.is(ItemTags.BRING_IN)) {
                this.hubInventory.setItem(i, itemStack);
                this.getInventory().setItem(i, ItemStack.EMPTY);
            }
        }

        // Removed
        // this.getInventory().clearContent();

        // Effectively overrides the original method by cancelling it.
        // I chose @Inject instead of @Overwrite, but I'm not sure if this is the correct approach.
        ci.cancel();
    }
}
