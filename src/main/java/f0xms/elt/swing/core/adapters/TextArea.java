package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_COLUMNS;
import static f0xms.elt.swing.core.constants.Content.CONTENT_ROWS;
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
		HANDLERS.put(CONTENT_COLUMNS, TextArea::setColumns);
		HANDLERS.put(CONTENT_ROWS, TextArea::setRows);
	}

	public TextArea(String value) {
		super(new JTextArea(value), HANDLERS);
	}

	private static void setText(JTextArea component, Object value) {
		component.setText(value == null ? "" : (String) value);
	}

	private static void setColumns(JTextArea component, Object value) {
		component.setColumns(value == null ? 0 : ((Number) value).intValue());
	}

	private static void setRows(JTextArea component, Object value) {
		component.setRows(value == null ? 0 : ((Number) value).intValue());
	}
}
