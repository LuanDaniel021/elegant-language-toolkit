
package f0xms.elt.swing.core;

import f0xms.elt.core.Constants;
import f0xms.elt.core.Element;

public class Fluent {

	protected final Element element;

	public Fluent(Element element) {
		this.element = element;
	}

	@SuppressWarnings("unchecked")
	public <T> T handler(Constants key, Object value) {
		if (element != null) {
			element.set(key, value);
		}
		return (T) this;
	}

}
