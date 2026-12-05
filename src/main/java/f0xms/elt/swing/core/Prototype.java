
package f0xms.elt.swing.core;

import static f0xms.elt.swing.core.Constants.DIMENSION;
import static f0xms.elt.swing.core.Constants.LAYOUT;
import static f0xms.elt.swing.core.Constants.STATE;
import static f0xms.elt.swing.core.Constants.STYLE;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.core.Fluent;

public class Prototype<T> implements f0xms.elt.core.Prototype<T> {

	private final Map<Constants, BiConsumer<T, Object>> handlers = new HashMap<>();

	public Prototype() {
		handlers.put(DIMENSION, this::setter);
		handlers.put(LAYOUT, this::setter);
		handlers.put(STYLE, this::setter);
		handlers.put(STATE, this::setter);
	}

	@Override
	public void put(Constants key, BiConsumer<T, Object> value) {
		if (key == null || value == null) {
			throw new IllegalArgumentException("Key and handler cannot be null.");
		}
		this.handlers.put(key, value);
	}

	@Override
	public BiConsumer<T, Object> get(Constants key) {
		return this.handlers.get(key);
	}

	private void setter(T jComponent, Object value) {
		Fluent fluent = (Fluent) value;

		Object[] values = fluent.getValues();

		Constants[] keys = fluent.getKeys();

		for (int idx = 0; idx < keys.length; idx++) {

			Constants key = keys[idx];

			if (get(key) != null) {

				Object val = values[idx];

				if (val != null)

					get(key)

						.accept(jComponent, val);

			}

		}
	}

}
