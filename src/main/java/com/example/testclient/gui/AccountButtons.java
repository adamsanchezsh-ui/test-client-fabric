package com.example.testclient.gui;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;

/** Adds the Accounts button under Disconnect (pause menu) and under Quit Game (main menu). */
public final class AccountButtons {
	private AccountButtons() {}

	public static void init() {
		ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
			if (screen instanceof GameMenuScreen) {
				ClickableWidget anchor = find(screen, "menu.disconnect", "menu.returnToMenu");
				if (anchor != null) {
					add(screen, client, anchor.getX(), anchor.getY() + anchor.getHeight() + 4, anchor.getWidth());
				}
			} else if (screen instanceof TitleScreen) {
				ClickableWidget quit = find(screen, "menu.quit");
				if (quit != null) {
					add(screen, client, width / 2 - 100, quit.getY() + quit.getHeight() + 4, 200);
				}
			}
		});
	}

	private static ClickableWidget find(Screen screen, String... keys) {
		for (ClickableWidget b : Screens.getButtons(screen)) {
			if (b.getMessage().getContent() instanceof TranslatableTextContent t) {
				for (String k : keys) {
					if (t.getKey().equals(k)) {
						return b;
					}
				}
			}
		}
		return null;
	}

	private static void add(Screen screen, MinecraftClient client, int x, int y, int w) {
		Screens.getButtons(screen).add(ButtonWidget.builder(Text.literal("Accounts"),
				b -> client.setScreen(new AccountScreen(screen))).dimensions(x, y, w, 20).build());
	}
}
