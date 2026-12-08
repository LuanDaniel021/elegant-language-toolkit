package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_COLUMNS;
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
		HANDLERS.put(CONTENT_COLUMNS, TextField::setColumns);
	}

	public TextField(String value) {
		super(new JTextField(value), HANDLERS);
		accept(STYLE_FONT_STYLE, Font.PLAIN);
	}

	private static void setText(JTextField component, Object value) {
		component.setText(value == null ? "" : (String) value);
	}

	private static void setColumns(JTextField component, Object value) {
		component.setColumns(value == null ? 0 : ((Number) value).intValue());
	}

	private static void setTextAlign(JTextField component, Object value) {
		component.setHorizontalAlignment(value == null ? JTextField.LEADING : (Integer) value);
	}
}
