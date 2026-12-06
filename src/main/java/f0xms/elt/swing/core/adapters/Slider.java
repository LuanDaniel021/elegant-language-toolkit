
package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JSlider;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class Slider extends Prototype<JSlider> {

	public static final Map<Constants, BiConsumer<JSlider, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JSlider>(null, HANDLERS));

		HANDLERS.put(Content.MINIMUM, Slider::setMinimum);
		HANDLERS.put(Content.MAXIMUM, Slider::setMaximum);
		HANDLERS.put(Content.VALUE, Slider::setValue);

	}

	public Slider(int minimum, int maximum, int value, Consumer<Element> setup) {
		super(new JSlider(minimum, maximum, value), HANDLERS);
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
