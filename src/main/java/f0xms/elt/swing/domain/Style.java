
package f0xms.elt.swing.domain;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Constant;
import f0xms.elt.swing.core.Domain;

import static f0xms.elt.swing.core.Constant.*; 

public class Style extends Domain
{
	public static final Constant
		TEXT_ALIGN  = STYLE_TEXT_ALIGN,
		FONT_NAME   = STYLE_FONT_NAME,
		FONT_SIZE   = STYLE_FONT_SIZE,
		FONT_COLOR  = STYLE_FONT_COLOR,
		FONT_STYLE  = STYLE_FONT_STYLE,
		FONT_WEIGHT = STYLE_FONT_WEIGHT,
		FOREGROUND  = STYLE_FOREGROUND,
		BACKGROUND  = STYLE_BACKGROUND,
		PADDING     = STYLE_PADDING,
		BORDER      = STYLE_BORDER;

	public Style( Element element ) {
		super(element);
	}

	public static Style to(Element element) {
		return new Style( element );
	}

	public Style font_size(int value) {
		return handler(FONT_SIZE, Integer.toString(value));
	}

	public Style text_color(String value) {
		return handler(FONT_COLOR, value);
	}

	public Style font_style(String value) {
		return handler(FONT_STYLE, value);
	}
	
	public Style font_weight(String value) {
		return handler(FONT_WEIGHT, value);
	}

	public Style font_bold(boolean value) {
		return font_weight(value ? "bold" : "");
	}
	
	public Style font_bold() {
		return font_bold(true);
	}

	public Style background_color(String value) {
		return handler(BACKGROUND, value);
	}

	public Style padding(int value) {
		return handler(PADDING, Integer.toString(value));
	}

	public Style foreground(String value) {
		return handler(FOREGROUND, value);
	}

	public Style font_name(String value) {
		return handler(FONT_NAME, value);
	}

	public Style border(String value) {
		return handler(BORDER, value);
	}

	public Style text_align(String center) {
		return handler(TEXT_ALIGN, center);
	}

}
