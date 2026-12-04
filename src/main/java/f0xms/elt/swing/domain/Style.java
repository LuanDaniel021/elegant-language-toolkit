
package f0xms.elt.swing.domain;

import static f0xms.elt.swing.core.Constants.STYLE;
import static f0xms.elt.swing.core.Constants.STYLE_BACKGROUND;
import static f0xms.elt.swing.core.Constants.STYLE_BORDER;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_NAME;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_SIZE;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_WEIGHT;
import static f0xms.elt.swing.core.Constants.STYLE_FOREGROUND;
import static f0xms.elt.swing.core.Constants.STYLE_PADDING;
import static f0xms.elt.swing.core.Constants.STYLE_TEXT_ALIGN;
import static f0xms.elt.swing.core.Constants.STYLE_TEXT_COLOR;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Domain;

public class Style extends Domain {
	public static final Constants SET = STYLE,
		TEXT_ALIGN = STYLE_TEXT_ALIGN,
		FONT_NAME = STYLE_FONT_NAME,
		FONT_SIZE = STYLE_FONT_SIZE,
		TEXT_COLOR = STYLE_TEXT_COLOR,
		FONT_STYLE = STYLE_FONT_STYLE,
		FONT_WEIGHT = STYLE_FONT_WEIGHT,
		FOREGROUND = STYLE_FOREGROUND,
		BACKGROUND = STYLE_BACKGROUND,
		PADDING = STYLE_PADDING,
		BORDER = STYLE_BORDER;

	public static final Constants[] KEYS = {
		TEXT_ALIGN,
		FONT_NAME,
		FONT_SIZE,
		TEXT_COLOR,
		FONT_STYLE,
		FONT_WEIGHT,
		FOREGROUND,
		BACKGROUND,
		PADDING,
		BORDER
	};

	private String type = "default",
		textAlign,
		fontName,
		fontSize,
		textColor,
		fontStyle,
		fontWeight,
		foreground,
		background,
		padding,
		border;

	Style(Element element) {
		super(element);
	}

	public Style() {
		this(null);
	}

	public static Style to(Element element) {
		return new Style(element);
	}

	public static String[] valuesOf(Style style) {
		return new String[] {
			style.getTextAlign(),
			style.getFontName(),
			style.getFontSize(),
			style.getTextColor(),
			style.getFontStyle(),
			style.getFontWeight(),
			style.getForeground(),
			style.getBackground(),
			style.getPadding(),
			style.getBorder()
		};
	}

	public Style text_align(String value) {
		handler(TEXT_ALIGN, value);
		setTextAlign(value);
		return this;
	}

	public Style font_name(String value) {
		handler(FONT_NAME, value);
		setFontName(value);
		return this;
	}

	public Style font_size(int value) {
		String val = Integer.toString(value);
		handler(FONT_SIZE, val);
		setFontSize(val);
		return this;
	}

	public Style text_color(String value) {
		handler(TEXT_COLOR, value);
		setTextColor(value);
		return this;
	}

	public Style font_style(int value) {
		return font_style(Integer.toString(value));
	}

	public Style font_style(String value) {

		String val = value;

		if (val == null) {
			val = "";
		}

		val = value.trim().toLowerCase();

		String cur = fontStyle;

		if (!val.isEmpty() && cur != null) {

			if (val.equals("italic") && cur.equals("bold")) {
				val = "italic-bold";
			}
			else if (val.equals("bold") && cur.equals("italic")) {
				val = "italic-bold";
			}

		}

		handler(FONT_STYLE, val);
		setFontStyle(val);
		return this;
	}

	public Style font_weight(float value) {
		return font_weight(Float.toString(value));
	}

	public Style font_weight(String value) {
		handler(FONT_WEIGHT, value);
		setFontWeight(value);
		return this;
	}

	public Style background(String value) {
		handler(BACKGROUND, value);
		setBackground(value);
		return this;
	}

	public Style foreground(String value) {
		handler(FOREGROUND, value);
		setForeground(value);
		return this;
	}

	public Style padding(int value) {
		String val = Integer.toString(value);
		handler(PADDING, val);
		setPadding(val);
		return this;
	}

	public Style border(String value) {
		handler(BORDER, value);
		setBorder(value);
		return this;
	}

	// TODO get/set

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTextAlign() {
		return textAlign;
	}

	public void setTextAlign(String textAlign) {
		this.textAlign = textAlign;
	}

	public String getFontName() {
		return fontName;
	}

	public void setFontName(String fontName) {
		this.fontName = fontName;
	}

	public String getFontSize() {
		return fontSize;
	}

	public void setFontSize(String fontSize) {
		this.fontSize = fontSize;
	}

	public String getTextColor() {
		return textColor;
	}

	public void setTextColor(String textColor) {
		this.textColor = textColor;
	}

	public String getFontStyle() {
		return fontStyle;
	}

	public void setFontStyle(String fontStyle) {
		this.fontStyle = fontStyle;
	}

	public String getFontWeight() {
		return fontWeight;
	}

	public void setFontWeight(String fontWeight) {
		this.fontWeight = fontWeight;
	}

	public String getForeground() {
		return foreground;
	}

	public void setForeground(String foreground) {
		this.foreground = foreground;
	}

	public String getBackground() {
		return background;
	}

	public void setBackground(String background) {
		this.background = background;
	}

	public String getPadding() {
		return padding;
	}

	public void setPadding(String padding) {
		this.padding = padding;
	}

	public String getBorder() {
		return border;
	}

	public void setBorder(String border) {
		this.border = border;
	}

}
