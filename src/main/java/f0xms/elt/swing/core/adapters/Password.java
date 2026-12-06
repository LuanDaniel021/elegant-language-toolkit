
package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JPasswordField;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.core.Prototype;

public final class Password extends Prototype<JPasswordField> {

	public static final Map<Constants, BiConsumer<JPasswordField, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JPasswordField>(null, HANDLERS));

		//		PROTOTYPE.put(Style.TEXT_ALIGN, Input::jTextFieldSetTextAlign);

		HANDLERS.put(Content.TEXT, Password::setText);
	}

	public Password(String value, Consumer<?> setup) {
		super( new JPasswordField(value), HANDLERS );
	}

	private static void setText(JPasswordField jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}
}
