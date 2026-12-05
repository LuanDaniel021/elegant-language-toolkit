
package f0xms.elt.core;

import java.util.function.BiConsumer;

public interface Prototype<T> {

	void put(Constants key, BiConsumer<T, Object> value);

	BiConsumer<T, Object> get(Constants key);

}
