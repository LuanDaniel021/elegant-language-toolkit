
package f0xms.elt.swing;

import static f0xms.elt.swing.core.constants.Element.ELEMENT_NAME;

import java.util.function.Consumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Element {

	public static final Constants NAME = ELEMENT_NAME;

	private final Prototype<?> prototype;

	protected Element(Prototype<?> prototype, Consumer<Element> setup) {
		this.prototype = prototype;
		if (setup != null) {
			setup.accept(this);
		}
	}

	public void set(Constants key, Object value) {
		prototype.accept(key, value);
	}

	Prototype<?> getPrototype() {
		return prototype;
	}

	public Object getRoot() {
		return prototype.getRoot();
	}

}
