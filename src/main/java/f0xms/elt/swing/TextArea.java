
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JTextArea;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class TextArea extends Element implements f0xms.elt.core.Adapter
{
	static final Prototype<JTextArea> PROTOTYPE = new Prototype<JTextArea>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.TEXT_COLOR, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetTextColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackground);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);

		PROTOTYPE.put(Style.SET, TextArea::setStyle);

		PROTOTYPE.put(Content.TEXT, TextArea::setText);
	}

	public TextArea(String value, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> root.set(Content.TEXT, value), setup
		);
	}

	public static void setText(JTextArea jComponent, Object value) {
		String val = Toolset.asString(value);
		if (val != null) {
			jComponent.setText(val);
		}
		else {
			jComponent.setText("");
		}
	}

	private static void setStyle(JTextArea jComponent, Object value) {
		String[] values = Style.valuesOf((Style) value);
		for (int idx = 0; idx < Style.KEYS.length; idx++) {
			Constants key = Style.KEYS[idx];
			if (PROTOTYPE.get(key) != null) {
				String val = values[idx];
				if (val != null)
					PROTOTYPE.get(key)
						.accept(jComponent, val);
			}
		}
	}
}
