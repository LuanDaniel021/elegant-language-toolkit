
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_SELECTED;
import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JCheckBox;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class CheckBox extends Prototype<JCheckBox> {

	public static final Map<Constants, BiConsumer<JCheckBox, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JCheckBox>(null, HANDLERS));

		HANDLERS.put(CONTENT_TEXT, CheckBox::setText);

		HANDLERS.put(CONTENT_SELECTED, CheckBox::setSelected);
	}

	public CheckBox(String value) {
		super(new JCheckBox(value), HANDLERS);
	}

	private static void setText(JCheckBox jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	private static void setSelected(JCheckBox jComponent, Object value) {
		jComponent.setSelected(value != null && (Boolean) value);
	}
}
