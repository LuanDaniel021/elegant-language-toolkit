
package f0xms.elt.swing.core.adapters;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.Factory;

public class Column extends Element {
	
	public Element[] elements;
	
	public Column( Element...elements ) {
		
		super( new Element( Factory.EMPTY ), root -> {} );
		
		this.elements = elements;
		
	}

	@Override
	public Object getRoot() {
		return elements;
	}

	
}
