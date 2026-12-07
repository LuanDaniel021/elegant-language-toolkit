
package f0xms.elt.core;

import java.util.Map;
import java.util.function.BiConsumer;

public interface Fluent<T> {

	Prototype<?> getPrototype();

	Map<Constants, Object> getValues();

	Map<Constants, BiConsumer<T, Object>> getMethods();

	@SuppressWarnings("unchecked")
	default T setValueWithKey(Constants key, Object value) {
		T self = (T) this;
		if (getMethod(key) != null)
			getMethod(key)
				.accept(
					self,
					value
				);
		if (getPrototype() != null)
			getPrototype()
				.accept(
					key,
					value
				);
		return self;
	}

	@SuppressWarnings("unchecked")
	default <R extends Fluent<T>> T apply(R fluent) {
		T self = (T) this;

		fluent.getValues()

			.forEach(

				(key, value) -> {

					if (value != null) {

						setValueWithKey(key, value);

					}

				}

			);

		return self;
	}

	default BiConsumer<T, Object> getMethod(Constants key) {
		return getMethods().get(key);
	}

}
