
package f0xms.elt.swing;

import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Target;

import static f0xms.elt.swing.core.Constants.*;

public final class Element implements f0xms.elt.core.Element {

	public static final Constants ID = ELEMENT_ID,
		TYPE = ELEMENT_TYPE,
		CLASS = ELEMENT_CLASS;

	private final Target target;

	private final Prototype<?> prototype;

	public Element(Prototype<?> prototype) {
		this.target = new Target();
		this.prototype = prototype;
	}

	@Override
	public void set(Constants key, Object value) {

		@SuppressWarnings("unchecked")
		BiConsumer<Object, Object> handler = (BiConsumer<Object, Object>) prototype.get(key);

		if (handler != null) {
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
