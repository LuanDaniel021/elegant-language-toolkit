
package f0xms.elt.swing.core;

import java.util.HashMap;
import java.util.Map;

import f0xms.elt.core.Constants;

public abstract class Fluent<T> implements f0xms.elt.core.Fluent<T> {

	private final Map<Constants, Object> values;

	private final Prototype<?> prototype;

	public Fluent(Prototype<?> prototype, Constants... values) {
		this.values = new HashMap<>();
		this.prototype = prototype;
		for (Constants con : values) {
			this.values.put(con, null);
		}
	}

	@Override
	public Map<Constants, Object> getValues() {
		return values;
	}

	@Override
	public Prototype<?> getPrototype() {
		return prototype;
	}

}
