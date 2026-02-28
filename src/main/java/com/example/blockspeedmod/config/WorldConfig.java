package com.example.blockspeedmod.config;

/**
 * Holds the per-world speed configuration.
 * All values represent how many items are processed per tick/redstone pulse.
 */
public class WorldConfig {

    /** Default: 1 item per tick (vanilla behaviour) */
    private int dropperAmount = 1;
    private int dispenserAmount = 1;
    private int autocrafterAmount = 1;

    public int getDropperAmount() {
        return dropperAmount;
    }

    public void setDropperAmount(int dropperAmount) {
        this.dropperAmount = Math.max(1, dropperAmount);
    }

    public int getDispenserAmount() {
        return dispenserAmount;
    }

    public void setDispenserAmount(int dispenserAmount) {
        this.dispenserAmount = Math.max(1, dispenserAmount);
    }

    public int getAutocrafterAmount() {
        return autocrafterAmount;
    }

    public void setAutocrafterAmount(int autocrafterAmount) {
        this.autocrafterAmount = Math.max(1, autocrafterAmount);
    }
}
