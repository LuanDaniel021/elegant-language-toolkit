
package f0xms.elt.swing.core.adapters;

import java.util.function.Consumer;

import javax.swing.JProgressBar;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class ProgressBar extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JProgressBar> PROTOTYPE = new Prototype<JProgressBar>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Content.MINIMUM, ProgressBar::setMinimum);
		PROTOTYPE.put(Content.MAXIMUM, ProgressBar::setMaximum);
		PROTOTYPE.put(Content.VALUE, ProgressBar::setValue);
	}

	public ProgressBar(int minimum, int maximum, int value, Consumer<Element> setup) {
		super(PROTOTYPE,
			root -> {
				root.set(Content.MINIMUM, minimum);
				root.set(Content.MAXIMUM, maximum);
				root.set(Content.VALUE, value);
			}, setup
		);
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
