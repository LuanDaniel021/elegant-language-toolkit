
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JTextArea;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;

final class TextArea extends Element implements f0xms.elt.core.Adapter {

	static final Prototype<JTextArea> PROTOTYPE = new Prototype<JTextArea>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Content.TEXT, TextArea::setText);
	}

	public TextArea(String value, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> root.set(Content.TEXT, value), setup
		);
	}

	public static void setText(JTextArea jComponent, Object value) {
		String val = Toolset.util.asString(value);
		if (val != null) {
			jComponent.setText(val);
		}
		else {
			jComponent.setText("");
		}
	}

}
