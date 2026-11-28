package com.example.testclient.modules;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.lwjgl.glfw.GLFW;

/** Eats a golden apple from the hotbar when health is low. */
public class AutoGapModule extends Module {
	private final Setting health = num("Health", 10, 1, 19, 1);
	private boolean eating;

	public AutoGapModule() {
		super("AutoGap", GLFW.GLFW_KEY_UNKNOWN);
	}

	private static boolean isGap(ItemStack s) {
		return s.isOf(Items.GOLDEN_APPLE) || s.isOf(Items.ENCHANTED_GOLDEN_APPLE);
	}

	private void stop() {
		mc.options.useKey.setPressed(false);
		eating = false;
	}

	@Override
	public void onTick() {
		var p = mc.player;
		if (p.getHealth() > health.get()) {
			if (eating) {
				stop();
			}
			return;
		}
		if (!eating) {
			int slot = -1;
			for (int i = 0; i < 9; i++) {
				if (isGap(p.getInventory().getStack(i))) {
					slot = i;
					break;
				}
			}
			if (slot < 0) {
				return;
			}
			p.getInventory().selectedSlot = slot;
		}
		mc.options.useKey.setPressed(true);
		eating = true;
	}

	@Override
	protected void onDisable() {
		if (eating) {
			stop();
		}
	}
}
