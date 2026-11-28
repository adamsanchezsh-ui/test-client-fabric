package com.example.testclient.gui;

import com.example.testclient.modules.Module;
import com.example.testclient.modules.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/** Opened with a right click on a module in the menu. */
public class ModuleSettingsScreen extends Screen {
	private static final int W = 200;
	private static final int HEADER = 16;
	private static final int ROW = 16;

	private final Module module;
	private final Screen parent;
	private Setting dragging;

	public ModuleSettingsScreen(Module module, Screen parent) {
		super(Text.literal(module.getName() + " settings"));
		this.module = module;
		this.parent = parent;
	}

	@Override
	public boolean shouldPause() {
		return false;
	}

	private int px() {
		return this.width / 2 - W / 2;
	}

	private int py() {
		return 30;
	}

	@Override
	public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
		ctx.fill(0, 0, this.width, this.height, 0x66000000);
		int x = px();
		int y = py();
		ctx.fill(x, y, x + W, y + HEADER, ClickGUIScreen.ACCENT);
		ctx.drawText(this.textRenderer, module.getName() + " settings", x + 6, y + 4, 0xFFFFFFFF, true);

		List<Setting> list = module.getSettings();
		if (list.isEmpty()) {
			ctx.fill(x, y + HEADER, x + W, y + HEADER + ROW, 0xE0141420);
			ctx.drawText(this.textRenderer, "No settings", x + 6, y + HEADER + 4, 0xFFB0B0C0, true);
			return;
		}
		for (int i = 0; i < list.size(); i++) {
			Setting s = list.get(i);
			int ry = y + HEADER + i * ROW;
			ctx.fill(x, ry, x + W, ry + ROW, 0xE0141420);
			if (s.isBool) {
				if (s.getBool()) {
					ctx.fill(x, ry, x + W, ry + ROW, 0xFF1F5FBF);
				}
			} else {
				ctx.fill(x, ry, x + (int) (W * s.fraction()), ry + ROW, 0xFF1F5FBF);
			}
			ctx.drawText(this.textRenderer, s.name, x + 6, ry + 4, 0xFFFFFFFF, true);
			String v = s.display();
			ctx.drawText(this.textRenderer, v, x + W - 6 - this.textRenderer.getWidth(v), ry + 4, 0xFF8FB8FF, true);
		}
	}

	private void drag(Setting s, double mx) {
		double f = (mx - px()) / (double) W;
		s.set(s.min + f * (s.max - s.min));
	}

	@Override
	public boolean mouseClicked(double mx, double my, int button) {
		List<Setting> list = module.getSettings();
		if (button == 0 && mx >= px() && mx < px() + W) {
			int idx = (int) ((my - py() - HEADER) / ROW);
			if (my >= py() + HEADER && idx >= 0 && idx < list.size()) {
				Setting s = list.get(idx);
				if (s.isBool) {
					s.toggle();
				} else {
					dragging = s;
					drag(s, mx);
				}
				return true;
			}
		}
		return super.mouseClicked(mx, my, button);
	}

	@Override
	public boolean mouseDragged(double mx, double my, int button, double dx, double dy) {
		if (dragging != null && button == 0) {
			drag(dragging, mx);
			return true;
		}
		return super.mouseDragged(mx, my, button, dx, dy);
	}

	@Override
	public boolean mouseReleased(double mx, double my, int button) {
		dragging = null;
		return super.mouseReleased(mx, my, button);
	}

	@Override
	public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
		if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
			this.close();
			return true;
		}
		return super.keyPressed(keyCode, scanCode, modifiers);
	}

	@Override
	public void close() {
		if (this.client != null) {
			this.client.setScreen(parent);
		}
	}
}
