package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public final class Element implements f0xms.elt.core.Element
{
	private final Map<Object, Object> attributes = new HashMap<>();
	
	private final Prototype<?> prototype;
	
	public Element(Prototype<?> prototype) {
		this.prototype = prototype;
	}

	@Override
	public void put(Object key, Object value) {
		attributes.put(key, value);
	}

	@Override
	public void set(Object key, Object value) {
		if ( attributes.containsKey(key) ) {
			attributes.put(key, value);
		}
	}

	@Override
	public Object get(Object key) {
		return attributes.get( key );
	}

	public Prototype<?> getPrototype() {
		return prototype;
	}

	public void forEach( BiConsumer<Object, Object> com ) {
		attributes.forEach(com);
	}
	
}
