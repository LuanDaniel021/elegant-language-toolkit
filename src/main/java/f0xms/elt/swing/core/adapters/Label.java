
package f0xms.elt.swing.core.adapters;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.Style;
import f0xms.elt.swing.core.Prototype;

public final class Label extends Prototype<JLabel> {

	public static final Map<Constants, BiConsumer<JLabel, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JLabel>(null, HANDLERS));

		HANDLERS.put(Style.TEXT_ALIGN, Label::jLabelSetTextAlign);

		HANDLERS.put(Content.TEXT, Label::setText);

		HANDLERS.put(Content.SRC, Label::setIcon);
	}

	public Label(String value, Consumer<Element> setup) {
		super(new JLabel(value), HANDLERS );
		set(Style.FONT_STYLE, Font.PLAIN);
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
