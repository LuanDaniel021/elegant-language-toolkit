
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_ITEMS;
import static f0xms.elt.swing.core.constants.Content.CONTENT_VALUE;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JComboBox;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class ComboBox extends Prototype<JComboBox<Object>> {

	public static final Map<Constants, BiConsumer<JComboBox<Object>, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JComboBox<Object>>(null, HANDLERS));
		HANDLERS.put(CONTENT_ITEMS, ComboBox::setItems);
		HANDLERS.put(CONTENT_VALUE, ComboBox::setValue);
	}

	public ComboBox(Object[] items) {
		super(new JComboBox<Object>(items), HANDLERS);
	}

	private static void setItems(JComboBox<Object> combo, Object value) {
		combo.removeAllItems();
		if (value == null) {
			return;
		}
		if (!(value instanceof Object[])) {
			throw new IllegalArgumentException("ComboBox items must be an Object array.");
		}
		for (Object item : (Object[]) value) {
			combo.addItem(item);
		}
	}

	private static void setValue(JComboBox<Object> combo, Object value) {
		combo.setSelectedItem(value);
	}

}
