
package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.core.Prototype;

public final class Spinner extends Prototype<JSpinner> {

	public static final Map<Constants, BiConsumer<JSpinner, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JSpinner>(null, HANDLERS));
		HANDLERS.put(Content.VALUE, Spinner::setValue);
	}

	public Spinner() {
		super(new JSpinner(), HANDLERS);
	}

	private static void setValue(JSpinner spinner, Object value) {
		if (!(value instanceof Number)) {
			throw new IllegalArgumentException("Spinner value must be a number.");
		}
		spinner.setValue(value);
	}

	public static JSpinner make() {
		return new JSpinner(new SpinnerNumberModel(0, null, null, 1));
	}

}
