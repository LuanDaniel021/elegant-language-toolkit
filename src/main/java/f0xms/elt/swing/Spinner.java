
package f0xms.elt.swing;

import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;

public final class Spinner extends Element implements f0xms.elt.core.Adapter {

	static final Prototype<JSpinner> PROTOTYPE = new Prototype<JSpinner>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Content.VALUE, Spinner::setValue);
	}

	public Spinner() {
		super(PROTOTYPE);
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
