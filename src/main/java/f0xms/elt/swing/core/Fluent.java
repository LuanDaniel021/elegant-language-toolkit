
package f0xms.elt.swing.core;

import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;

public abstract class Fluent<T> implements f0xms.elt.core.Fluent<T> {

	private final Map<Constants, BiConsumer<T, Object>> handlers;

	private final Prototype<?> prototype;

	public Fluent(Map<Constants, BiConsumer<T, Object>> handlers, Prototype<?> prototype) {
		this.handlers = handlers;
		this.prototype = prototype;
	}

	@Override
	public Map<Constants, BiConsumer<T, Object>> getMethods() {
		return handlers;
	}

	@Override
	public Prototype<?> getPrototype() {
		return prototype;
	}

}
