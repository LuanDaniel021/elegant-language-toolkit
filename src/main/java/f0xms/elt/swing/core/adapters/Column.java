
package f0xms.elt.swing.core.adapters;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Toolset;

public class Column extends Element {

	public Element[] elements;

	public Column(Element... elements) {

		super(new Element(Toolset.EMPTY), root -> {
		});

		this.elements = elements;

	}

	@Override
	public Object getRoot() {
		return elements;
	}

}
