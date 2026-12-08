
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_MAXIMUM;
import static f0xms.elt.swing.core.constants.Content.CONTENT_MINIMUM;
import static f0xms.elt.swing.core.constants.Content.CONTENT_VALUE;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JSlider;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class Slider extends Prototype<JSlider> {

	public static final Map<Constants, BiConsumer<JSlider, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JSlider>(null, HANDLERS));

		HANDLERS.put(CONTENT_MINIMUM, Slider::setMinimum);
		HANDLERS.put(CONTENT_MAXIMUM, Slider::setMaximum);
		HANDLERS.put(CONTENT_VALUE, Slider::setValue);

	}

	public Slider(int minimum, int maximum, int value) {
		super(new JSlider(minimum, maximum, value), HANDLERS);
	}

	private static void setMinimum(JSlider jComponent, Object value) {
		jComponent.setMinimum(value == null ? 0 : (Integer) value);
	}

	private static void setMaximum(JSlider jComponent, Object value) {
		jComponent.setMaximum(value == null ? 100 : (Integer) value);
	}

	private static void setValue(JSlider jComponent, Object value) {
		jComponent.setValue(value == null ? 50 : (Integer) value);
	}

}
