
package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JCheckBox;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.core.Prototype;

public final class CheckBox extends Prototype<JCheckBox> {

	public static final Map<Constants, BiConsumer<JCheckBox, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JCheckBox>(null, HANDLERS));

		HANDLERS.put(Content.TEXT, CheckBox::setText);

		HANDLERS.put(Content.SELECTED, CheckBox::setSelected);
	}

	public CheckBox(String value, Consumer<?> setup) {
		super( new JCheckBox( value ), HANDLERS );
	}

	private static void setText(JCheckBox jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	private static void setSelected(JCheckBox jComponent, Object value) {
		jComponent.setSelected((Boolean) value);
	}
}
