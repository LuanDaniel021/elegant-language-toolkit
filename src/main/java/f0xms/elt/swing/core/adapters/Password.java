package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_COLUMNS;
import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JPasswordField;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class Password extends Prototype<JPasswordField> {

	public static final Map<Constants, BiConsumer<JPasswordField, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JPasswordField>(null, HANDLERS));
		HANDLERS.put(CONTENT_TEXT, Password::setText);
		HANDLERS.put(CONTENT_COLUMNS, Password::setColumns);
	}

	public Password(String value) {
		super(new JPasswordField(value), HANDLERS);
	}

	private static void setText(JPasswordField component, Object value) {
		component.setText(value == null ? "" : (String) value);
	}

	private static void setColumns(JPasswordField component, Object value) {
		component.setColumns(value == null ? 0 : ((Number) value).intValue());
	}
}
