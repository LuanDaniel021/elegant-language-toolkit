
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.LAYOUT;
import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER_BOTTOM;
import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER_CENTER;
import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER_LEFT;
import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER_RIGHT;
import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER_TOP;
import static f0xms.elt.swing.core.Constants.LAYOUT_GAP;
import static f0xms.elt.swing.core.Constants.LAYOUT_GRID_COLUMNS;
import static f0xms.elt.swing.core.Constants.LAYOUT_MANAGER;
import static f0xms.elt.swing.core.Constants.LAYOUT_SPACING;
import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER;

import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Layout implements f0xms.elt.core.Fluent {

	public static final Constants SET = LAYOUT,
		MANAGER = LAYOUT_MANAGER,
		BORDER = LAYOUT_BORDER,
		SPACING = LAYOUT_SPACING,
		BORDER_TOP = LAYOUT_BORDER_TOP,
		BORDER_LEFT = LAYOUT_BORDER_LEFT,
		BORDER_CENTER = LAYOUT_BORDER_CENTER,
		BORDER_RIGHT = LAYOUT_BORDER_RIGHT,
		BORDER_BOTTOM = LAYOUT_BORDER_BOTTOM,
		GRID_COLUMNS = LAYOUT_GRID_COLUMNS,
		GAP = LAYOUT_GAP;

	public static final Constants[] KEYS = {
		SPACING,
		BORDER_TOP,
		BORDER_LEFT,
		BORDER_CENTER,
		BORDER_RIGHT,
		BORDER_BOTTOM,
		GRID_COLUMNS,
		GAP
	};

	private Integer spacing,
		borderTop,
		borderLeft,
		borderCenter,
		borderRight,
		borderBottom,
		gridColumns,
		gap;

	Element element;

	public Layout(Element element) {
		this.element = element;
	}

	public Layout() {
		this(null);
	}

	public static Layout to(Element element) {
		return new Layout(element);
	}

	@Override
	public Object[] getValues() {
		return new Object[] {
			getSpacing(),
			getBorderTop(),
			getBorderLeft(),
			getBorderCenter(),
			getBorderRight(),
			getBorderBottom(),
			getGridColumns(),
			getGap(),
		};
	}

	@Override
	public Constants[] getKeys() {
		return KEYS;
	}

	public Layout spacing(int value) {
		apply(SPACING, value);
		return this;
	}

	public Layout border_top(int value) {
		apply(BORDER_TOP, value);
		return this;
	}

	public Layout border_left(int value) {
		apply(BORDER_LEFT, value);
		return this;
	}

	public Layout border_center(int value) {
		apply(BORDER_CENTER, value);
		return this;
	}

	public Layout border_right(int value) {
		apply(BORDER_RIGHT, value);
		return this;
	}

	public Layout border_bottom(int value) {
		apply(BORDER_BOTTOM, value);
		return this;
	}

	public Layout grid_columns(int value) {
		apply(GRID_COLUMNS, value);
		return this;
	}

	public Layout gap(int value) {
		apply(GAP, value);
		return this;
	}

	// TODO get/set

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

	@Override
	public Prototype<?> getPrototype() {
		return element.getPrototype();
	}

}
