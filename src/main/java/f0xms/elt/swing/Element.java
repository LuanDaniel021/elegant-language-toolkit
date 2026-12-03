
package f0xms.elt.swing;

import java.util.function.BiConsumer;

import static f0xms.elt.swing.Constant.*;

public final class Element
{
	
	public static final Constant
		ID = ELEMENT_ID;

	private final Target target;
	
	private final Prototype<?> prototype;

	public Element(Prototype<?> prototype) {
		this.target = new Target();
		this.prototype = prototype;
	}

	public void set(Constant key, Object value) {

		@SuppressWarnings("unchecked")
		BiConsumer<Object, Object> handler = (BiConsumer<Object, Object>) prototype.get(key); 

		if ( handler != null ) {
			
			handler.accept(target.getRoot(), value);

		}

	}

	public Prototype<?> getPrototype() {
		return prototype;
	}

	public Target getTarget() {
		return target;
	}

}
