
package f0xms.elt.core;

import java.util.Map;
import java.util.function.BiConsumer;

public interface Prototype<T> {

	T getRoot();

	Map<Constants, BiConsumer<T, Object>> getHandlers();

	default void put(Constants key, BiConsumer<T, Object> value) {

		if (key == null || value == null) {
			throw new IllegalArgumentException("Key and handler cannot be null.");
		}

		Map<Constants, BiConsumer<T, Object>> handlers = getHandlers();

		handlers.put(key, value);

	}

	default BiConsumer<T, Object> get(Constants key) {
		return getHandlers().get(key);
	}

	default void setter(T comp, Object value) {
		Fluent fluent = (Fluent) value;

		Object[] values = fluent.getValues();

		Constants[] keys = fluent.getKeys();

		for (int idx = 0; idx < keys.length; idx++) {

			Constants key = keys[idx];

			if (get(key) != null) {

				Object val = values[idx];

				if (val != null)

					get(key)

						.accept(comp, val);

			}

		}
	}

	default void set(Constants key, Object value) {

		BiConsumer<T, Object> handler = get(key);

		if (handler != null) {
			handler.accept(getRoot(), value);
		}

	}

}
