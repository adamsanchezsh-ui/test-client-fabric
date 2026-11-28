package com.example.testclient.modules;

public class Setting {
	public final String name;
	public final double min;
	public final double max;
	public final double step;
	public final boolean isBool;
	private double value;

	private Setting(String name, double def, double min, double max, double step, boolean isBool) {
		this.name = name;
		this.min = min;
		this.max = max;
		this.step = step;
		this.isBool = isBool;
		this.value = def;
	}

	public static Setting number(String name, double def, double min, double max, double step) {
		return new Setting(name, def, min, max, step, false);
	}

	public static Setting bool(String name, boolean def) {
		return new Setting(name, def ? 1.0 : 0.0, 0.0, 1.0, 1.0, true);
	}

	public double get() {
		return value;
	}

	public int getInt() {
		return (int) Math.round(value);
	}

	public boolean getBool() {
		return value >= 0.5;
	}

	public void set(double v) {
		double c = Math.max(min, Math.min(max, v));
		if (step > 0) {
			c = Math.round(c / step) * step;
		}
		value = Math.max(min, Math.min(max, c));
	}

	public void toggle() {
		value = getBool() ? 0.0 : 1.0;
	}

	public double fraction() {
		return max > min ? (value - min) / (max - min) : 0.0;
	}

	public String display() {
		if (isBool) {
			return getBool() ? "ON" : "OFF";
		}
		if (step >= 1.0) {
			return Integer.toString(getInt());
		}
		return String.format("%.2f", value);
	}
}
