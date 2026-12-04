
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JComboBox;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class ComboBox extends Element implements f0xms.elt.core.Adapter
{
	static final Prototype<JComboBox<Object>> PROTOTYPE = new Prototype<JComboBox<Object>>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.TEXT_COLOR, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackground);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.ITEMS, ComboBox::setItems);
		PROTOTYPE.put(Content.VALUE, ComboBox::setValue);
	}
	
	public ComboBox(Object[] items, Consumer<Element> setup) {
		super( PROTOTYPE,root -> {
			root.set(Content.ITEMS, items);
			if (setup != null) {
				setup.accept(root);
			}
		} );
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
