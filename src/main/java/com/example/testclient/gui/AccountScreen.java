package com.example.testclient.gui;

import com.example.testclient.accounts.AccountManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

/** Account list: the main account is always first, then the offline accounts you created. */
public class AccountScreen extends Screen {
	private static final int ROW = 18;
	private static final int LIST_W = 220;

	private final Screen parent;
	private TextFieldWidget nameField;
	private int selected;
	private int scroll;
	private String message = "";

	public AccountScreen(Screen parent) {
		super(Text.literal("Accounts"));
		this.parent = parent;
	}

	private int listLeft() {
		return this.width / 2 - LIST_W / 2;
	}

	private int listTop() {
		return 46;
	}

	private int listBottom() {
		return this.height - 84;
	}

	private int visibleRows() {
		return Math.max(1, (listBottom() - listTop()) / ROW);
	}

	private int rowCount() {
		return 1 + AccountManager.list().size();
	}

	private String rowUser(int i) {
		return i == 0 ? AccountManager.mainName() : AccountManager.list().get(i - 1);
	}

	@Override
	protected void init() {
		int cx = this.width / 2;
		nameField = new TextFieldWidget(this.textRenderer, cx - 110, this.height - 64, 220, 18, Text.literal("Name"));
		nameField.setPlaceholder(Text.literal("Name (empty = random)"));
		nameField.setMaxLength(16);
		this.addDrawableChild(nameField);
		this.addDrawableChild(ButtonWidget.builder(Text.literal("Switch"), b -> doSwitch())
				.dimensions(cx - 110, this.height - 42, 108, 18).build());
		this.addDrawableChild(ButtonWidget.builder(Text.literal("Create new"), b -> doCreate())
				.dimensions(cx + 2, this.height - 42, 108, 18).build());
		this.addDrawableChild(ButtonWidget.builder(Text.literal("Delete"), b -> doDelete())
				.dimensions(cx - 110, this.height - 20, 108, 18).build());
		this.addDrawableChild(ButtonWidget.builder(Text.literal("Back"), b -> this.close())
				.dimensions(cx + 2, this.height - 20, 108, 18).build());
	}

	private void doSwitch() {
		String user = selected == 0 ? null : AccountManager.list().get(selected - 1);
		String now = AccountManager.switchTo(user);
		message = now == null ? "Switching failed" : "Now using: " + now;
	}

	private void doCreate() {
		String name = AccountManager.create(nameField.getText());
		if (name == null) {
			message = "Invalid name (3-16 letters, digits or _)";
			return;
		}
		selected = AccountManager.list().indexOf(name) + 1;
		nameField.setText("");
		message = "Created: " + name;
	}

	private void doDelete() {
		if (selected <= 0 || selected > AccountManager.list().size()) {
			message = "Select an offline account to delete";
			return;
		}
		String name = AccountManager.list().get(selected - 1);
		AccountManager.delete(name);
		selected = Math.min(selected, AccountManager.list().size());
		message = "Deleted: " + name;
	}

	@Override
	public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
		ctx.fill(0, 0, this.width, this.height, 0xF0101018);
		int cx = this.width / 2;
		ctx.drawCenteredTextWithShadow(this.textRenderer, "Accounts", cx, 10, 0xFFFFFFFF);
		ctx.drawCenteredTextWithShadow(this.textRenderer, "Current: " + AccountManager.currentName(), cx, 24, ClickGUIScreen.ACCENT);
		ctx.drawCenteredTextWithShadow(this.textRenderer, "Offline accounts only work on offline-mode servers", cx, 35, 0xFF8890A0);

		int x = listLeft();
		for (int r = 0; r < visibleRows(); r++) {
			int i = scroll + r;
			if (i >= rowCount()) {
				break;
			}
			int y = listTop() + r * ROW;
			boolean hover = mouseX >= x && mouseX < x + LIST_W && mouseY >= y && mouseY < y + ROW;
			boolean active = rowUser(i).equals(AccountManager.currentName());
			int bg = i == selected ? 0xFF1F5FBF : (hover ? 0xE01E1E30 : 0xE0141420);
			ctx.fill(x, y, x + LIST_W, y + ROW - 1, bg);
			String label = rowUser(i) + (i == 0 ? " (main)" : "") + (active ? "  [active]" : "");
			ctx.drawText(this.textRenderer, label, x + 6, y + 5, active ? 0xFF8FB8FF : 0xFFFFFFFF, true);
		}
		if (!message.isEmpty()) {
			ctx.drawCenteredTextWithShadow(this.textRenderer, message, cx, this.height - 78, 0xFFB0B0C0);
		}
		super.render(ctx, mouseX, mouseY, delta);
	}

	@Override
	public boolean mouseClicked(double mx, double my, int button) {
		if (super.mouseClicked(mx, my, button)) {
			return true;
		}
		if (button == 0 && mx >= listLeft() && mx < listLeft() + LIST_W && my >= listTop() && my < listBottom()) {
			int idx = scroll + (int) ((my - listTop()) / ROW);
			if (idx >= 0 && idx < rowCount()) {
				selected = idx;
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean mouseScrolled(double mx, double my, double horizontal, double vertical) {
		int max = Math.max(0, rowCount() - visibleRows());
		scroll = Math.max(0, Math.min(max, scroll - (int) Math.signum(vertical)));
		return true;
	}

	@Override
	public void close() {
		if (this.client != null) {
			this.client.setScreen(parent);
		}
	}
}
