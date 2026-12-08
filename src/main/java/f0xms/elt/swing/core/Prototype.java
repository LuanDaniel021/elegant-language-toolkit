
package f0xms.elt.swing.core;

import static f0xms.elt.swing.core.constants.Dimension.DIMENSION;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT;
import static f0xms.elt.swing.core.constants.State.STATE;
import static f0xms.elt.swing.core.constants.Style.STYLE;

import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;

public class Prototype<T> implements f0xms.elt.core.Prototype<T> {

	private final Map<Constants, BiConsumer<T, Object>> handlers;

	private final T root;

	public Prototype(T root, Map<Constants, BiConsumer<T, Object>> handlers) {
		this.root = root;
		this.handlers = handlers;
		put(STATE, this::setter);
		put(STYLE, this::setter);
		put(LAYOUT, this::setter);
		put(DIMENSION, this::setter);
	}

	@Override
	public Map<Constants, BiConsumer<T, Object>> getHandlers() {
		return handlers;
	}

	@Override
	public T getRoot() {
		return root;
	}

}
