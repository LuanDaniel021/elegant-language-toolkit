
package f0xms.elt.swing.core.adapters;

import java.awt.BorderLayout;
import java.util.function.Consumer;

import javax.swing.JComponent;

import f0xms.elt.swing.Element;

import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER;

public class Top extends Element implements f0xms.elt.core.Adapter {

	public Top(Consumer<Element> setups, Element element) {
		super(element,
			root -> {

				((JComponent) root.getRoot()).putClientProperty(LAYOUT_BORDER, BorderLayout.NORTH);

			}, setups
		);
	}

}
