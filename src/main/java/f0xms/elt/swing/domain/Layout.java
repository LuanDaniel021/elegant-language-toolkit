
package f0xms.elt.swing.domain;

import f0xms.elt.swing.Element;
import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Domain;

import static f0xms.elt.swing.core.Constants.*;

public class Layout extends Domain {

	public static final Constants SET = LAYOUT,
		BORDER = LAYOUT_BORDER,
		GRID = LAYOUT_GRID,
		FLOW = LAYOUT_FLOW,
		SPACING = LAYOUT_SPACING,
		BORDER_TOP = LAYOUT_BORDER_TOP,
		BORDER_LEFT = LAYOUT_BORDER_LEFT,
		BORDER_CENTER = LAYOUT_BORDER_CENTER,
		BORDER_RIGHT = LAYOUT_BORDER_RIGHT,
		BORDER_BOTTOM = LAYOUT_BORDER_BOTTOM,
		GRID_COLUMNS = LAYOUT_GRID_COLUMNS,
		GAP = LAYOUT_GAP;
	
	public static final Constants[] KEYS = {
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

	private String type = "default",
		border,
		grid,
		flow,
		spacing,
		borderTop,
		borderLeft,
		borderCenter,
		borderRight,
		borderBottom,
		gridColumns,
		gap;

	Layout(Element element) {
		super(element);
	}
	public Layout() {
		this(null);
	}
	public static Layout to(Element element) {
		return new Layout(element);
	}
	
	public static Object[] valuesOf(Layout layout) {
		return new Object[] {
			layout.getBorder(),
			layout.getGrid(),
			layout.getFlow(),
			layout.getSpacing(),
			layout.getBorderTop(),
			layout.getBorderLeft(),
			layout.getBorderCenter(),
			layout.getBorderRight(),
			layout.getBorderBottom(),
			layout.getGridColumns(),
			layout.getGap(),
		};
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
	
	// TODO get/set
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getBorder() {
		return border;
	}
	public void setBorder(String border) {
		this.border = border;
	}
	public String getGrid() {
		return grid;
	}
	public void setGrid(String grid) {
		this.grid = grid;
	}
	public String getFlow() {
		return flow;
	}
	public void setFlow(String flow) {
		this.flow = flow;
	}
	public String getSpacing() {
		return spacing;
	}
	public void setSpacing(String spacing) {
		this.spacing = spacing;
	}
	public String getBorderTop() {
		return borderTop;
	}
	public void setBorderTop(String borderTop) {
		this.borderTop = borderTop;
	}
	public String getBorderLeft() {
		return borderLeft;
	}
	public void setBorderLeft(String borderLeft) {
		this.borderLeft = borderLeft;
	}
	public String getBorderCenter() {
		return borderCenter;
	}
	public void setBorderCenter(String borderCenter) {
		this.borderCenter = borderCenter;
	}
	public String getBorderRight() {
		return borderRight;
	}
	public void setBorderRight(String borderRight) {
		this.borderRight = borderRight;
	}
	public String getBorderBottom() {
		return borderBottom;
	}
	public void setBorderBottom(String borderBottom) {
		this.borderBottom = borderBottom;
	}
	public String getGridColumns() {
		return gridColumns;
	}
	public void setGridColumns(String gridColumns) {
		this.gridColumns = gridColumns;
	}
	public String getGap() {
		return gap;
	}
	public void setGap(String gap) {
		this.gap = gap;
	}

}
