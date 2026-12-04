
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class Label extends Element implements f0xms.elt.core.Adapter {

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
				root.set(Style.FONT_STYLE, "PLAIN");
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
		String val = (String) value;

		String align = val.toLowerCase();
		int horizontal;
		if ("left".equals(align)) {
			horizontal = SwingConstants.LEFT;
		}
		else if ("center".equals(align)) {
			horizontal = SwingConstants.CENTER;
		}
		else if ("right".equals(align)) {
			horizontal = SwingConstants.RIGHT;
		}
		else {
			throw new IllegalArgumentException("Unsupported text alignment: " + value);
		}

		jComponent.setHorizontalAlignment(horizontal);
	}

}
