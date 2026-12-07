
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.STATE;
import static f0xms.elt.swing.core.Constants.STATE_AUTOSCROLLS;
import static f0xms.elt.swing.core.Constants.STATE_DOUBLE_BUFFERED;
import static f0xms.elt.swing.core.Constants.STATE_ENABLED;
import static f0xms.elt.swing.core.Constants.STATE_FOCUSABLE;
import static f0xms.elt.swing.core.Constants.STATE_OPAQUE;
import static f0xms.elt.swing.core.Constants.STATE_VISIBLE;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.Prototype;

public final class States extends Fluent<States> {

	private static final Map<Constants, BiConsumer<States, Object>> HANDLERS = new HashMap<>();

	//@formatter:off
	public static final Constants SET = STATE,
		AUTOSCROLLS     = STATE_AUTOSCROLLS,
		DOUBLE_BUFFERED = STATE_DOUBLE_BUFFERED,
		ENABLED         = STATE_ENABLED,
		FOCUSABLE       = STATE_FOCUSABLE,
		OPAQUE          = STATE_OPAQUE,
		VISIBLE         = STATE_VISIBLE;
		;
	static {
		HANDLERS.put(AUTOSCROLLS,     ( state, value ) -> state.autoscrolls    = (Boolean) value);
		HANDLERS.put(DOUBLE_BUFFERED, ( state, value ) -> state.doubleBuffered = (Boolean) value);
		HANDLERS.put(ENABLED,         ( state, value ) -> state.enabled        = (Boolean) value);
		HANDLERS.put(FOCUSABLE,       ( state, value ) -> state.focusable      = (Boolean) value);
		HANDLERS.put(OPAQUE,          ( state, value ) -> state.opaque         = (Boolean) value);
		HANDLERS.put(VISIBLE,         ( state, value ) -> state.visible        = (Boolean) value);
	}
	//@formatter:on

	protected Boolean autoscrolls;

	protected Boolean doubleBuffered;

	protected Boolean enabled;

	protected Boolean focusable;

	protected Boolean opaque;

	protected Boolean visible;

	States(Prototype<?> prototype) {
		super(HANDLERS, prototype);
	}

	public States(Element element) {
		this(element.getPrototype());
	}

	public States() {
		this((Prototype<?>) null);
	}

	public static States to(Element el) {
		return new States(el.getPrototype());
	}

	public States autoscrolls(boolean value) {
		return setValueWithKey(AUTOSCROLLS, value);
	}

	public States double_buffered(boolean value) {
		return setValueWithKey(DOUBLE_BUFFERED, value);
	}

	public States enabled(boolean value) {
		return setValueWithKey(ENABLED, value);
	}

	public States focusable(boolean value) {
		return setValueWithKey(FOCUSABLE, value);
	}

	public States opaque(boolean value) {
		return setValueWithKey(OPAQUE, value);
	}

	public States visible(boolean value) {
		return setValueWithKey(VISIBLE, value);
	}

}
