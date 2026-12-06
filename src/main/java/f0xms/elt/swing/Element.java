
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.ELEMENT;
import static f0xms.elt.swing.core.Constants.ELEMENT_CLASS;
import static f0xms.elt.swing.core.Constants.ELEMENT_ID;
import static f0xms.elt.swing.core.Constants.ELEMENT_NAME;
import static f0xms.elt.swing.core.Constants.ELEMENT_TYPE;

import java.util.function.Consumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Element {

	public static final Constants SET = ELEMENT,
		ID = ELEMENT_ID,
		TYPE = ELEMENT_TYPE,
		NAME = ELEMENT_NAME,
		CLASS = ELEMENT_CLASS;

	private final Prototype<?> prototype;

	@SafeVarargs
	protected Element(Prototype<?> prototype, Consumer<Element>... setups) {

		this.prototype = prototype;

		for (Consumer<Element> setup : setups) {
			if (setup != null) {
				setup.accept(this);
			}
		}

	}
	
	protected Element(Prototype<?> prototype) {
		this( prototype, r -> {} );
	}

	@SafeVarargs
	public Element(Element element, Consumer<Element>... setups) {
		this( element.prototype, setups );
	}

	
	public void set( Constants key, Object value ) {
		prototype.set(key, value);
	}
	
	Prototype<?> getPrototype() {
		return prototype;
	}
	
	public Object getRoot() {
		return prototype.getRoot();
	}

}
