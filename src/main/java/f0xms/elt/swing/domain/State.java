
package f0xms.elt.swing.domain;

import static f0xms.elt.swing.core.Constants.STATE;
import static f0xms.elt.swing.core.Constants.STATE_AUTOSCROLLS;
import static f0xms.elt.swing.core.Constants.STATE_DOUBLE_BUFFERED;
import static f0xms.elt.swing.core.Constants.STATE_ENABLED;
import static f0xms.elt.swing.core.Constants.STATE_FOCUSABLE;
import static f0xms.elt.swing.core.Constants.STATE_OPAQUE;
import static f0xms.elt.swing.core.Constants.STATE_VISIBLE;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Domain;
import f0xms.elt.swing.utils.States;

public class State extends Domain {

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

	public State(Element element) {
		super(element);
	}

	public State() {
		super(null);
	}

	public static State to(Element element) {
		return new State(element);
	}

	public static Object[] valuesOf(State state) {
		States states = state.states;
		return new Object[] {
			states.getEnabled(),
			states.getVisible(),
			states.getFocusable(),
			states.getOpaque(),
			states.getDoubleBuffered(),
			states.getAutoscrolls(),
		};
	}

	public State enabled(boolean value) {
		states.setEnabled(value);
		handler(ENABLED, value);
		return this;
	}

	public State visible(boolean value) {
		states.setVisible(value);
		handler(VISIBLE, value);
		return this;
	}

	public State FOCUSABLE(boolean value) {
		states.setFocusable(value);
		handler(FOCUSABLE, value);
		return this;
	}

	public State opaque(boolean value) {
		states.setOpaque(value);
		handler(OPAQUE, value);
		return this;
	}

	public State double_buffered(boolean value) {
		states.setDoubleBuffered(value);
		handler(DOUBLE_BUFFERED, value);
		return this;
	}

	public State AUTOSCROLLS(boolean value) {
		states.setAutoscrolls(value);
		handler(AUTOSCROLLS, value);
		return this;
	}

}
