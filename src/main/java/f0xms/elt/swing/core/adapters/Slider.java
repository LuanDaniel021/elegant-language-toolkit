
package f0xms.elt.swing.core.adapters;

import java.util.function.Consumer;

import javax.swing.JSlider;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class Slider extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JSlider> PROTOTYPE = new Prototype<JSlider>();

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
		jComponent.setMinimum((Integer) value);
	}

	private static void setMaximum(JSlider jComponent, Object value) {
		jComponent.setMaximum((Integer) value);
	}

	private static void setValue(JSlider jComponent, Object value) {
		jComponent.setValue((Integer) value);
	}

}
