
package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.AbstractButton;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Target;

final class Toolset {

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

		Target target = element.getTarget();
		Prototype<?> prototype = element.getPrototype();

		if (prototype == Factory.FRAME) {
			JFrame frame = new JFrame();
			target.set(frame);
			return (T) frame;
		}

		Supplier<JComponent> supplier = COMPONENTS.get(prototype);

		if (supplier == null) {
			throw new IllegalArgumentException(
				"No Swing renderer registered for prototype: " + prototype.getClass().getSimpleName()
			);
		}

		JComponent component = supplier.get();
		target.set(component);
		return (T) component;
	}

	static void jFrameSetContentPane(JFrame frame, JComponent component) {
		frame.setContentPane(component);
	}

	static void jButtonSetText(JButton button, String text) {
		button.setText(text);
	}

	static void jLabelSetText(JLabel label, String text) {
		label.setText(text);
	}

	static void jTextFieldSetText(JTextField field, String text) {
		field.setText(text);
	}

	static void jPasswordFieldSetText(JPasswordField field, String text) {
		field.setText(text);
	}

	static void jLabelSetIcon(JLabel label, ImageIcon icon) {
		label.setIcon(icon);
	}

	static void jLabelSetIcon(JLabel label, String path) {
		label.setIcon(new ImageIcon(path));
	}

	static void jPanelAddAll(JPanel panel, List<Element> elements) {
		for (Element element : elements) {
			Object component = element.getTarget().getRoot();
			if (!(component instanceof Component)) {
				throw new IllegalStateException("Child element has not been rendered.");
			}
			panel.add((Component) component);
		}
	}

	static void jComponentSetBorder(JComponent jComponent, Object value) {
		jComponentSetBorder(jComponent, asString(value));
	}

	static void jComponentSetBorder(JComponent jComponent, String value) {
		jComponentSetBorder(jComponent, Integer.parseInt(value));
	}

	static void jComponentSetBorder(JComponent jComponent, int value) {
		if (value < 0) {
			throw new IllegalArgumentException("Padding cannot be negative.");
		}
		jComponentSetBorder(jComponent, new EmptyBorder(value, value, value, value));
	}

	static void jComponentSetBorder(JComponent component, AbstractBorder value) {
		component.setBorder(value);
	}

	static void jComponentSetBackground(JComponent jComponent, Object value) {
		jComponentSetBackgroundColor(jComponent, asString(value));
	}

	static void jComponentSetBackgroundColor(JComponent jComponent, String value) {
		jComponentSetBackgroundColor(jComponent, parseColor(value));
	}

	static void jComponentSetBackgroundColor(JComponent jComponent, Color value) {
		jComponent.setBackground(value);
		jComponent.setOpaque(true);
	}

	static void jComponentSetFont(JComponent jComponent, Font value) {
		jComponent.setFont(value);
	}

	static void jComponentSetFontName(JComponent jComponent, Object value) {
		jComponentSetFontName(jComponent, asString(value));
	}

	static void jComponentSetFontName(JComponent jComponent, String value) {
		Font current = jComponent.getFont();

		int style = current.getStyle();

		int size = current.getSize();

		Font font = new Font(value, style, size);

		jComponentSetFont(jComponent, font);
	}

	static void jComponentSetFontSize(JComponent component, Object value) {
		jComponentSetFontSize(component, asString(value));
	}

	static void jComponentSetFontSize(JComponent component, String value) {
		jComponentSetFontSize(component, Float.parseFloat(value));
	}

	static void jComponentSetFontSize(JComponent jComponent, float value) {
		if (value <= 0) {
			throw new IllegalArgumentException("Font size must be positive.");
		}
		jComponentSetFont(jComponent, jComponent.getFont().deriveFont(value));
	}

	static void jComponentSetFontStyle(JComponent jComponent, Object value) {
		jComponentSetFontStyle(jComponent, asString(value));
	}

	static void jComponentSetFontStyle(JComponent jComponent, String value) {
		Font font = jComponent.getFont();

		int cur = font.getStyle();

		String val = value;

		if (val == null) {
			val = "";
		}

		val = val.trim().toLowerCase();

		if (val.isEmpty()) {
			val = "plain";
		}

		if (!val.equals("plain") && cur != 0) {
			boolean ib = val.equals("italic") && cur == Font.BOLD;
			boolean bi = val.equals("bold") && cur == Font.ITALIC;
			val = ib || bi ? "italic-bold" : val;
		}

		int flags = Font.PLAIN;

		switch (val) {
			case "plain":
				break;
			case "bold":
				flags = Font.BOLD;
				break;
			case "italic":
				flags = Font.ITALIC;
				break;
			case "italic-bold":
				flags = Font.ITALIC + Font.BOLD;
				break;
			default:
				flags = Integer.parseInt(val);
				break;
		}

		jComponentSetFontStyle(jComponent, flags);
	}

	static void jComponentSetFontStyle(JComponent jComponent, int value) {
		jComponentSetFont(jComponent, jComponent.getFont().deriveFont(value));
	}

	static void jComponentSetFontWeight(JComponent jComponent, Object value) {
		jComponentSetFontWeight(jComponent, asString(value));
	}

	static void jComponentSetFontWeight(JComponent jComponent, String value) {
		jComponentSetFontWeight(jComponent, Float.parseFloat(value));
	}

	static void jComponentSetFontWeight(JComponent jComponent, float value) {
		Map<TextAttribute, Float> map = new HashMap<>();
		map.put(TextAttribute.WEIGHT, value);
		jComponentSetFont(jComponent, jComponent.getFont().deriveFont(map));
	}

	static void jComponentSetTextColor(JComponent component, Object value) {
		jComponentSetTextColor(component, asString(value));
	}

	static void jComponentSetTextColor(JComponent jComponent, String value) {
		jComponentSetTextColor(jComponent, parseColor(value));
	}

	static void jComponentSetTextColor(JComponent jComponent, Color value) {
		jComponentSetForeground(jComponent, value);
	}

	static void jComponentSetForeground(JComponent jComponent, Color value) {
		jComponent.setForeground(value);
	}

	static void jComponentSetTextAlign(JComponent jComponent, Object value) {
		jComponentSetTextAlign(jComponent, asString(value));
	}

	static void jComponentSetTextAlign(JComponent jComponent, String value) {
		String align = value.toLowerCase();
		int horizontal;
		if ("left".equals(align)) {
			horizontal = SwingConstants.LEFT;
		}
		else if ("center".equals(align)) {
			horizontal = SwingConstants.CENTER;
		}
		else if ("right".equals(align)) {
			horizontal = SwingConstants.RIGHT;
		}
		else {
			throw new IllegalArgumentException("Unsupported text alignment: " + value);
		}

		if (jComponent instanceof JLabel) {
			((JLabel) jComponent).setHorizontalAlignment(horizontal);
		}
		else if (jComponent instanceof AbstractButton) {
			((AbstractButton) jComponent).setHorizontalAlignment(horizontal);
		}
		else if (jComponent instanceof JTextField) {
			((JTextField) jComponent).setHorizontalAlignment(horizontal);
		}
		else {
			throw new IllegalArgumentException("Text alignment is not supported by this component.");
		}
	}

	static String asString(Object value) {
		return value == null ? null : value.toString();
	}

	static Integer asInteger(Object value) {

		String str = asString(value);

		if (str != null) {

			return Integer.parseInt(str);

		}

		return null;
	}

	static Color parseColor(String value) {
		if (value == null) {
			throw new IllegalArgumentException("Color cannot be null.");
		}

		String color = value.trim();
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
