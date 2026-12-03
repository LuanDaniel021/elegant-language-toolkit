
package f0xms.elt.swing;

import javax.swing.JRadioButton;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;
import f0xms.elt.swing.domain.Style;

final class RadioButton {

	static final Prototype<JRadioButton> PROTOTYPE = new Prototype<JRadioButton>();

	static {

		PROTOTYPE.put(Style.FONT_NAME, Toolset::jComponentSetFontName);
		PROTOTYPE.put(Style.FONT_SIZE, Toolset::jComponentSetFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Toolset::jComponentSetFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.FOREGROUND, Toolset::jComponentSetFontColor);
		PROTOTYPE.put(Style.BACKGROUND, Toolset::jComponentSetBackgroundColor);
		PROTOTYPE.put(Style.PADDING, Toolset::jComponentSetBorder);
		PROTOTYPE.put(Style.TEXT_ALIGN, Toolset::jComponentSetTextAlign);

		PROTOTYPE.put(Content.TEXT, RadioButton::setText);
		PROTOTYPE.put(Content.SELECTED, RadioButton::setSelected);
	}

	private static void setText(JRadioButton jComponent, Object value) {
		String val = Toolset.asString(value);

		if (val == null) {
			jComponent.setText("");
		} else {
			jComponent.setText(val);
		}
	}

	private static void setSelected(JRadioButton jComponent, Object value) {
		jComponent.setSelected(Boolean.TRUE.equals(value));
	}

}
