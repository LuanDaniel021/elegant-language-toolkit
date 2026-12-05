
package f0xms.elt.swing.core.adapters;

import java.util.function.Consumer;

import javax.swing.JComboBox;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class ComboBox extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JComboBox<Object>> PROTOTYPE = new Prototype<JComboBox<Object>>();

	static {
		Component.setup(PROTOTYPE);
		PROTOTYPE.put(Content.ITEMS, ComboBox::setItems);
		PROTOTYPE.put(Content.VALUE, ComboBox::setValue);
	}

	public ComboBox(Object[] items, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> root.set(Content.ITEMS, items), setup
		);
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
