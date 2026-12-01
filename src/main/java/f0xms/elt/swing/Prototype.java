package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

abstract class Prototype<T>
{
	protected final Map<Object, BiConsumer<T,Object>> handlers = new HashMap<>();

	public void put( Object key, BiConsumer<T,Object> value ) {
		handlers.put(key, value);
	}
	
	public BiConsumer<T,Object> get( Object key ) {
		return handlers.get(key);
	}
	
}
