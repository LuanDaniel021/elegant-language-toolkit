
package f0xms.elt.swing.core.adapters;

import java.awt.Font;
import java.util.function.Consumer;

import javax.swing.JButton;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Style;
import f0xms.elt.swing.core.Prototype;

public final class Button extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JButton> PROTOTYPE = new Prototype<JButton>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Style.TEXT_ALIGN, Button::jButtonSetTextAlign);

		PROTOTYPE.put(Content.TEXT, Button::setText);

	}

	public Button(String value, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> {
				root.set(Style.FONT_STYLE, Font.PLAIN);
				Style.to(root)
					.font_style(0);
			}, setup
		);

	}

	private static void setText(JButton jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	static void jButtonSetTextAlign(JButton jComponent, Object value) {
		jComponent.setHorizontalAlignment((Integer) value);
	}

}
