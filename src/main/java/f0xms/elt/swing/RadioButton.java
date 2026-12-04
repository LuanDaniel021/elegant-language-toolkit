
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JRadioButton;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;

final class RadioButton extends Element implements f0xms.elt.core.Adapter {

	static final Prototype<JRadioButton> PROTOTYPE = new Prototype<JRadioButton>();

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
		String val = Toolset.util.asString(value);

		if (val == null) {
			jComponent.setText("");
		}
		else {
			jComponent.setText(val);
		}
	}

	private static void setSelected(JRadioButton jComponent, Object value) {
		jComponent.setSelected((Boolean) value);
	}

}
