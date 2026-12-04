
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JCheckBox;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Content;

final class CheckBox extends Element implements f0xms.elt.core.Adapter {

	static final Prototype<JCheckBox> PROTOTYPE = new Prototype<JCheckBox>();

	static {
		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Content.TEXT, CheckBox::setText);

		PROTOTYPE.put(Content.SELECTED, CheckBox::setSelected);
	}

	public CheckBox(String value, Consumer<Element> setup) {
		super(
			PROTOTYPE, root -> root.set(Content.TEXT, value), setup
		);
	}

	private static void setText(JCheckBox jComponent, Object value) {
		String val = Toolset.util.asString(value);
		if (val != null) {
			jComponent.setText(val);
		}
		else {
			jComponent.setText("");
		}
	}

	private static void setSelected(JCheckBox jComponent, Object value) {
		jComponent.setSelected((Boolean) value);
	}
}
