package com.example.blockspeedmod.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.CrafterBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(CrafterBlock.class)
public interface CrafterBlockInvoker {
    @Invoker("scheduledTick")
    void invokeScheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random);
}
