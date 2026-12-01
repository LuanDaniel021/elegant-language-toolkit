package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JComponent;

abstract class Prototype<T> implements f0xms.elt.core.Prototype
{
	private final Map<Object, BiConsumer<T,Object>> handlers = new HashMap<>();

	public boolean isAccept( Object key ) {
		return handlers.containsKey(key);
	}
	public Map<Object, BiConsumer<T, Object>> getHandlers() {
		return handlers;
	}

	public void handler(JComponent component, Element element) {
		@SuppressWarnings("unchecked") T t = (T) component;
		element.forEach(
			(key, value) -> {
				BiConsumer<T, Object> h = getHandlers().get(key);
				if (h != null) {
					
					h.accept(t, value);
					
				}
			}
		);
	}
}
