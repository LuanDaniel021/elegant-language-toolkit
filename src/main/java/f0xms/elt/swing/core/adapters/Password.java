
package f0xms.elt.swing.core.adapters;

import java.util.function.Consumer;

import javax.swing.JPasswordField;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class Password extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JPasswordField> PROTOTYPE = new Prototype<JPasswordField>();

	static {

		Component.setup(PROTOTYPE);

		//		PROTOTYPE.put(Style.TEXT_ALIGN, Input::jTextFieldSetTextAlign);

		PROTOTYPE.put(Content.TEXT, Password::setText);
	}

	public Password(String value, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> root.set(Content.TEXT, value), setup
		);
	}

	private static void setText(JPasswordField jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}
}
