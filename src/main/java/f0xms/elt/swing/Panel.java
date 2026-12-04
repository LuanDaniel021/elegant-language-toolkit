
package f0xms.elt.swing;

import java.util.function.Consumer;

import javax.swing.JComponent;
import javax.swing.JPanel;

import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.domain.Layout;

final class Panel extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JPanel> PROTOTYPE = new Prototype<JPanel>();

	static {
		Component.setup(PROTOTYPE);
		
		PROTOTYPE.put(Layout.SET, (jp, vl)->{});
	}

	public Panel(Consumer<Element> setup, Element... elements) {
		super(PROTOTYPE,
			root -> {
				
				JPanel jPanel = (JPanel) root.getRoot();

				for (Element child : elements) {
					
					if (child == null) {
						throw new IllegalArgumentException("Child elements cannot be null.");
					}
					
					jPanel.add( (JComponent) child.getRoot());
				}

			},
			setup
		);
	}

}
