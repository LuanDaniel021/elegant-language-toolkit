
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_SRC;
import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.constants.Style.STYLE_TEXT_ALIGNMENT;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class Label extends Prototype<JLabel> {

	public static final Map<Constants, BiConsumer<JLabel, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JLabel>(null, HANDLERS));

		HANDLERS.put(STYLE_TEXT_ALIGNMENT, Label::jLabelSetTextAlign);

		HANDLERS.put(CONTENT_TEXT, Label::setText);

		HANDLERS.put(CONTENT_SRC, Label::setIcon);
	}

	public Label(String value) {
		super(new JLabel(value), HANDLERS);
		accept(STYLE_FONT_STYLE, Font.PLAIN);
	}

	private static void setText(JLabel jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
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
		jComponent.setHorizontalAlignment(value == null ? javax.swing.SwingConstants.CENTER : (Integer) value);
	}

}
