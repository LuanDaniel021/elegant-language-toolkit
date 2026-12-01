package f0xms.elt.swing;

import javax.swing.JButton;

final class Button extends Prototype<JButton> {

	public Button() {
		put(Content.TEXT, Button::setText);
	}

	private static void setText( JButton jbutton, Object val ) {
		if (val != null) {
			Toolset.jButtonSetText(jbutton, (String) val);
		}
	}

}
