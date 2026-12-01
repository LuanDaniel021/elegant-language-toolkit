
package f0xms.elt.core;

public abstract class Domain {

	private final Element element;

	public Domain(Element element) {
		this.element = element;
	}
	
	@SuppressWarnings("unchecked")
	protected <T> T handler(Object key, Object value) {
		
		element.put(key, value);
		
		return (T) this;
	}
	
}
