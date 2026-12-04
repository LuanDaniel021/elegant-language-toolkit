
package f0xms.elt.swing.core;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.domain.Style;

public class Prototype<T> {

	private final Map<Constants, BiConsumer<T, Object>> handlers;

	public Prototype() {
		this.handlers = new HashMap<>();

		handlers.put(Style.SET, this::setStyle);

	}

	public void put(Constants key, BiConsumer<T, Object> value) {
		if (key == null || value == null) {
			throw new IllegalArgumentException("Key and handler cannot be null.");
		}
		this.handlers.put(key, value);
	}

	public BiConsumer<T, Object> get(Constants key) {
		return this.handlers.get(key);
	}

	private void setStyle(T jComponent, Object value) {

		Object[] values = Style.valuesOf((Style) value);

		for (int idx = 0; idx < Style.KEYS.length; idx++) {

			Constants key = Style.KEYS[idx];

			if (get(key) != null) {

				Object val = values[idx];

				if (val != null)

					get(key)

						.accept(jComponent, val);

			}

		}

	}

}
