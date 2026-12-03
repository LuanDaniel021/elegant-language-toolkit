
package f0xms.elt.swing;

import javax.swing.JComboBox;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class ComboBox {

	static final Prototype<JComboBox<Object>> PROTOTYPE = new Prototype<JComboBox<Object>>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackgroundColor);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.ITEMS, ComboBox::setItems);
		PROTOTYPE.put(Content.VALUE, ComboBox::setValue);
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
