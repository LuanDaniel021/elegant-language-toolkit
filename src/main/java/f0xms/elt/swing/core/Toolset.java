
package f0xms.elt.swing.core;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import f0xms.elt.swing.Factory;
import f0xms.elt.swing.core.adapters.Input;
import f0xms.elt.swing.core.adapters.Spinner;

public final class Toolset {

	public static final Map<Class<? extends LayoutManager>, Supplier<LayoutManager>> LAYOUTS = new HashMap<>();
	
	public static final Map<Prototype<?>, Supplier<?>> COMPONENTS = new HashMap<>();

	public static final Map<String, Integer> INTEGER_CONSTANTS = new HashMap<>();

	static {
		
		LAYOUTS.put(FlowLayout.class, FlowLayout::new);
		LAYOUTS.put(GridLayout.class, GridLayout::new);
		LAYOUTS.put(BorderLayout.class, BorderLayout::new);
		
		COMPONENTS.put(Factory.EMPTY, () -> null);
		
		COMPONENTS.put(Factory.FRAME, JFrame::new);
		COMPONENTS.put(Factory.PANEL, JPanel::new);
		COMPONENTS.put(Factory.LABEL, JLabel::new);
		COMPONENTS.put(Factory.BUTTON, JButton::new);
		COMPONENTS.put(Factory.INPUT, Input.PlaceholderField::new);
		COMPONENTS.put(Factory.PASSWORD, javax.swing.JPasswordField::new);
		COMPONENTS.put(Factory.TEXT_AREA, JTextArea::new);
		COMPONENTS.put(Factory.CHECK_BOX, JCheckBox::new);
		COMPONENTS.put(Factory.RADIO_BUTTON, JRadioButton::new);
		COMPONENTS.put(Factory.COMBO_BOX, JComboBox::new);
		COMPONENTS.put(Factory.SLIDER, JSlider::new);
		COMPONENTS.put(Factory.PROGRESS_BAR, JProgressBar::new);
		COMPONENTS.put(Factory.SPINNER, Spinner::make);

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

	public static Supplier<LayoutManager> getLayoutManager(Class<?> key) {
		return LAYOUTS.get(key);
	}
	
	public static Integer getSwingConstant(String key) {
		return INTEGER_CONSTANTS.get(key.trim().toLowerCase());
	}

	public static Integer getFontConstant(String key) {
		return getSwingConstant(key);
	}

	public static Supplier<?> getSwingComponent(Prototype<?> key) {
		return COMPONENTS.get(key);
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
