
package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JRadioButton;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.Content;
import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Prototype;

public final class RadioButton extends Prototype<JRadioButton> {

	public static final Map<Constants, BiConsumer<JRadioButton, Object>> HANDLERS = new HashMap<>();

	static {
		Component.setup(new Prototype<JRadioButton>(null, HANDLERS));
		HANDLERS.put(Content.TEXT, RadioButton::setText);
		HANDLERS.put(Content.SELECTED, RadioButton::setSelected);
	}

	public RadioButton(String value, Consumer<Element> setup) {
		super( new JRadioButton(value), HANDLERS);
		
	}

	private static void setText(JRadioButton jComponent, Object value) {
		jComponent.setText(value == null ? "" : (String) value);
	}

	private static void setSelected(JRadioButton jComponent, Object value) {
		jComponent.setSelected((Boolean) value);
	}

}
