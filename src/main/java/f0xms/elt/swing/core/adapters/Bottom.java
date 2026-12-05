
package f0xms.elt.swing.core.adapters;

import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER;

import java.awt.BorderLayout;
import java.util.function.Consumer;

import javax.swing.JComponent;

import f0xms.elt.swing.Element;

public class Bottom extends Element implements f0xms.elt.core.Adapter {

	public Bottom(Consumer<Element> setups, Element element) {
		super(element,
			root -> {

				((JComponent) root.getRoot()).putClientProperty(LAYOUT_BORDER, BorderLayout.SOUTH);

			}, setups
		);
	}

}
