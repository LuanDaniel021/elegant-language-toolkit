
package f0xms.elt.swing.core;

import java.awt.Color;
import java.awt.Font;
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
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import f0xms.elt.swing.core.adapters.Button;
import f0xms.elt.swing.core.adapters.CheckBox;
import f0xms.elt.swing.core.adapters.ComboBox;
import f0xms.elt.swing.core.adapters.Frame;
import f0xms.elt.swing.core.adapters.Label;
import f0xms.elt.swing.core.adapters.Panel;
import f0xms.elt.swing.core.adapters.Password;
import f0xms.elt.swing.core.adapters.ProgressBar;
import f0xms.elt.swing.core.adapters.RadioButton;
import f0xms.elt.swing.core.adapters.Slider;
import f0xms.elt.swing.core.adapters.Spinner;
import f0xms.elt.swing.core.adapters.TextArea;
import f0xms.elt.swing.core.adapters.TextField;

public final class Toolset {

	public static final Prototype<?> EMPTY = null,
		FRAME = Frame.PROTOTYPE,
		PANEL = Panel.PROTOTYPE,
		LABEL = Label.PROTOTYPE,
		TEXT_FIELD = TextField.PROTOTYPE,
		BUTTON = Button.PROTOTYPE,
		PASSWORD = Password.PROTOTYPE,
		TEXT_AREA = TextArea.PROTOTYPE,
		CHECK_BOX = CheckBox.PROTOTYPE,
		RADIO_BUTTON = RadioButton.PROTOTYPE,
		COMBO_BOX = ComboBox.PROTOTYPE,
		SLIDER = Slider.PROTOTYPE,
		PROGRESS_BAR = ProgressBar.PROTOTYPE,
		SPINNER = Spinner.PROTOTYPE,
		COLUMN = null,
		ROW = null,
		MENU = null,
		MENU_ITEM = null,
		SEPARATOR = null;

	public static final Map<Prototype<?>, Supplier<?>> COMPONENTS = new HashMap<>();

	public static final Map<String, Integer> INTEGER_CONSTANTS = new HashMap<>();

	static {

		COMPONENTS.put(EMPTY, () -> null);

		COMPONENTS.put(FRAME, JFrame::new);
		COMPONENTS.put(PANEL, JPanel::new);
		COMPONENTS.put(LABEL, JLabel::new);
		COMPONENTS.put(BUTTON, JButton::new);
		COMPONENTS.put(TEXT_FIELD, JTextField::new);
		COMPONENTS.put(PASSWORD, javax.swing.JPasswordField::new);
		COMPONENTS.put(TEXT_AREA, JTextArea::new);
		COMPONENTS.put(CHECK_BOX, JCheckBox::new);
		COMPONENTS.put(RADIO_BUTTON, JRadioButton::new);
		COMPONENTS.put(COMBO_BOX, JComboBox::new);
		COMPONENTS.put(SLIDER, JSlider::new);
		COMPONENTS.put(PROGRESS_BAR, JProgressBar::new);
		COMPONENTS.put(SPINNER, Spinner::make);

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
