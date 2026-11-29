package f0xms.elt.core;

public interface Element {

	public void put(Object key, Object value);

	public void set(Object key, Object value);

	public Object get(Object key);

	@SuppressWarnings("unchecked")
	public default <T> T _get(Object key) {
		return (T) get( key );
	}

	public Prototype getPrototype();

}
