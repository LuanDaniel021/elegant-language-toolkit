
package f0xms.elt.core;

import java.util.Map;

public interface Fluent<T> {

	Prototype<?> getPrototype();

	Map<Constants, Object> getValues();

	@SuppressWarnings("unchecked")
	default T apply(Fluent<T> fluent) {
		fluent.getValues()
			.forEach(
				(key, value) ->
					setValue(key, value)
			);
		return (T) this;
	}

	@SuppressWarnings("unchecked")
	default T setValue(Constants key, Object value) {
		Map<Constants, Object> values = getValues();

		if (values.containsKey(key))
			values.put(key, value);

		if (getPrototype() != null)
			getPrototype()
				.accept(
					key,
					value
				);

		return (T) this;
	}

}
