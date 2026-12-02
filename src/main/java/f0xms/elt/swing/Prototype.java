package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

class Prototype<T> {

	private final Map<Object, BiConsumer<T,Object>> handlers;

	public Prototype() {
		this.handlers = new HashMap<>();
	}

	public void put( Object key, BiConsumer<T,Object> value ) {
		this.handlers.put(key, value);
	}

	public BiConsumer<T,Object> get( Object key ) {
		return this.handlers.get(key);
	}

}
