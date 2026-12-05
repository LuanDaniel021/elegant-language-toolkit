
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.ELEMENT;
import static f0xms.elt.swing.core.Constants.ELEMENT_CLASS;
import static f0xms.elt.swing.core.Constants.ELEMENT_ID;
import static f0xms.elt.swing.core.Constants.ELEMENT_NAME;
import static f0xms.elt.swing.core.Constants.ELEMENT_TYPE;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Toolset;

public class Element implements f0xms.elt.core.Element, f0xms.elt.core.Target {

	public static final Constants SET = ELEMENT,
		ID = ELEMENT_ID,
		TYPE = ELEMENT_TYPE,
		NAME = ELEMENT_NAME,
		CLASS = ELEMENT_CLASS;

	private final Object root;

	private final Prototype<?> prototype;

	@SafeVarargs
	public Element(Prototype<?> prototype, Consumer<Element>... setups) {

		if (prototype == null) {
			throw new IllegalArgumentException("Prototype cannot be null.");
		}

		this.prototype = prototype;

		this.root = Toolset.make(this);

		for (Consumer<Element> setup : setups) {
			if (setup != null) {
				setup.accept(this);
			}
		}

	}

	@Override
	public void set(Constants key, Object value) {

		@SuppressWarnings("unchecked")
		BiConsumer<Object, Object> handler = (BiConsumer<Object, Object>) prototype.get(key);

		if (handler != null) {
			handler.accept(getRoot(), value);
		}

	}

	public Prototype<?> getPrototype() {
		return prototype;
	}

	@Override
	public Object getRoot() {
		return root;
	}

}
