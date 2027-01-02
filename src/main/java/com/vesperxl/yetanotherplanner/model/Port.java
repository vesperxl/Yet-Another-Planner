package com.vesperxl.yetanotherplanner.model;

import net.minecraft.item.ItemStack;

public record Port(ItemStack item, double amount) {

    public boolean sameItem(Port other) {
        return item.isItemEqual(other.item()) && ItemStack.areItemStackTagsEqual(item, other.item());
    }
}
