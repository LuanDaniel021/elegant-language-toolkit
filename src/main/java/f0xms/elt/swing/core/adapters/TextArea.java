
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JTextArea;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class TextArea extends Prototype<JTextArea> {

	public static final Map<Constants, BiConsumer<JTextArea, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JTextArea>(null, HANDLERS));
		HANDLERS.put(CONTENT_TEXT, TextArea::setText);
	}

	public TextArea(String value) {
		super(new JTextArea(value), HANDLERS);
	}

	public static void setText(JTextArea jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

}
