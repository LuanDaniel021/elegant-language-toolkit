
package f0xms.elt.swing;

import static f0xms.elt.swing.core.constants.Style.STYLE;
import static f0xms.elt.swing.core.constants.Style.STYLE_BACKGROUND;
import static f0xms.elt.swing.core.constants.Style.STYLE_BORDER;
import static f0xms.elt.swing.core.constants.Style.STYLE_CURSOR;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_NAME;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_SIZE;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_STYLE;
import static f0xms.elt.swing.core.constants.Style.STYLE_FONT_WEIGHT;
import static f0xms.elt.swing.core.constants.Style.STYLE_FOREGROUND;
import static f0xms.elt.swing.core.constants.Style.STYLE_TEXT_ALIGNMENT;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Toolset;

public final class Styles extends Fluent<Styles> {

	//@formatter:off
	public static final Constants SET = STYLE,
		BACKGROUND      = STYLE_BACKGROUND,
		BORDER          = STYLE_BORDER,
		CURSOR          = STYLE_CURSOR,
		FONT            = STYLE_FONT,
		FONT_NAME       = STYLE_FONT_NAME,
		FONT_SIZE       = STYLE_FONT_SIZE,
		FONT_STYLE      = STYLE_FONT_STYLE,
		FONT_WEIGHT     = STYLE_FONT_WEIGHT,
		FOREGROUND      = STYLE_FOREGROUND,
		TEXT_ALIGNMENT  = STYLE_TEXT_ALIGNMENT;
	//@formatter:on

	Styles(Prototype<?> prototype) {
		super(prototype,
			BACKGROUND,
			BORDER,
			CURSOR,
			FONT,
			FONT_NAME,
			FONT_SIZE,
			FONT_STYLE,
			FONT_WEIGHT,
			FOREGROUND,
			TEXT_ALIGNMENT
		);
	}

	public Styles(Element element) {
		this(element.getPrototype());
	}

	public Styles() {
		this((Prototype<?>) null);
	}

	public static Styles to(Element el) {
		return new Styles(el.getPrototype());
	}

	public Styles background(Color value) {
		return setValue(BACKGROUND, value);
	}

	public Styles background(String value) {
		return background(Toolset.getColor(value));
	}

	public Styles border(Border value) {
		return setValue(BORDER, value);
	}

	public Styles border(Insets value) {
		return border(new EmptyBorder(value));
	}

	public Styles border(int t, int l, int b, int r) {
		return border(new Insets(t, l, b, r));
	}

	public Styles border(int value) {
		return border(value, value, value, value);
	}

	public Styles border(int tb, int lr) {
		return border(tb, lr, tb, lr);
	}

	public Styles cursor(Cursor value) {
		return setValue(CURSOR, value);
	}

	public Styles cursor(int value) {
		return cursor(Cursor.getPredefinedCursor(value));
	}

	public Styles font(Font value) {
		return setValue(FONT, value);
	}

	public Styles font_name(String value) {
		return setValue(FONT_NAME, value);
	}

	public Styles font_size(int value) {
		return setValue(FONT_SIZE, (float) value);
	}

	public Styles font_style(String value) {
		return font_style(Toolset.getSwingConstant(value));
	}

	public Styles font_style(int value) {
		return setValue(FONT_STYLE, value);
	}

	public Styles font_weight(float value) {
		return setValue(FONT_WEIGHT, value);
	}

	public Styles foreground(Color value) {
		return setValue(FOREGROUND, value);
	}

	public Styles foreground(String value) {
		return foreground(Toolset.getColor(value));
	}

	public Styles text_alignment(String value) {
		return text_alignment(Toolset.getSwingConstant(value));
	}

	public Styles text_alignment(Integer value) {
		return setValue(TEXT_ALIGNMENT, value);
	}

}
