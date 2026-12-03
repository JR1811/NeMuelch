package net.shirojr.nemuelch.screen.util;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.shirojr.nemuelch.inventory.CargoCrateInventory;

public class CargoCrateSlot extends Slot {
    private final CargoCrateInventory cargoCrateInventory;
    private final PlayerEntity player;

    public CargoCrateSlot(CargoCrateInventory inventory, PlayerEntity player, int index, int x, int y) {
        super(inventory, index, x, y);
        this.cargoCrateInventory = inventory;
        this.player = player;
    }

    @Override
    public boolean canTakeItems(PlayerEntity playerEntity) {
        return super.canTakeItems(playerEntity) && playerEntity.isCreative() || playerEntity.isSpectator();
    }

    @Override
    public boolean canInsert(ItemStack stack) {
        return super.canInsert(stack) && this.cargoCrateInventory.canInsert(stack) &&
                (player != null && (player.isCreative() || player.isSpectator()));
    }
}
