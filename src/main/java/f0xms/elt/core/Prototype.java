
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

	default void accept(Constants key, Object value) {
		if ( value != null ) {
			BiConsumer<T, Object> handler = get(key);

			if (handler != null) {
				handler.accept(getRoot(), value);
			}	
		}
	}

	default void setter(T comp, Object fluent) {
		((Fluent<?>) fluent).getValues()

			.forEach(

				(key, value) -> {

					if (get(key) != null) {

						if (value != null)

							get(key)

								.accept(comp, value);

					}

				}

			);

	}

}
