
package f0xms.elt.swing;

import f0xms.elt.core.Domain;
import f0xms.elt.core.Element;

public class Style extends Domain {

	public static final String
		FONT_SIZE        = "font-size",
		FONT_COLOR       = "text-color",
		FONT_STYLE       = "font-style",
		BACKGROUND_COLOR = "background-color",
		PADDING          = "padding";
	
	public static final String[] KEYS = {
			FONT_SIZE,
			FONT_COLOR,
			FONT_STYLE,
			BACKGROUND_COLOR,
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
		return handler(BACKGROUND_COLOR, value);
	}

	public Style padding(int value) {
		return handler(PADDING, Integer.toString(value));
	}

}
