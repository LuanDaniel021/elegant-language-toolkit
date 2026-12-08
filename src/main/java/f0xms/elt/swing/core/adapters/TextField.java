
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.constants.Style.STYLE_TEXT_ALIGNMENT;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JTextField;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class TextField extends Prototype<JTextField> {

	public static final Map<Constants, BiConsumer<JTextField, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JTextField>(null, HANDLERS));
		HANDLERS.put(STYLE_TEXT_ALIGNMENT, TextField::setTextAlign);
		HANDLERS.put(CONTENT_TEXT, TextField::setText);
	}

	public TextField(String value) {
		super(new JTextField(value), HANDLERS);
		accept(STYLE_FONT_STYLE, Font.PLAIN);
	}

	private static void setText(JTextField jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	private static void setTextAlign(JTextField jComponent, Object value) {
		jComponent.setHorizontalAlignment(value == null ? javax.swing.JTextField.LEADING : (Integer) value);
	}

}
