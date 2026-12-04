 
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
		flow;

	private Integer spacing,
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
		return handler(SPACING, value);
	}

	public Layout border_top(int value) {
		return handler(BORDER_TOP, value);
	}

	public Layout border_left(int value) {
		return handler(BORDER_LEFT, value);
	}

	public Layout border_center(int value) {
		return handler(BORDER_CENTER, value);
	}

	public Layout border_right(int value) {
		return handler(BORDER_RIGHT, value);
	}

	public Layout border_bottom(int value) {
		return handler(BORDER_BOTTOM, value);
	}

	public Layout grid_columns(int value) {
		return handler(GRID_COLUMNS, value);
	}

	public Layout gap(int value) {
		return handler(GAP, value);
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
	public Integer getSpacing() {
		return spacing;
	}
	public void setSpacing(Integer spacing) {
		this.spacing = spacing;
	}
	public Integer getBorderTop() {
		return borderTop;
	}
	public void setBorderTop(Integer borderTop) {
		this.borderTop = borderTop;
	}
	public Integer getBorderLeft() {
		return borderLeft;
	}
	public void setBorderLeft(Integer borderLeft) {
		this.borderLeft = borderLeft;
	}
	public Integer getBorderCenter() {
		return borderCenter;
	}
	public void setBorderCenter(Integer borderCenter) {
		this.borderCenter = borderCenter;
	}
	public Integer getBorderRight() {
		return borderRight;
	}
	public void setBorderRight(Integer borderRight) {
		this.borderRight = borderRight;
	}
	public Integer getBorderBottom() {
		return borderBottom;
	}
	public void setBorderBottom(Integer borderBottom) {
		this.borderBottom = borderBottom;
	}
	public Integer getGridColumns() {
		return gridColumns;
	}
	public void setGridColumns(Integer gridColumns) {
		this.gridColumns = gridColumns;
	}
	public Integer getGap() {
		return gap;
	}
	public void setGap(Integer gap) {
		this.gap = gap;
	}

}
