
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.CONTENT;
import static f0xms.elt.swing.core.Constants.CONTENT_ITEMS;
import static f0xms.elt.swing.core.Constants.CONTENT_MAXIMUM;
import static f0xms.elt.swing.core.Constants.CONTENT_MINIMUM;
import static f0xms.elt.swing.core.Constants.CONTENT_ROOT;
import static f0xms.elt.swing.core.Constants.CONTENT_SELECTED;
import static f0xms.elt.swing.core.Constants.CONTENT_SRC;
import static f0xms.elt.swing.core.Constants.CONTENT_TEXT;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Contents extends f0xms.elt.swing.core.Fluent<Contents> {

	private static final Map<Constants, BiConsumer<Contents, Object>> HANDLERS = new HashMap<>();

	//@formatter:off
	static {
		HANDLERS.put(CONTENT_ITEMS,    ( content, value ) -> content.items    = (Object[]) value);
		HANDLERS.put(CONTENT_MAXIMUM,  ( content, value ) -> content.maximum  = (Integer)  value);
		HANDLERS.put(CONTENT_MINIMUM,  ( content, value ) -> content.minimum  = (Integer)  value);
		HANDLERS.put(CONTENT_SELECTED, ( content, value ) -> content.selected = (Boolean)  value);
		HANDLERS.put(CONTENT_SRC,      ( content, value ) -> content.src      = (String)   value);
		HANDLERS.put(CONTENT_TEXT,     ( content, value ) -> content.text     = (String)   value);
	}

	public static final Constants SET = CONTENT,
		ITEMS    = CONTENT_ITEMS,
		MAXIMUM  = CONTENT_MAXIMUM,
		MINIMUM  = CONTENT_MINIMUM,
		ROOT     = CONTENT_ROOT,
		SELECTED = CONTENT_SELECTED,
		SRC      = CONTENT_SRC,
		TEXT     = CONTENT_TEXT;
	//@formatter:on

	Contents(Prototype<?> prototype) {
		super(HANDLERS, prototype);
	}

	public Contents(Element element) {
		this(element.getPrototype());
	}

	public Contents() {
		this((Prototype<?>) null);
	}

	public static Contents to(Element el) {
		return new Contents(el.getPrototype());
	}

	protected Object[] items;

	protected Integer maximum;

	protected Integer minimum;

	protected Boolean selected;

	protected String src;

	protected String text;

	public Contents items(Object[] value) {
		return setValueWithKey(ITEMS, value);
	}

	public Contents maximum(int value) {
		return setValueWithKey(MAXIMUM, value);
	}

	public Contents minimum(int value) {
		return setValueWithKey(MINIMUM, value);
	}

	public Contents selected(boolean value) {
		return setValueWithKey(SELECTED, value);
	}

	public Contents src(String value) {
		return setValueWithKey(SRC, value);
	}

	public Contents text(String value) {
		return setValueWithKey(TEXT, value);
	}

	//@formatter:off
	@Override
	public Map<Constants, Object> getValues() {
		Map<Constants, Object> map = new HashMap<>();
		map.put(CONTENT_ITEMS,    items   );
		map.put(CONTENT_MAXIMUM,  maximum );
		map.put(CONTENT_MINIMUM,  minimum );
		map.put(CONTENT_SELECTED, selected);
		map.put(CONTENT_SRC,      src     );
		map.put(CONTENT_TEXT,     text    );
		return map;
	}

}
