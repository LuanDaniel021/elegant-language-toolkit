
package f0xms.elt.swing;

import javax.swing.JButton;

final class Button extends Prototype<JButton> {

	public static final Prototype<JButton> PROTOTYPE = new Prototype<JButton>();

	static {
		PROTOTYPE.put(Content.TEXT,     Button::setText);
		PROTOTYPE.put(Style.FONT_NAME,  Button::setFontName);
		PROTOTYPE.put(Style.FONT_SIZE,  Button::setFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Button::setFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Button::setFontColor);
	}

	private static void setText( JButton jButton, Object value ) {
		if ( value != null ) {
			Toolset.jButtonSetText( jButton, (String) value );
		}
	}

	public static void setFontName(JButton jButton, Object value) {
		Toolset.jComponentSetFontName(jButton, (String) value);
    }

    public static void setFontSize(JButton jButton, Object value) {
    	Toolset.jComponentSetFontSize( jButton, (String) value );
    }

	public static void setFontColor(JButton jButton, Object value) {
		Toolset.jComponentSetFontColor(jButton, (String) value );
    }

    public static void setFontStyle(JButton jButton, Object value) {
    	Toolset.jComponentSetFontStyle(jButton, (String) value);
    }

}
