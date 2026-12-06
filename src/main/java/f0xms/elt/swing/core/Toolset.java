
package f0xms.elt.swing.core;

import java.awt.Color;
import java.awt.Font;
import java.util.HashMap;
import java.util.Map;

import javax.swing.SwingConstants;

public final class Toolset {

	public static final Map<String, Integer> INTEGER_CONSTANTS = new HashMap<>();

	static {

		INTEGER_CONSTANTS.put("plain", Font.PLAIN);
		INTEGER_CONSTANTS.put("bold", Font.BOLD);
		INTEGER_CONSTANTS.put("italic", Font.ITALIC);
		INTEGER_CONSTANTS.put("italic-bold", Font.ITALIC | Font.BOLD);

		INTEGER_CONSTANTS.put("center", SwingConstants.CENTER);
		INTEGER_CONSTANTS.put("left", SwingConstants.LEFT);
		INTEGER_CONSTANTS.put("right", SwingConstants.RIGHT);
	}

	private Toolset() {
	}

	public static Integer getSwingConstant(String key) {
		return INTEGER_CONSTANTS.get(key.trim().toLowerCase());
	}

	public static Integer getFontConstant(String key) {
		return getSwingConstant(key);
	}

	public static Color getColor(String value) {
		String val = value == null ? "" : value;

		String color = val.trim();

		if (color.matches("#[0-9a-fA-F]{3}")) {
			String red = color.substring(1, 2);
			String green = color.substring(2, 3);
			String blue = color.substring(3, 4);
			color = "#" + red + red + green + green + blue + blue;
		}

		if (color.matches("#[0-9a-fA-F]{6}")) {
			return Color.decode(color);
		}

		return getColorWithName(color);
	}

	public static Color getColorWithName(String value) {
		switch (value.toLowerCase()) {
			case "black":
				return Color.BLACK;
			case "white":
				return Color.WHITE;
			case "red":
				return Color.RED;
			case "green":
				return Color.GREEN;
			case "blue":
				return Color.BLUE;
			case "gray":
			case "grey":
				return Color.GRAY;
			case "yellow":
				return Color.YELLOW;
			case "orange":
				return Color.ORANGE;
			case "cyan":
				return Color.CYAN;
			case "magenta":
				return Color.MAGENTA;
			default:
				throw new IllegalArgumentException("Unsupported color: " + value);
		}

	}

}
