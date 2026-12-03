
package f0xms.elt.swing;

public class Layout extends Domain {
	
	public static final Constant
		SET           = Constant.LAYOUT,
		BORDER        = Constant.LAYOUT_BORDER,
		GRID          = Constant.LAYOUT_GRID,
		FLOW          = Constant.LAYOUT_FLOW,
		SPACING       = Constant.LAYOUT_SPACING,
		BORDER_TOP    = Constant.LAYOUT_BORDER_TOP,
		BORDER_LEFT   = Constant.LAYOUT_BORDER_LEFT,
		BORDER_CENTER = Constant.LAYOUT_BORDER_CENTER,
		BORDER_RIGHT  = Constant.LAYOUT_BORDER_RIGHT,
		BORDER_BOTTOM = Constant.LAYOUT_BORDER_BOTTOM,
		GRID_COLUMNS  = Constant.LAYOUT_GRID_COLUMNS,
		GAP           = Constant.LAYOUT_GAP;
	
	public static final Constant[]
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
