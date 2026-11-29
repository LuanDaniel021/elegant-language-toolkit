package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

abstract class Prototype implements f0xms.elt.core.Prototype
{
	private final Map<Object, BiConsumer<Object,Object>> handlers = new HashMap<>();

	public boolean accept( Object key ) {
		return handlers.containsKey(key);
	}

	public Map<Object, BiConsumer<Object,Object>> getHandlers() {
		return handlers;
	}
}
