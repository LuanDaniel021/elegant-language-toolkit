
package f0xms.elt.swing.core.adapters;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JTextField;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.Style;
import f0xms.elt.swing.core.Prototype;

public final class TextField extends Prototype<JTextField> {

	public static final Map<Constants, BiConsumer<JTextField, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JTextField>(null, HANDLERS));
		HANDLERS.put(Style.TEXT_ALIGN, TextField::setTextAlign);
		HANDLERS.put(Content.TEXT, TextField::setText);
	}

	public TextField(String value, Consumer<?> setup) {
		super( new JTextField(value), HANDLERS);
		set(Style.FONT_STYLE, Font.PLAIN);
	}

	private static void setText(JTextField jComponent, Object value) {
		jComponent.setText((String) value);
	}

	private static void setTextAlign(JTextField jComponent, Object value) {
		jComponent.setHorizontalAlignment((Integer) value);
	}

}
