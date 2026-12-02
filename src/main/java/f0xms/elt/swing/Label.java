package f0xms.elt.swing;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

final class Label {

	public static final Prototype<JLabel> PROTOTYPE = new Prototype<JLabel>();

	static {
		PROTOTYPE.put(Content.TEXT,     Label::setText);
		PROTOTYPE.put(Content.SRC,      Label::setIcon);
		PROTOTYPE.put(Style.FONT_NAME,  Label::setFontName);
		PROTOTYPE.put(Style.FONT_SIZE,  Label::setFontSize);
		PROTOTYPE.put(Style.FONT_STYLE, Label::setFontStyle);
		PROTOTYPE.put(Style.FONT_COLOR, Label::setFontColor);
	}

	public static void setText(JLabel jlabel, Object value) {
		Toolset.jLabelSetText( jlabel, (String) value );
	}
	
	public static void setIcon(JLabel jlabel, Object value) {
		if ( value instanceof ImageIcon ) {
			Toolset.jLabelSetIcon( jlabel, (ImageIcon) value );
		}

		else if ( value instanceof String ) {
			Toolset.jLabelSetIcon( jlabel, (String) value );
		}

		else {
			throw new IllegalArgumentException(
				"JLabel icon must be an ImageIcon, a String path, or null."
			);
        }
	}
	
	public static void setFontName(JLabel jlabel, Object value) {
		Toolset.jComponentSetFontName(jlabel, (String) value);
    }

    public static void setFontSize(JLabel jlabel, Object value) {
    	Toolset.jComponentSetFontSize( jlabel, (String) value );
    }
    
	public static void setFontColor(JLabel jlabel, Object value) {
		Toolset.jComponentSetFontColor(jlabel, (String) value );
    }

    public static void setFontStyle(JLabel jlabel, Object value) {
    	Toolset.jComponentSetFontStyle(jlabel, (String) value);
    }


}
