
package f0xms.elt.swing.core;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class Prototype<T> {

	private final Map<Constant, BiConsumer<T,Object>> handlers;

	public Prototype() {
		this.handlers = new HashMap<>();
	}

	public void put( Constant key, BiConsumer<T,Object> value ) {
		if (key == null || value == null) {
            throw new IllegalArgumentException("Key and handler cannot be null.");
        }
		this.handlers.put(key, value);
	}

	public BiConsumer<T,Object> get( Constant key ) {
		return this.handlers.get(key);
	}

}
