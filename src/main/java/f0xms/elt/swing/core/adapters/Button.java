
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.constants.Style.STYLE_TEXT_ALIGNMENT;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JButton;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class Button extends Prototype<JButton> {

	public static final Map<Constants, BiConsumer<JButton, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JButton>(null, HANDLERS));
		HANDLERS.put(STYLE_TEXT_ALIGNMENT, Button::setTextAlign);
		HANDLERS.put(CONTENT_TEXT, Button::setText);
	}

	public Button(String value) {
		super(new JButton(value), HANDLERS);
		accept(STYLE_FONT_STYLE, Font.PLAIN);
	}

	private static void setText(JButton jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	static void setTextAlign(JButton jComponent, Object value) {
		jComponent.setHorizontalAlignment(value == null ? javax.swing.SwingConstants.CENTER : (Integer) value);
	}

}
