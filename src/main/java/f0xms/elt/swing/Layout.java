
package f0xms.elt.swing;

import f0xms.elt.core.Domain;
import f0xms.elt.core.Element;

public class Layout extends Domain {

	public static final String
		SPACING       = "spacing",
		BORDER_TOP    = "border-top",
		BORDER_LEFT   = "border-left",
		BORDER_CENTER = "border-center",
		BORDER_RIGHT  = "border-right",
		BORDER_BOTTOM = "border-bottom",
		GRID_COLUMNS  = "grid-columns",
		GAP           = "gap";
	
	public static final String[]
		KEYS = {
			SPACING,
			BORDER_TOP,
			BORDER_LEFT,
			BORDER_CENTER,
			BORDER_RIGHT,
			BORDER_BOTTOM,
			GRID_COLUMNS,
			GAP,
		};

	private Layout(Element element) {
		super(element);
	}

	public static Layout to(Element element) {
		return new Layout(element);
	}

	public Layout spacing(int value) {
		return handler(SPACING, Integer.toString(value));
	}

	public Layout border_top(int value) {
		return handler(BORDER_TOP, Integer.toString(value));
	}

	public Layout border_left(int value) {
		return handler(BORDER_LEFT, Integer.toString(value));
	}

	public Layout border_center(int value) {
		return handler(BORDER_CENTER, Integer.toString(value));
	}

	public Layout border_right(int value) {
		return handler(BORDER_RIGHT, Integer.toString(value));
	}

	public Layout border_bottom(int value) {
		return handler(BORDER_BOTTOM, Integer.toString(value));
	}

	public Layout grid_columns(int value) {
		return handler(GRID_COLUMNS, Integer.toString(value));
	}

	public Layout gap(int value) {
		return handler(GAP, Integer.toString(value));
	}

}
