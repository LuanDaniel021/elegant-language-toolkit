
package f0xms.elt.swing;

public class Layout extends Domain {
	
	public static final Constants
		SET    = Constants.LAYOUT,
		BORDER = Constants.BORDER,
		GRID   = Constants.GRID,
		FLOW   = Constants.FLOW,
		SPACING       = Constants.SPACING,
		BORDER_TOP    = Constants.BORDER_TOP,
		BORDER_LEFT   = Constants.BORDER_LEFT,
		BORDER_CENTER = Constants.BORDER_CENTER,
		BORDER_RIGHT  = Constants.BORDER_RIGHT,
		BORDER_BOTTOM = Constants.BORDER_BOTTOM,
		GRID_COLUMNS  = Constants.GRID_COLUMNS,
		GAP           = Constants.GAP;
	
	public static final Constants[]
		KEYS = {
			SET,
			BORDER,
			GRID,
			FLOW,
			SPACING,
			BORDER_TOP,
			BORDER_LEFT,
			BORDER_CENTER,
			BORDER_RIGHT,
			BORDER_BOTTOM,
			GRID_COLUMNS,
			GAP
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
