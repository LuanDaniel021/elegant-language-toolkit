
package f0xms.elt.swing;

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
import static f0xms.elt.swing.core.Constants.STYLE_TEXT_ALIGNMENT;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Insets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Toolset;

public final class Styles extends Fluent<Styles> {

	private static final Map<Constants, BiConsumer<Styles, Object>> map = new HashMap<>();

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
	static {
		map.put(BACKGROUND,     ( style, value ) -> style.background    = (Color)   value);
		map.put(BORDER,         ( style, value ) -> style.border        = (Border)  value);
		map.put(CURSOR,         ( style, value ) -> style.cursor        = (Cursor)  value);
		map.put(FONT,           ( style, value ) -> style.font          = (Font)    value);
		map.put(FONT_NAME,      ( style, value ) -> style.fontName      = (String)  value);
		map.put(FONT_SIZE,      ( style, value ) -> style.fontSize      = (Float)   value);
		map.put(FONT_STYLE,     ( style, value ) -> style.fontStyle     = (Integer) value);
		map.put(FONT_WEIGHT,    ( style, value ) -> style.fontWeight    = (Float)   value);
		map.put(FOREGROUND,     ( style, value ) -> style.foreground    = (Color)   value);
		map.put(TEXT_ALIGNMENT, ( style, value ) -> style.textAlignment = (Integer) value);
	}
	//@formatter:on

	protected Color background;

	protected Border border;

	protected Cursor cursor;

	protected Font font;

	protected String fontName;

	protected Float fontSize;

	protected Integer fontStyle;

	protected Float fontWeight;

	protected Color foreground;

	protected Integer textAlignment;

	Styles(Prototype<?> prototype) {
		super(map, prototype);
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
		return setValueWithKey(BACKGROUND, value);
	}

	public Styles background(String value) {
		return background(Toolset.getColor(value));
	}

	public Styles border(Border value) {
		return setValueWithKey(BORDER, value);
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
		return setValueWithKey(CURSOR, value);
	}

	public Styles cursor(int value) {
		return cursor(Cursor.getPredefinedCursor(value));
	}

	public Styles font(Font value) {
		return setValueWithKey(FONT, value);
	}

	public Styles font_name(String value) {
		return setValueWithKey(FONT_NAME, value);
	}

	public Styles font_size(int value) {
		return setValueWithKey(FONT_SIZE, (float) value);
	}

	public Styles font_style(String value) {
		return font_style(Toolset.getSwingConstant(value));
	}

	public Styles font_style(int value) {
		return setValueWithKey(FONT_STYLE, value);
	}

	public Styles font_weight(float value) {
		return setValueWithKey(FONT_WEIGHT, value);
	}

	public Styles foreground(Color value) {
		return setValueWithKey(FOREGROUND, value);
	}

	public Styles foreground(String value) {
		return foreground(Toolset.getColor(value));
	}

	public Styles text_alignment(String value) {
		return text_alignment(Toolset.getSwingConstant(value));
	}

	public Styles text_alignment(Integer value) {
		return setValueWithKey(TEXT_ALIGNMENT, value);
	}

	//@formatter:off
	@Override
	public Map<Constants, Object> getValues() {
		Map<Constants, Object> map = new HashMap<>();
		map.put(BACKGROUND,     background   );
		map.put(BORDER,         border       );
		map.put(CURSOR,         cursor       );
		map.put(FONT,           font         );
		map.put(FONT_NAME,      fontName     );
		map.put(FONT_SIZE,      fontSize     );
		map.put(FONT_STYLE,     fontStyle    );
		map.put(FONT_WEIGHT,    fontWeight   );
		map.put(FOREGROUND,     foreground   );
		map.put(TEXT_ALIGNMENT, textAlignment);
		return map;
	}

}
