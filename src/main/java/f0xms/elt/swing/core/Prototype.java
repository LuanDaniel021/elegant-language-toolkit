
package f0xms.elt.swing.core;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.core.Fluent;
import f0xms.elt.swing.Dimension;
import f0xms.elt.swing.Layout;
import f0xms.elt.swing.Style;

public class Prototype<T> implements f0xms.elt.core.Prototype<T> {

	private final Map<Constants, BiConsumer<T, Object>> handlers = new HashMap<>();

	public Prototype() {
		handlers.put(Dimension.SET, this::setter);
		handlers.put(Layout.SET, this::setter);
		handlers.put(Style.SET, this::setter);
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

		for (int idx = 0; idx < fluent.getKeys().length; idx++) {

			Constants key = fluent.getKeys()[idx];

			if (get(key) != null) {

				Object val = values[idx];

				if (val != null)

					get(key)

						.accept(jComponent, val);

			}

		}

	}

}
