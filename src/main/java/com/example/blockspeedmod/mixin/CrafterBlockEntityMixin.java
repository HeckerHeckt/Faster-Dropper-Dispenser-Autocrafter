package com.example.blockspeedmod.mixin;

import com.example.blockspeedmod.BlockSpeedModHelper;
import com.example.blockspeedmod.config.WorldConfigManager;
import net.minecraft.block.BlockState;
import net.minecraft.block.CrafterBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks into {@link CrafterBlock#scheduledTick} which fires once per
 * Redstone pulse. We call it N times via the @Invoker.
 */
@Mixin(CrafterBlock.class)
public abstract class CrafterBlockEntityMixin {

    @Inject(
        method = "scheduledTick",
        at = @At("HEAD"),
        cancellable = true
    )
    private void blockspeedmod$multiCraft(
            BlockState state, ServerWorld world, BlockPos pos, Random random,
            CallbackInfo ci) {

        if (BlockSpeedModHelper.SKIP_INJECT.get()) return;

        int amount = WorldConfigManager.getConfig().getAutocrafterAmount();
        if (amount <= 1) return;

        ci.cancel();
        BlockSpeedModHelper.SKIP_INJECT.set(true);
        try {
            CrafterBlockInvoker invoker = (CrafterBlockInvoker) (Object) this;
            for (int i = 0; i < amount; i++) {
                invoker.invokeScheduledTick(state, world, pos, random);
            }
        } finally {
            BlockSpeedModHelper.SKIP_INJECT.set(false);
        }
    }
}
