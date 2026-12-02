
package f0xms.elt.swing;

import java.util.List;

import javax.swing.JPanel;

final class Panel {

	public static final Prototype<JPanel> PROTOTYPE = new Prototype<JPanel>();

	static {
		PROTOTYPE.put(Content.CHILDREN, Panel::addChildren);
	}

	@SuppressWarnings("unchecked")
	public static void addChildren( JPanel jpanel, Object value ) {
		Toolset.jPanelAddAll( jpanel, (List<Element>) value );
	}

}
