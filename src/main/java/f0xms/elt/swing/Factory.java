
package f0xms.elt.swing;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class Factory {\n\tprivate static final Prototype<javax.swing.JComponent> COMPONENT = new Prototype<javax.swing.JComponent>() {};
	
	public static final Prototype<?>
		SEPARATOR = null,
		FRAME     = new Frame(),
		PANEL     = new Panel(),
		LABEL     = new Label(),
		INPUT     = new Input(),
		BUTTON    = new Button(),
		MENU      = null,
		MENU_ITEM = null;
	
	private Factory() {
	}

	public static void handler(javax.swing.JComponent component, Object key, Object value) {
		Prototype<?> prototype;

		if (component instanceof javax.swing.text.JTextComponent) {
			prototype = INPUT;
		} else if (component instanceof javax.swing.JLabel) {
			prototype = LABEL;
		} else if (component instanceof javax.swing.AbstractButton) {
			prototype = BUTTON;
		} else if (component instanceof javax.swing.JPanel) {
			prototype = PANEL;
		} else {
			prototype = COMPONENT;
		}

		prototype.handler(component, key, value);
	}

	public static Element Element( Prototype<?> prototype, Consumer<Element> setup, Element...elements  )
	{
		if (prototype == null) {
			throw new IllegalArgumentException("Prototype cannot be null.");
		}

		Element element = new Element( prototype );

        if (setup != null) {
        	setup.accept(element);
        }

		return element;
	}

	public static Element Frame()
	{
		return Element (
			FRAME,
			root -> {
				root.put("root", null);
			}
		);
	}

	public static Element Label( String value, Consumer<Element> setup )
	{
		return Element(
			LABEL,
			root -> {
				root.put(
					"text",
					value 
				);
				if (setup != null) {
					setup.accept(root);
				}
			}
		);
	}

	public static Element Label( Consumer<Element> setup ) {
		return Label( "", setup );
	}

	public static Element Label( String value ) {
		return Label( value, root -> {} );
	}

	public static Element Label() {
		return Label("");
	}

	public static Element Input( String value, Consumer<Element> setup )
	{
		return Element(
			INPUT,
			root -> {
				root.put(
					"value",
					value
				);
				root.put(
					"placeholder",
					null
				);
				if (setup != null) {
					setup.accept(root);
				}
			}
		);
	}
	
	public static Element Input( Consumer<Element> setup ) {
		return Input( "", setup );
	}
	
	public static Element Input( String value ) {
		return Input( value, root -> { } );
	}
	public static Element Input() {
		return Input("");
	}

	public static Element Button( String value, Consumer<Element> setup )
	{
		return Element(
			BUTTON,
			root -> {
				root.put(
					"text",
					value 
				);
				if (setup != null) {
					setup.accept(root);
				}
			}
		);
	}

	public static Element Button( Consumer<Element> setup ) {
		return Button( "", setup );
	}

	public static Element Button( String value ) {
		return Button( value, root -> {} );
	}
	
	public static Element Panel( Consumer<Element> setup, Element...elements )
	{
		return Element(
			PANEL,
			root -> {
				List<Element> children = new ArrayList<Element>();

				root.put(
					"children", 
					children
				);

				if (elements.length > 0) {
		            for (Element child : elements) {
		                if (child == null) {
		                	throw new IllegalArgumentException("Child elements cannot be null.");
		                }
		                children.add(child);
		            }
		        }

				if (setup != null) {
					setup.accept(root);
				}
			},
			elements
		);
	}
	
	public static Element Panel( Consumer<Element> setup ) {
		return Panel( setup, new Element[0] );
	}
	
	public static Element Panel( Element...elements ) {
		return Panel( root -> {}, elements );
	}
	
	public static Element Menu(String string, Object... label) {
		return Element( MENU, root-> {} );
    }
    
	public static Element MenuItem(String string) {
		return Element( MENU_ITEM, root-> {} );
    }
    
	public static Element Separator() {
    	return Element( SEPARATOR, root-> {} );
    }

}
