
package f0xms.elt.swing;

import static f0xms.elt.swing.core.constants.State.STATE;
import static f0xms.elt.swing.core.constants.State.STATE_AUTOSCROLLS;
import static f0xms.elt.swing.core.constants.State.STATE_DOUBLE_BUFFERED;
import static f0xms.elt.swing.core.constants.State.STATE_ENABLED;
import static f0xms.elt.swing.core.constants.State.STATE_FOCUSABLE;
import static f0xms.elt.swing.core.constants.State.STATE_OPAQUE;
import static f0xms.elt.swing.core.constants.State.STATE_VISIBLE;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.Prototype;

public final class States extends Fluent<States> {

	//@formatter:off
	public static final Constants SET = STATE,
		AUTOSCROLLS     = STATE_AUTOSCROLLS,
		DOUBLE_BUFFERED = STATE_DOUBLE_BUFFERED,
		ENABLED         = STATE_ENABLED,
		FOCUSABLE       = STATE_FOCUSABLE,
		OPAQUE          = STATE_OPAQUE,
		VISIBLE         = STATE_VISIBLE;
	//@formatter:on

	States(Prototype<?> prototype) {
		super(prototype,
			AUTOSCROLLS,
			DOUBLE_BUFFERED,
			ENABLED,
			FOCUSABLE,
			OPAQUE,
			VISIBLE
		);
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
		return setValue(AUTOSCROLLS, value);
	}

	public States double_buffered(boolean value) {
		return setValue(DOUBLE_BUFFERED, value);
	}

	public States enabled(boolean value) {
		return setValue(ENABLED, value);
	}

	public States focusable(boolean value) {
		return setValue(FOCUSABLE, value);
	}

	public States opaque(boolean value) {
		return setValue(OPAQUE, value);
	}

	public States visible(boolean value) {
		return setValue(VISIBLE, value);
	}

}
