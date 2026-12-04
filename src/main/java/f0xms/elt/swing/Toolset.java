
package f0xms.elt.swing;

import java.awt.Color;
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

import f0xms.elt.swing.core.Prototype;

public final class Toolset {

	private static final Map<Prototype<?>, Supplier<JComponent>> COMPONENTS = new HashMap<Prototype<?>, Supplier<JComponent>>();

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
	}

	private Toolset() {
	}

	@SuppressWarnings("unchecked")
	static <T> T make(Element element) {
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

	public static Util util = new Util();

	public static class Util {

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

		public Color parseColor(Object value) {
			String val = asString(value);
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

}
