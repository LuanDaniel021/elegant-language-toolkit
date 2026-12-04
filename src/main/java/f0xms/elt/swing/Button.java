
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JButton;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class Button extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JButton> PROTOTYPE = new Prototype<JButton>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Style.TEXT_ALIGN, Button::jButtonSetTextAlign);

		PROTOTYPE.put(Content.TEXT, Button::setText);

	}

	public Button(String value, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> {
				root.set(Content.TEXT, value);
				Style.to(root)
					.font_style(0);
			}, setup
		);

	}

	private static void setText(JButton jComponent, Object value) {
		String val = Toolset.util.asString(value);
		if (val != null) {
			jComponent.setText(val);
		}
		else {
			jComponent.setText("");
		}
	}

	static void jButtonSetTextAlign(JButton jComponent, Object value) {
		jComponent.setHorizontalAlignment((Integer) value);
	}

}
