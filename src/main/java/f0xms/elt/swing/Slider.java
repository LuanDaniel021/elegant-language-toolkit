
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JSlider;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;

final class Slider extends Element implements f0xms.elt.core.Adapter {

	static final Prototype<JSlider> PROTOTYPE = new Prototype<JSlider>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Content.MINIMUM, Slider::setMinimum);
		PROTOTYPE.put(Content.MAXIMUM, Slider::setMaximum);
		PROTOTYPE.put(Content.VALUE, Slider::setValue);

	}

	public Slider(int minimum, int maximum, int value, Consumer<Element> setup) {
		super(PROTOTYPE,
			root -> {
				root.set(Content.MINIMUM, minimum);
				root.set(Content.MAXIMUM, maximum);
				root.set(Content.VALUE, value);
			}, setup
		);
	}

	private static void setMinimum(JSlider jComponent, Object value) {
		Integer val = Toolset.util.asInteger(value);

		if (!(value instanceof Number)) {
			throw new IllegalArgumentException("Slider Minimum must be a number.");
		}

		jComponent.setMinimum(val);
	}

	private static void setMaximum(JSlider jComponent, Object value) {
		Integer val = Toolset.util.asInteger(value);

		if (!(value instanceof Number)) {
			throw new IllegalArgumentException("Slider Maximum must be a number.");
		}

		jComponent.setMaximum(val);
	}

	private static void setValue(JSlider jComponent, Object value) {
		Integer val = Toolset.util.asInteger(value);

		if (!(value instanceof Number)) {
			throw new IllegalArgumentException("Slider Value must be a number.");
		}

		jComponent.setValue(val);
	}

}
