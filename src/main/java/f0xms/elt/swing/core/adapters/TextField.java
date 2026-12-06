
package f0xms.elt.swing.core.adapters;

import java.awt.Font;
import java.util.function.Consumer;

import javax.swing.JTextField;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Style;
import f0xms.elt.swing.core.Prototype;

public final class TextField extends Element {

	public static final Prototype<JTextField> PROTOTYPE = new Prototype<>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Style.TEXT_ALIGN, TextField::setTextAlign);

		PROTOTYPE.put(Content.TEXT, TextField::setText);
	}

	public TextField(Object value, Consumer<Element> setup) {
		super(PROTOTYPE,
			root -> {
				root.set(Style.FONT_STYLE, Font.PLAIN);
				root.set(Content.TEXT, value);
				root.set(Content.PLACEHOLDER, null);
			}, setup
		);

	}

	private static void setText(JTextField jComponent, Object value) {
		jComponent.setText((String) value);
	}

	private static void setTextAlign(JTextField jComponent, Object value) {
		jComponent.setHorizontalAlignment((Integer) value);
	}

}
