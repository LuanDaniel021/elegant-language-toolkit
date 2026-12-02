
package f0xms.elt.swing;

public class Domain {

	private final Element element;

	public Domain(Element element) {
		this.element = element;
	}
	
	@SuppressWarnings("unchecked")
	protected <T> T handler(Constants key, Object value) {
		
		element.set(key, value);
		
		return (T) this;
	}
	
}
