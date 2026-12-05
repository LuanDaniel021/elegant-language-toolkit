
package f0xms.elt.swing.core.adapters;

import java.awt.LayoutManager;
import java.util.function.Consumer;

import javax.swing.JComponent;
import javax.swing.JPanel;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.Layout;
import f0xms.elt.swing.core.Prototype;

public final class Panel extends Element implements f0xms.elt.core.Adapter {

	public static final Prototype<JPanel> PROTOTYPE = new Prototype<JPanel>();

	static {
		Component.setup(PROTOTYPE);

		PROTOTYPE.put(Layout.MANAGER, Component::jComponentSetLayout);

	}

	public Panel(LayoutManager layout, Consumer<Element> setup, Element... elements) {
		super(PROTOTYPE,
			root -> {

				JPanel jPanel = (JPanel) root.getRoot();

				root.set(Layout.MANAGER, layout);

				for (Element child : elements) {

					if (child == null) {
						throw new IllegalArgumentException("Child elements cannot be null.");
					}

					jPanel.add((JComponent) child.getRoot());
				}

			},
			setup
		);
	}

}
