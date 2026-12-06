
package f0xms.elt.core;

public interface Fluent {

	Object[] getValues();

	Constants[] getKeys();

	Prototype<?> getPrototype();

	default void apply(Constants key, Object value) {
		if ( getPrototype() != null ) {
			getPrototype().set(key, value);
		}
	}

}
