
package f0xms.elt.core;

public abstract class Domain {

	private final Element element;

	public Domain(Element element) {
		this.element = element;
	}

	@SuppressWarnings("unchecked")
	protected <T> T handler(String p, String v) {
		element.set(p, v);
		return (T) this;
	}
	
}
