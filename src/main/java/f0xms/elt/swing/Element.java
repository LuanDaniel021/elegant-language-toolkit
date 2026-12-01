package f0xms.elt.swing;

import java.util.function.BiConsumer;

public final class Element
{
	private final Target target;
	
	private final Prototype<?> prototype;
	
	public Element(Target target, Prototype<?> prototype) {
		this.target = target;
		this.prototype = prototype;
	}

	public void set(Object key, Object value) {

		@SuppressWarnings("unchecked")
		BiConsumer<Object, Object> handler = (BiConsumer<Object, Object>) prototype.get(key); 

		if ( handler != null ) {
			
			Object root = target.getRoot();

			handler.accept(root, value);
			
		}

	}

	public Prototype<?> getPrototype() {
		return prototype;
	}

	public Target getTarget() {
		return target;
	}

}
