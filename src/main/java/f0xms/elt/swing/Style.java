
package f0xms.elt.swing;

public class Style extends Domain {

	public static final Constant
		TEXT_ALIGN = Constant.STYLE_TEXT_ALIGN,
		FONT_NAME  = Constant.STYLE_FONT_NAME,
		FONT_SIZE  = Constant.STYLE_FONT_SIZE,
		FONT_COLOR = Constant.STYLE_FONT_COLOR,
		FONT_STYLE = Constant.STYLE_FONT_STYLE,
		FOREGROUND = Constant.STYLE_FOREGROUND,
		BACKGROUND = Constant.STYLE_BACKGROUND,
		PADDING    = Constant.STYLE_PADDING,
		BORDER     = Constant.STYLE_BORDER;

	public static final Constant[]
		KEYS = {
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
