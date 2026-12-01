package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

final class Engine {
	
	private static final Map<Prototype<?>, Supplier<JComponent>> map = new HashMap<Prototype<?>, Supplier<JComponent>>();

	static {
		map.put(Factory.PANEL,  JPanel::new);
		map.put(Factory.LABEL,  JLabel::new);
		map.put(Factory.BUTTON, JButton::new);
	}

	@SuppressWarnings("unchecked")
	static <T> T make(Element element) {

		Target target = element.getTarget();

		Prototype<?> prototype = element.getPrototype();

		if ( prototype.equals( Factory.FRAME ) ) {

			JFrame frame = new JFrame();

			target.set( frame );
			
			return (T) frame;
		}
		
		Supplier<JComponent> supplier = map.get(prototype);

		if ( supplier == null ) {
			
			throw new Error("Component unsuported");
			
		}

		JComponent component = supplier.get();

		target.set(component);

		return (T) component;
	}

}

