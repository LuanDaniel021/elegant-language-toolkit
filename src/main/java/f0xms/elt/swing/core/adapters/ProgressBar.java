
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.constants.Content.CONTENT_MAXIMUM;
import static f0xms.elt.swing.core.constants.Content.CONTENT_MINIMUM;
import static f0xms.elt.swing.core.constants.Content.CONTENT_VALUE;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JProgressBar;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class ProgressBar extends Prototype<JProgressBar> {

	public static final Map<Constants, BiConsumer<JProgressBar, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JProgressBar>(null, HANDLERS));

		HANDLERS.put(CONTENT_MINIMUM, ProgressBar::setMinimum);
		HANDLERS.put(CONTENT_MAXIMUM, ProgressBar::setMaximum);
		HANDLERS.put(CONTENT_VALUE, ProgressBar::setValue);
	}

	public ProgressBar(int minimum, int maximum, int value) {
		super(new JProgressBar(minimum, maximum), HANDLERS);
		accept(CONTENT_VALUE, value);
	}

	private static void setMinimum(JProgressBar jComponent, Object value) {
		jComponent.setMinimum(value == null ? 0 : (Integer) value);
	}

	private static void setMaximum(JProgressBar jComponent, Object value) {
		jComponent.setMaximum(value == null ? 100 : (Integer) value);
	}

	private static void setValue(JProgressBar jComponent, Object value) {
		jComponent.setValue(value == null ? jComponent.getMinimum() : (Integer) value);
	}

}
