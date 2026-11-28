package com.example.testclient.modules;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.lwjgl.glfw.GLFW;

/** Eats food from the hotbar when hunger drops to 14 or less. */
public class AutoEatModule extends Module {
	private boolean eating;
	private final Setting hunger = num("Eat below", 14, 1, 19, 1);

	public AutoEatModule() {
		super("AutoEat", GLFW.GLFW_KEY_UNKNOWN);
	}

	private static boolean isGoodFood(ItemStack s) {
		return s.get(DataComponentTypes.FOOD) != null
				&& !s.isOf(Items.GOLDEN_APPLE) && !s.isOf(Items.ENCHANTED_GOLDEN_APPLE)
				&& !s.isOf(Items.POISONOUS_POTATO) && !s.isOf(Items.SPIDER_EYE)
				&& !s.isOf(Items.PUFFERFISH) && !s.isOf(Items.ROTTEN_FLESH)
				&& !s.isOf(Items.CHORUS_FRUIT);
	}

	private void stopEating() {
		mc.options.useKey.setPressed(false);
		eating = false;
	}

	@Override
	public void onTick() {
		var p = mc.player;
		if (p.getHungerManager().getFoodLevel() > hunger.getInt()) {
			if (eating) {
				stopEating();
			}
			return;
		}
		if (!eating) {
			int slot = -1;
			for (int i = 0; i < 9; i++) {
				if (isGoodFood(p.getInventory().getStack(i))) {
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
			stopEating();
		}
	}
}
