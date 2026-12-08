package f0xms.elt.swing;

import static f0xms.elt.swing.core.constants.Content.CONTENT;
import static f0xms.elt.swing.core.constants.Content.CONTENT_ITEMS;
import static f0xms.elt.swing.core.constants.Content.CONTENT_MAXIMUM;
import static f0xms.elt.swing.core.constants.Content.CONTENT_MINIMUM;
import static f0xms.elt.swing.core.constants.Content.CONTENT_ROOT;
import static f0xms.elt.swing.core.constants.Content.CONTENT_SELECTED;
import static f0xms.elt.swing.core.constants.Content.CONTENT_SRC;
import static f0xms.elt.swing.core.constants.Content.CONTENT_TEXT;
import static f0xms.elt.swing.core.constants.Content.CONTENT_TOOLTIP_TEXT;
import static f0xms.elt.swing.core.constants.Content.CONTENT_VALUE;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Contents extends f0xms.elt.swing.core.Fluent<Contents> {

	//@formatter:off
	public static final Constants SET = CONTENT,
		ITEMS    = CONTENT_ITEMS,
		MAXIMUM  = CONTENT_MAXIMUM,
		MINIMUM  = CONTENT_MINIMUM,
		ROOT     = CONTENT_ROOT,
		SELECTED = CONTENT_SELECTED,
		SRC      = CONTENT_SRC,
		TEXT     = CONTENT_TEXT,
		TOOLTIP  = CONTENT_TOOLTIP_TEXT,
		VALUE    = CONTENT_VALUE;
	//@formatter:on

	Contents(Prototype<?> prototype) {
		super(prototype, ITEMS, MAXIMUM, MINIMUM, ROOT, SELECTED, SRC, TEXT, TOOLTIP, VALUE);
	}

	public Contents(Element element) {
		this(element.getPrototype());
	}

	public Contents() {
		this((Prototype<?>) null);
	}

	public static Contents to(Element element) {
		return new Contents(element.getPrototype());
	}

	public Contents items(Object[] value) {
		return setValue(ITEMS, value);
	}

	public Contents maximum(int value) {
		return setValue(MAXIMUM, value);
	}

	public Contents minimum(int value) {
		return setValue(MINIMUM, value);
	}

	public Contents selected(boolean value) {
		return setValue(SELECTED, value);
	}

	public Contents src(String value) {
		return setValue(SRC, value);
	}

	public Contents text(String value) {
		return setValue(TEXT, value);
	}

	public Contents tooltip_text(String value) {
		return setValue(TOOLTIP, value);
	}

	public Contents value(Object value) {
		return setValue(VALUE, value);
	}

	public Contents root(Element value) {
		return setValue(ROOT, value);
	}
}
