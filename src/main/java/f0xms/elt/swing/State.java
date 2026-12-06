
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.STATE;
import static f0xms.elt.swing.core.Constants.STATE_AUTOSCROLLS;
import static f0xms.elt.swing.core.Constants.STATE_DOUBLE_BUFFERED;
import static f0xms.elt.swing.core.Constants.STATE_ENABLED;
import static f0xms.elt.swing.core.Constants.STATE_FOCUSABLE;
import static f0xms.elt.swing.core.Constants.STATE_OPAQUE;
import static f0xms.elt.swing.core.Constants.STATE_VISIBLE;

import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Prototype;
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

	Element element;

	public State(Element element) {
		this.element = element;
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
		apply(ENABLED, value);
		return this;
	}

	public State visible(boolean value) {
		states.setVisible(value);
		apply(VISIBLE, value);
		return this;
	}

	public State FOCUSABLE(boolean value) {
		states.setFocusable(value);
		apply(FOCUSABLE, value);
		return this;
	}

	public State opaque(boolean value) {
		states.setOpaque(value);
		apply(OPAQUE, value);
		return this;
	}

	public State double_buffered(boolean value) {
		states.setDoubleBuffered(value);
		apply(DOUBLE_BUFFERED, value);
		return this;
	}

	public State autoscrolls(boolean value) {
		states.setAutoscrolls(value);
		apply(AUTOSCROLLS, value);
		return this;
	}

	@Override
	public Prototype<?> getPrototype() {
		return element.getPrototype();
	}

}
