package f0xms.elt.swing;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

final class Engine {
	
	private static final Map<Prototype, Supplier<JComponent>> map = new HashMap<Prototype, Supplier<JComponent>>();

	static {
		map.put(Factory.PANEL,  JPanel::new);
		map.put(Factory.LABEL,  JLabel::new);
		map.put(Factory.BUTTON, JButton::new);
	}

	public static JComponent make(Element element) {
		
		Prototype prototype = element.getPrototype();
		
		Supplier<JComponent> supplier = map.get( prototype );

		JComponent component = supplier.get();

		List<Element> children = element._get("children");
		
		if ( children != null ) {
			
			int size = children.size();

			JComponent[] list = new JComponent[size];

			for (int i = 0; i < size; i++) {

				list[i] = make(children.get(i));

				component.add(list[i]);
			}

		}

		for (String key : Content.KEYS) {
			BiConsumer<Object, Object> h = prototype.getHandlers().get(key);
			if (h != null) {
				h.accept( component,  element._get(key) );
			}
		}

		for (String key : Style.KEYS) {
			BiConsumer<Object, Object> h = prototype.getHandlers().get(key);
			if (h != null) {
				h.accept( component,  element._get(key) );
			}
		}

		return component;
	}

}

