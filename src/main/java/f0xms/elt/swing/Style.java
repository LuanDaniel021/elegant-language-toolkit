
package f0xms.elt.swing;

public class Style extends Domain {

	public static final String
		TEXT_ALIGN = "text-align",
		FONT_NAME  = "font-name",
		FONT_SIZE  = "font-size",
		FONT_COLOR = "text-color",
		FONT_STYLE = "font-style",
		FOREGROUND = "foreground",
		BACKGROUND = "background",
		PADDING    = "padding",
		BORDER      = "border";

	public static final String[] KEYS = {
			TEXT_ALIGN,
			FONT_NAME,
			FONT_SIZE,
			FONT_COLOR,
			FONT_STYLE,
			FOREGROUND,
			BACKGROUND,
			PADDING,
			BORDER,
	};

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

	public Style font_bold(boolean value) {
		return font_style(value ? "bold" : "");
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

	public Style text_align(String value) {
		return handler(TEXT_ALIGN, value);
	}

}
