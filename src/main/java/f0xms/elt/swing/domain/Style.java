
package f0xms.elt.swing.domain;

import static f0xms.elt.swing.core.Constants.STYLE;
import static f0xms.elt.swing.core.Constants.STYLE_BACKGROUND;
import static f0xms.elt.swing.core.Constants.STYLE_BORDER;
import static f0xms.elt.swing.core.Constants.STYLE_CURSOR;
import static f0xms.elt.swing.core.Constants.STYLE_FONT;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_NAME;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_SIZE;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.Constants.STYLE_FONT_WEIGHT;
import static f0xms.elt.swing.core.Constants.STYLE_FOREGROUND;
import static f0xms.elt.swing.core.Constants.STYLE_TEXT_ALIGN;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.Toolset;
import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Domain;
import f0xms.elt.swing.utils.Appearance;
import f0xms.elt.swing.utils.Utils;

public class Style {

	public static final Constants SET = STYLE,
		CURSOR = STYLE_CURSOR,
		TEXT_ALIGN = STYLE_TEXT_ALIGN,
		FONT = STYLE_FONT,
		FONT_NAME = STYLE_FONT_NAME,
		FONT_SIZE = STYLE_FONT_SIZE,
		FONT_STYLE = STYLE_FONT_STYLE,
		FONT_WEIGHT = STYLE_FONT_WEIGHT,
		FOREGROUND = STYLE_FOREGROUND,
		BACKGROUND = STYLE_BACKGROUND,
		BORDER = STYLE_BORDER;

	public static final Constants[] KEYS = {
		CURSOR,
		TEXT_ALIGN,
		FONT,
		FONT_NAME,
		FONT_SIZE,
		FONT_STYLE,
		FONT_WEIGHT,
		FOREGROUND,
		BACKGROUND,
		BORDER
	};

	private Appearance appearance = new Appearance();
	
	private Domain domain;

	public Style(Element element) {
		domain = new Domain( element );
	}

	public Style() {
		this(null);
	}

	public static Style to(Element element) {
		return new Style(element);
	}

	public static Object[] valuesOf(Style style) {
		Appearance appearance = style.appearance;
		return new Object[] {
			appearance.getCursor(),
			appearance.getTextAlignment(),
			appearance.getFont(),
			appearance.getFontName(),
			appearance.getFontSize(),
			appearance.getFontStyle(),
			appearance.getFontWeight(),
			appearance.getForeground(),
			appearance.getBackground(),
			appearance.getBorder()
		};
	}

	public Style cursor(Cursor value) {
		appearance.setCursor(value);
		domain.handler(CURSOR, value);
		return this;
	}
	
	public Style cursor(int value) {
		return cursor( Cursor.getPredefinedCursor(value) );
	}
	
	public Style text_align(String value) {
		return text_align(Utils.TEXT_ALIGN.get(value.trim().toLowerCase()));
	}
	
	public Style text_align(Integer value) {
		appearance.setTextAlignment(value);
		domain.handler(TEXT_ALIGN, value);
		return this;
	}

	public Style font(Font value) {
		appearance.setFont(value);
		domain.handler(FONT, value);
		return this;
	}
	
	public Style font_name(String value) {
		appearance.setFontName(value);
		domain.handler(FONT_NAME, value);
		return this;
	}

	public Style font_size(int value) {
		appearance.setFontSize((float) value);
		domain.handler(FONT_SIZE, (float) value);
		return this;
	}

	public Style text_color(String value) {
		return foreground(value);
	}

	public Style font_style(String value) {
		return font_style(Utils.FONT_STYLE.get(value.trim().toLowerCase()));
	}

	public Style font_style(Integer value) {
		appearance.setFontStyle(value);
		domain.handler(FONT_STYLE, value);
		return this;
	}

	public Style font_weight(float value) {
		appearance.setFontWeight(value);
		domain.handler(FONT_WEIGHT, value);
		return this;
	}

	public Style background(Color value) {
		appearance.setBackground(value);
		domain.handler(BACKGROUND, value);
		return this;
	}

	public Style background(String value) {
		return background(Toolset.util.parseColor(value));
	}

	public Style foreground(Color value) {
		appearance.setForeground(value);
		domain.handler(FOREGROUND, value);
		return this;
	}

	public Style foreground(String value) {
		return foreground(Toolset.util.parseColor(value));
	}

	public Style border(Border value) {
		domain.handler(BORDER, value);
		appearance.setBorder(value);
		return this;
	}

	public Style border(Insets value) {
		return border(new EmptyBorder(value));
	}

	public Style border(int t, int l, int b, int r) {
		return border(new Insets(t, l, b, r));
	}

	public Style border(int value) {
		return border(value, value, value, value);
	}

	public Style border(int tb, int lr) {
		return border(tb, tb, lr, lr);
	}

}
