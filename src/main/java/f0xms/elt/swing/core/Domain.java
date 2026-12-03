
package f0xms.elt.swing.core;

import f0xms.elt.swing.Element;

public class Domain {

	private final Element element;

	public Domain(Element element) {
		this.element = element;
	}
	
	@SuppressWarnings("unchecked")
	protected <T> T handler(Constant key, Object value) {
		
		element.set(key, value);
		
		return (T) this;
	}
	
}
