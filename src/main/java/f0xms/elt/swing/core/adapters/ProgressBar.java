
package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JProgressBar;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.core.Prototype;

public final class ProgressBar extends Prototype<JProgressBar> {

	public static final Map<Constants, BiConsumer<JProgressBar, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JProgressBar>(null, HANDLERS));

		HANDLERS.put(Content.MINIMUM, ProgressBar::setMinimum);
		HANDLERS.put(Content.MAXIMUM, ProgressBar::setMaximum);
		HANDLERS.put(Content.VALUE, ProgressBar::setValue);
	}

	public ProgressBar(int minimum, int maximum, int value, Consumer<?> setup) {
		super( new JProgressBar( minimum, maximum ), HANDLERS );
		set(Content.VALUE, value);
	}

	private static void setMinimum(JProgressBar jComponent, Object value) {
		jComponent.setMinimum((Integer) value);
	}

	private static void setMaximum(JProgressBar jComponent, Object value) {
		jComponent.setMaximum((Integer) value);
	}

	private static void setValue(JProgressBar jComponent, Object value) {
		jComponent.setValue((Integer) value);
	}

}
