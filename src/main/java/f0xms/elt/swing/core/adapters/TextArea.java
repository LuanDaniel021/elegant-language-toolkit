
package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JTextArea;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.core.Prototype;

public final class TextArea extends Prototype<JTextArea> {

	public static final Map<Constants, BiConsumer<JTextArea, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JTextArea>(null, HANDLERS));
		HANDLERS.put(Content.TEXT, TextArea::setText);
	}

	public TextArea(String value, Consumer<?> setup) {
		super( new JTextArea(value), HANDLERS );
	}

	public static void setText(JTextArea jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

}
