package f0xms.elt.swing;

import javax.swing.JComponent;

public class Style {

	public static final String
		TEXT_ALIGN = "text-align",
		font_name = "font-name",
		FONT_SIZE = "font-size",
		FONT_COLOR = "text-color",
		FONT_STYLE = "font-style",
		FOREGROUND = "foreground",
		BACKGROUND = "background",
		PADDING = "padding",
		BORDER = "border";

	public static final String[] KEYS = {
		TEXT_ALIGN,
		font_name,
		FONT_SIZE,
		FONT_COLOR,
		FONT_STYLE,
		FOREGROUND,
		BACKGROUND,
		PADDING,
		BORDER
	};

	private final Element element;
	private final JComponent component;

	public Style(Element element) {
		if (element == null) {
			throw new IllegalArgumentException("Element cannot be null.");
		}
		this.element = element;
		this.component = null;
	}

	public Style(JComponent component) {
		if (component == null) {
			throw new IllegalArgumentException("Component cannot be null.");
		}
		this.element = null;
		this.component = component;
	}

	public static Style to(Element element) {
		return new Style(element);
	}

	public static Style to(JComponent component) {
		return new Style(component);
	}

	private Style handler(Object key, Object value) {
		if (component != null) {
			Factory.handler(component, key, value);
		} else {
			element.put(key, value);
		}
		return this;
	}

	public Style font_size(int value) {
		return handler(FONT_SIZE, value);
	}

	public Style text_color(String value) {
		return handler(FONT_COLOR, value);
	}

	public Style font_style(String value) {
		return handler(FONT_STYLE, value);
	}

	public Style font_bold(boolean value) {
		return font_style(value ? "bold" : "plain");
	}

	public Style background_color(String value) {
		return handler(BACKGROUND, value);
	}

	public Style foreground(String value) {
		return handler(FOREGROUND, value);
	}

	public Style padding(int value) {
		return handler(PADDING, value);
	}

	public Style font_name(String value) {
		return handler(font_name, value);
	}

	public Style border(String value) {
		return handler(BORDER, value);
	}

	public Style text_align(String value) {
		return handler(TEXT_ALIGN, value);
	}
}
