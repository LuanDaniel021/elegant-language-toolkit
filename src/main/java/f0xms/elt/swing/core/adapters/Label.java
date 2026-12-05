
package f0xms.elt.swing.core.adapters;

import java.awt.Font;
import java.util.function.Consumer;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Style;
import f0xms.elt.swing.core.Prototype;

public final class Label extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JLabel> PROTOTYPE = new Prototype<JLabel>();

	static {
		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Style.TEXT_ALIGN, Label::jLabelSetTextAlign);

		PROTOTYPE.put(Content.TEXT, Label::setText);

		PROTOTYPE.put(Content.SRC, Label::setIcon);
	}

	public Label(String value, Consumer<Element> setup) {
		super(PROTOTYPE,
			root -> {
				root.set(Style.FONT_STYLE, Font.PLAIN);
				root.set(Content.TEXT, value);
			},
			setup
		);
	}

	private static void setText(JLabel jComponent, Object value) {
		jComponent.setText((String) value);
	}

	private static void setIcon(JLabel jComponent, Object value) {
		ImageIcon val = null;

		if (value instanceof ImageIcon) {
			val = (ImageIcon) value;
		}

		if (value instanceof String) {
			val = new ImageIcon((String) value);
		}

		jComponent.setIcon(val);
	}

	static void jLabelSetTextAlign(JLabel jComponent, Object value) {
		jComponent.setHorizontalAlignment((Integer) value);
	}

}
