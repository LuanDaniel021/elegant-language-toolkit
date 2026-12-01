
package f0xms.elt.swing;

import f0xms.elt.core.Domain;
import f0xms.elt.core.Element;

public class Style extends Domain {

	public static final String
		TEXT_ALIGN       = "text-align",
		font_name        = "font-name",
		FONT_SIZE        = "font-size",
		FONT_COLOR       = "text-color",
		FONT_STYLE       = "font-style",
		FOREGROUND       = "foreground",
		BACKGROUND       = "background",
		PADDING          = "padding";

	public static final String[] KEYS = {
			FONT_SIZE,
			FONT_COLOR,
			FONT_STYLE,
			BACKGROUND,
			PADDING,
	};

	public Style(Element element) {
		super(element);
	}

	public static Style to(Element element) {
		return new Style(element);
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

	public Style font_bold(boolean value) {
		return font_style(value ? "bold" : "");
	}

	public Style background_color(String value) {
		return handler(BACKGROUND, value);
	}

	public Style padding(int value) {
		return handler(PADDING, Integer.toString(value));
	}

	public Style foreground(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	public Style font_name(String string) {
		// TODO Auto-generated method stub
		return this;
	}

	public Style border(String string) {
		// TODO Auto-generated method stub
		return this;
	}

	public Style text_align(String string) {
		// TODO Auto-generated method stub
		return this;
	}

}
