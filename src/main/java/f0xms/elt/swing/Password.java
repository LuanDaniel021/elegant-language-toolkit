
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JPasswordField;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;

final class Password extends Element implements f0xms.elt.core.Adapter {

	static final Prototype<JPasswordField> PROTOTYPE = new Prototype<JPasswordField>();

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
		String val = Toolset.util.asString(value);

		if (val != null) {
			jComponent.setText(val);
		}
		else {
			jComponent.setText("");
		}
	}
}
