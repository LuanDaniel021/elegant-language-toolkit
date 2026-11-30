package f0xms.elt.swing;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class Factory {
	
	public static final Prototype 
		FRAME  = new Frame(),
		PANEL  = new Panel(),
		LABEL  = new Label(),
		INPUT  = new Input(),
		BUTTON = new Button();
	
	private Factory() {
	}

	public static Element Element( Prototype prototype, Consumer<Element> setup, Element...elements  ) {
		Element element = new Element( prototype );

		setup.accept( element );

		List<Element> children = element._get("children");
		
		if ( children != null ) {
			for (Element e : elements) children.add( e );	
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
				setup.accept(root);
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

	public static Element Input()
	{
		return new Element( INPUT );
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
				setup.accept(root);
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
				root.put(
					"children", 
					new ArrayList<Element>()
				);
				setup.accept( root );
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

}
