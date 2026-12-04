
package f0xms.elt.swing.core;

import f0xms.elt.swing.Element;

public class Domain implements f0xms.elt.core.Domain
{

	protected final Element element;

	public Domain(Element element) {
		this.element = element;
	}

	@SuppressWarnings("unchecked")
	protected <T> T handler(Constants key, Object value) {
		if (element != null) {
			element.set(key, value);
			return (T) this;
		}
		return null;
	}

}
