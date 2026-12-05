
package f0xms.elt.swing.core.adapters;

import java.util.function.Consumer;

import javax.swing.JTextArea;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class TextArea extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JTextArea> PROTOTYPE = new Prototype<JTextArea>();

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
		jComponent.setText(value == null ? "" : (String) value);
	}

}
