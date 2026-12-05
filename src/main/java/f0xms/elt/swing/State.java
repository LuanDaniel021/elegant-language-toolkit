
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.STATE;
import static f0xms.elt.swing.core.Constants.STATE_AUTOSCROLLS;
import static f0xms.elt.swing.core.Constants.STATE_DOUBLE_BUFFERED;
import static f0xms.elt.swing.core.Constants.STATE_ENABLED;
import static f0xms.elt.swing.core.Constants.STATE_FOCUSABLE;
import static f0xms.elt.swing.core.Constants.STATE_OPAQUE;
import static f0xms.elt.swing.core.Constants.STATE_VISIBLE;

import f0xms.elt.core.Element;
import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.utils.States;

public class State implements f0xms.elt.core.Fluent {

	public static final Constants SET = STATE,
		ENABLED = STATE_ENABLED,
		VISIBLE = STATE_VISIBLE,
		FOCUSABLE = STATE_FOCUSABLE,
		OPAQUE = STATE_OPAQUE,
		DOUBLE_BUFFERED = STATE_DOUBLE_BUFFERED,
		AUTOSCROLLS = STATE_AUTOSCROLLS;

	public static final Constants[] KEYS = {
		ENABLED,
		VISIBLE,
		FOCUSABLE,
		OPAQUE,
		DOUBLE_BUFFERED,
		AUTOSCROLLS,
	};

	private States states = new States();

	Fluent fluent;

	public State(Element element) {
		fluent = new Fluent(element);
	}

	public State() {
		this(null);
	}

	public static State to(Element element) {
		return new State(element);
	}

	@Override
	public Object[] getValues() {
		return new Object[] {
			states.getEnabled(),
			states.getVisible(),
			states.getFocusable(),
			states.getOpaque(),
			states.getDoubleBuffered(),
			states.getAutoscrolls(),
		};
	}

	@Override
	public Constants[] getKeys() {
		return KEYS;
	}

	public State enabled(boolean value) {
		states.setEnabled(value);
		fluent.handler(ENABLED, value);
		return this;
	}

	public State visible(boolean value) {
		states.setVisible(value);
		fluent.handler(VISIBLE, value);
		return this;
	}

	public State FOCUSABLE(boolean value) {
		states.setFocusable(value);
		fluent.handler(FOCUSABLE, value);
		return this;
	}

	public State opaque(boolean value) {
		states.setOpaque(value);
		fluent.handler(OPAQUE, value);
		return this;
	}

	public State double_buffered(boolean value) {
		states.setDoubleBuffered(value);
		fluent.handler(DOUBLE_BUFFERED, value);
		return this;
	}

	public State autoscrolls(boolean value) {
		states.setAutoscrolls(value);
		fluent.handler(AUTOSCROLLS, value);
		return this;
	}

}
