
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.ELEMENT;
import static f0xms.elt.swing.core.Constants.ELEMENT_CLASS;
import static f0xms.elt.swing.core.Constants.ELEMENT_ID;
import static f0xms.elt.swing.core.Constants.ELEMENT_NAME;
import static f0xms.elt.swing.core.Constants.ELEMENT_TYPE;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.Toolset;

public class Element implements f0xms.elt.core.Element, f0xms.elt.core.Target {

	public static final Constants SET = ELEMENT,
		ID = ELEMENT_ID,
		TYPE = ELEMENT_TYPE,
		NAME = ELEMENT_NAME,
		CLASS = ELEMENT_CLASS;

	private final Prototype<?> prototype;

	private final Object root;

	@SafeVarargs
	public Element(Prototype<?> prototype, Consumer<Element>... setups) {

		//		if (prototype == null) {
		//			throw new IllegalArgumentException("Prototype cannot be null.");
		//		}

		Supplier<?> supplier = Toolset.getSwingComponent(prototype);

		if (supplier == null) {
			throw new IllegalArgumentException(
				"No Swing renderer registered for prototype."
			);
		}

		this.prototype = prototype;

		this.root = supplier.get();

		for (Consumer<Element> setup : setups) {
			if (setup != null) {
				setup.accept(this);
			}
		}

	}

	@SafeVarargs
	public Element(Element element, Consumer<Element>... setups) {

		this.prototype = element.prototype;

		this.root = element.root;

		for (Consumer<Element> setup : setups) {
			if (setup != null) {
				setup.accept(this);
			}
		}

	}

	@Override
	@SuppressWarnings("unchecked")
	public void set(Constants key, Object value) {

		BiConsumer<Object, Object> handler = (BiConsumer<Object, Object>) prototype.get(key);

		if (handler != null) {
			handler.accept(getRoot(), value);
		}

	}

	@Override
	public Object getRoot() {
		return root;
	}

}
