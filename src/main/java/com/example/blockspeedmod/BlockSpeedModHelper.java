package com.example.blockspeedmod;

/**
 * Simple thread-local re-entrancy guard used by the mixins
 * to avoid infinite recursion when they re-invoke vanilla methods.
 *
 * Must NOT be in the mixin package (com.example.blockspeedmod.mixin.*)
 * as Mixin forbids direct references to classes inside its own package.
 */
public final class BlockSpeedModHelper {

    /** When {@code true} the injected mixin code skips its own logic. */
    public static final ThreadLocal<Boolean> SKIP_INJECT =
            ThreadLocal.withInitial(() -> false);

    private BlockSpeedModHelper() {}
}
