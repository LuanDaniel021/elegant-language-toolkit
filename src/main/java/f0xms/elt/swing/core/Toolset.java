
package f0xms.elt.swing.core;

import java.awt.Color;
import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.Factory;
import f0xms.elt.swing.core.adapters.Input;
import f0xms.elt.swing.core.adapters.Spinner;

public final class Toolset {

	private static final Map<Prototype<?>, Supplier<JComponent>> COMPONENTS = new HashMap<>();

	public static final Map<String, Integer> INTEGER_CONSTANTS = new HashMap<>();

	static {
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

	public static Integer getSwingConstant( String key ) {
		return INTEGER_CONSTANTS.get(key.trim().toLowerCase());
	}
	
	public static Integer getFontConstant( String key ) {
		return getSwingConstant(key);
	}
	
	@SuppressWarnings("unchecked")
	public static <T> T make(Element element) {
		if (element == null) {
			throw new IllegalArgumentException("Cannot render a null element.");
		}

		Prototype<?> prototype = element.getPrototype();

		if (prototype == Factory.FRAME) {
			JFrame frame = new JFrame();
			return (T) frame;
		}

		Supplier<JComponent> supplier = COMPONENTS.get(prototype);

		if (supplier == null) {
			throw new IllegalArgumentException(
				"No Swing renderer registered for prototype: " + prototype.getClass().getSimpleName()
			);
		}

		JComponent component = supplier.get();

		return (T) component;
	}

	public String asString(Object value) {
		Object val = value;

		if (val == null) {
			return "";
		}

		return val.toString();
	}

	public Integer asInteger(Object value) {
		String str = asString(value);

		if (str.isEmpty()) {
			return 0;
		}

		return Integer.parseInt(str);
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

		switch (color.toLowerCase()) {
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
				throw new IllegalArgumentException("Unsupported color: " + color);
		}
	}

}
