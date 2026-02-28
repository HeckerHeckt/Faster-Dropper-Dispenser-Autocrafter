package com.example.blockspeedmod.mixin;

import com.example.blockspeedmod.BlockSpeedModHelper;
import com.example.blockspeedmod.config.WorldConfig;
import com.example.blockspeedmod.config.WorldConfigManager;
import net.minecraft.block.BlockState;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.DropperBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks into {@link DispenserBlock#scheduledTick} – the single method that
 * both Dispenser AND Dropper use (DropperBlock inherits it without override).
 * Branches on runtime type to apply the correct config value.
 */
@Mixin(DispenserBlock.class)
public abstract class DispenserBlockEntityMixin {

    @Inject(
        method = "scheduledTick",
        at = @At("HEAD"),
        cancellable = true
    )
    private void blockspeedmod$multiDispenseOrDrop(
            BlockState state, ServerWorld world, BlockPos pos, Random random,
            CallbackInfo ci) {

        if (BlockSpeedModHelper.SKIP_INJECT.get()) return;

        WorldConfig cfg = WorldConfigManager.getConfig();
        boolean isDropper = (Object) this instanceof DropperBlock;
        int amount = isDropper ? cfg.getDropperAmount() : cfg.getDispenserAmount();

        if (amount <= 1) return;

        ci.cancel();
        BlockSpeedModHelper.SKIP_INJECT.set(true);
        try {
            DispenserBlockInvoker invoker = (DispenserBlockInvoker) (Object) this;
            for (int i = 0; i < amount; i++) {
                invoker.invokeScheduledTick(state, world, pos, random);
            }
        } finally {
            BlockSpeedModHelper.SKIP_INJECT.set(false);
        }
    }
}
