package com.example.testclient.modules;

import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

/** Throws experience bottles from the hotbar at your feet. */
public class ExpThrowerModule extends Module {
	private final Setting delay = num("Delay", 3, 1, 20, 1);
	private int ticks;

	public ExpThrowerModule() {
		super("ExpThrower", GLFW.GLFW_KEY_UNKNOWN);
	}

	@Override
	public void onTick() {
		var p = mc.player;
		int slot = -1;
		for (int i = 0; i < 9; i++) {
			if (p.getInventory().getStack(i).isOf(Items.EXPERIENCE_BOTTLE)) {
				slot = i;
				break;
			}
		}
		if (slot < 0) {
			return;
		}
		p.getInventory().selectedSlot = slot;
		p.setPitch(90.0f);
		if (++ticks >= delay.getInt()) {
			ticks = 0;
			mc.interactionManager.interactItem(p, Hand.MAIN_HAND);
			p.swingHand(Hand.MAIN_HAND);
		}
	}
}
