
package f0xms.elt.swing;

import javax.swing.JTextArea;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class TextArea {
	static final Prototype<JTextArea> PROTOTYPE = new Prototype<JTextArea>();

	static {

		PROTOTYPE.put(Style.FONT_NAME,  Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE,  Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackgroundColor);
		PROTOTYPE.put(Style.PADDING,    Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.VALUE, TextArea::setValue );
	}

	public static void setValue( JTextArea jComponent, Object value ) {
		String val = Toolset.asString(value);
		if (val != null) {
			jComponent.setText(val);
		} else {
			jComponent.setText("");
		}
	}
}
