
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_SELECTED;
import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JRadioButton;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class RadioButton extends Prototype<JRadioButton> {

	public static final Map<Constants, BiConsumer<JRadioButton, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JRadioButton>(null, HANDLERS));
		HANDLERS.put(CONTENT_TEXT, RadioButton::setText);
		HANDLERS.put(CONTENT_SELECTED, RadioButton::setSelected);
	}

	public RadioButton(String value) {
		super(new JRadioButton(value), HANDLERS);

	}

	private static void setText(JRadioButton jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	private static void setSelected(JRadioButton jComponent, Object value) {
		jComponent.setSelected(value != null && (Boolean) value);
	}

}
