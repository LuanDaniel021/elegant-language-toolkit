
package f0xms.elt.swing.core.adapters;

import java.util.function.Consumer;

import javax.swing.JCheckBox;

import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class CheckBox extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JCheckBox> PROTOTYPE = new Prototype<JCheckBox>();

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
		jComponent.setText(value == null ? "" : (String) value);
	}

	private static void setSelected(JCheckBox jComponent, Object value) {
		jComponent.setSelected((Boolean) value);
	}
}
