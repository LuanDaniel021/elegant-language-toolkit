
package f0xms.elt.swing.core.adapters;

import java.util.function.Consumer;

import javax.swing.JRadioButton;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class RadioButton extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JRadioButton> PROTOTYPE = new Prototype<JRadioButton>();

	static {

		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Content.TEXT, RadioButton::setText);
		PROTOTYPE.put(Content.SELECTED, RadioButton::setSelected);
	}

	public RadioButton(String value, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> root.set(Content.TEXT, value), setup
		);
	}

	private static void setText(JRadioButton jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	private static void setSelected(JRadioButton jComponent, Object value) {
		jComponent.setSelected((Boolean) value);
	}

}
