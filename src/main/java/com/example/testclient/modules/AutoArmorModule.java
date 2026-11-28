package com.example.testclient.modules;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

/** Puts armor from your inventory into empty armor slots. */
public class AutoArmorModule extends Module {
	private static final EquipmentSlot[] SLOTS = {
			EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
	private int ticks;

	public AutoArmorModule() {
		super("AutoArmor", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		if (++ticks < 10) {
			return;
		}
		ticks = 0;
		var p = mc.player;
		for (EquipmentSlot slot : SLOTS) {
			if (!p.getEquippedStack(slot).isEmpty()) {
				continue;
			}
			for (int i = 0; i < 36; i++) {
				ItemStack st = p.getInventory().getStack(i);
				if (st.getItem() instanceof ArmorItem a && a.getSlotType() == slot) {
					int slotId = i < 9 ? 36 + i : i;
					mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, slotId, 0, SlotActionType.QUICK_MOVE, p);
					return;
				}
			}
		}
	}
}
