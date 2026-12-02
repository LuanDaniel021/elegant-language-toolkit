package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

final class Toolset {
    
	private static final Map<Prototype<?>, Supplier<JComponent>> COMPONENTS = new HashMap<Prototype<?>, Supplier<JComponent>>();

	static {
		COMPONENTS.put(Factory.PANEL,  JPanel::new);
		COMPONENTS.put(Factory.LABEL,  JLabel::new);
		COMPONENTS.put(Factory.BUTTON, JButton::new);
		COMPONENTS.put(Factory.INPUT,  Input.PlaceholderField::new);
	}

	@SuppressWarnings("unchecked")
	public static <T> T make(Element element)
	{
		if (element == null) {
			throw new IllegalArgumentException("Cannot render a null element.");
		}

		Target target = element.getTarget();

		Prototype<?> prototype = element.getPrototype();

		if ( prototype.equals( Factory.FRAME ) ) {

			JFrame frame = new JFrame();

			target.set( frame );

			return (T) frame;
		}
		
		Supplier<JComponent> supplier = COMPONENTS.get(prototype);

		if (supplier == null) {
            throw new IllegalArgumentException(
            	"No Swing renderer registered for prototype: " + prototype.getClass().getSimpleName()
            );
        }

		JComponent component = supplier.get();

		target.set(component);

		return (T) component;
	}
	
	public static void jButtonSetText( JButton jbutton, String text ) {
		if ( text != null ) {
			jbutton.setText(text);
		}
	}

	public static void jLabelSetText(JLabel jlabel, String text) {
		if ( text != null ) {
			jlabel.setText(text);
		}
	}
	
	public static void jTextFieldSetText(JTextField jtextfield, String text) {
		if ( text != null ) {
			jtextfield.setText(text);
		}
	}

	public static void jPasswordFieldSetText(JPasswordField passwordfield, String text) {
		if ( text != null ) {
			passwordfield.setText(text);
		}
	}

	public static void jLabelSetIcon(JLabel jlabel, ImageIcon value) {
		if ( value != null ) {
			jlabel.setIcon( value );
		}
	}

	public static void jLabelSetIcon(JLabel jlabel, String value) {
		if ( value != null ) {
			jlabel.setIcon(
				new ImageIcon( value )
			);
		}
	}

	public static void jFextFieldSetText(JTextField jtextfield, String text) {
		jtextfield.setText(text);
	}

	public static void jFrameSetRoot(JFrame jframe, Container comp) {
		if ( comp != null ) {
			jframe.setContentPane(comp);
		}
	}
	
	public static void jPanelAddAll(JPanel jpanel, List<Element> list) {
		if ( list != null )
		{
			list.forEach(
				child -> {
					Target target = child.getTarget();
					Object comp = target.getRoot();
					jPanelAdd(jpanel, (Component) comp);
				}
			);
		}
	}
	
	public static void jPanelAdd(JPanel jpanel, Component comp) {
		if ( comp != null ) {
			jpanel.add( comp );
		}
	}

    public static void backgroundColor(Object component, Object value) {
        if (value == null) return;
        JComponent c = (JComponent) component;
        c.setBackground(parseColor( (String) value));
        c.setOpaque(true);
    }

    public static void padding(JComponent jComponent, Object value) {
        if (value == null) {
        	return;
        }
        jComponentSetBorder( jComponent, value.toString() );
    }

    public static void jComponentSetBorder(JComponent jComponent,  String value) {
    	jComponentSetBorder( jComponent,  Integer.parseInt( value ) );
	}
    
    public static void jComponentSetBorder(JComponent jComponent,  int value) {
    	if (value < 0) {
        	throw new IllegalArgumentException("Padding cannot be negative.");
        }
    	jComponentSetBorder( jComponent, new EmptyBorder(value, value, value, value) );
	}
    
    public static void jComponentSetBorder(JComponent jComponent,  EmptyBorder border) {
		jComponent.setBorder(border);
	}
    
	public static void jComponentSetFont(JComponent jComponent,  Font font) {
		if (font == null) {
			return;
		}
		jComponent.setFont(font);
	}

	public static void jComponentSetFontSize(JComponent jComponent, String value) {
		if (value != null ) {
			jComponentSetFontSize(jComponent, Float.parseFloat( value ));
        }
	}
	
	public static void jComponentSetFontSize(JComponent jComponent, float size) {
		if (size <= 0) {
        	throw new IllegalArgumentException("Font size must be positive.");
        }
        jComponentSetFont(jComponent, jComponent.getFont().deriveFont(size));
	}
	
	public static void jComponentSetFontName(JComponent jComponent, String value) {
		if (value == null) {
			return;
		}
		Font font = jComponent.getFont();
		Font _font = new Font( value, font.getStyle(), font.getSize() );
        jComponentSetFont(jComponent, _font);
	}

	public static void jComponentSetFontStyle(JComponent jComponent, String value) {
		if (value == null) {
			return;
		}
        String style = value.toLowerCase();
        
        int flags = Font.PLAIN;

        if (style.contains("bold")) {
        	flags |= Font.BOLD;
        }

        if (style.contains("italic")) {
        	flags |= Font.ITALIC;
        }

        jComponentSetFont(jComponent, jComponent.getFont().deriveFont(flags));
	}
	public static void jComponentSetFontColor(JComponent jComponent, String value) {
		if ( value != null ) {
			jComponentSetForeground( jComponent, parseColor( value ) );
		}
	}
	public static void jComponentSetForeground(JComponent jComponent, Color color) {
		if (color != null) {
			jComponent.setForeground(color);
		}
	}

	public static Color parseColor(String value)
	{
        String color = value.trim();

        if (color.matches("#[0-9a-fA-F]{3}")) {
            String r = color.substring(1, 2);
            String g = color.substring(2, 3);
            String b = color.substring(3, 4);
            color = "#" + r + r + g + g + b + b;
        }

        if (color.matches("#[0-9a-fA-F]{6}")) {
        	return Color.decode(color);
        }
        
        switch (color.toLowerCase()) {
            case "black": return Color.BLACK;
            case "white": return Color.WHITE;
            case "red": return Color.RED;
            case "green": return Color.GREEN;
            case "blue": return Color.BLUE;
            case "gray":
            case "grey": return Color.GRAY;
            case "yellow": return Color.YELLOW;
            case "orange": return Color.ORANGE;
            case "cyan": return Color.CYAN;
            case "magenta": return Color.MAGENTA;
            default: throw new IllegalArgumentException("Unsupported color: " + color);
        }
    }

}
