
package f0xms.elt.core;

public interface Fluent {

	Object[] getValues();

	Constants[] getKeys();

	Element getElement();

	default void apply(Constants key, Object value) {
		Element element = getElement();
		if (element != null) {
			element.set(key, value);
		}
	}

}
