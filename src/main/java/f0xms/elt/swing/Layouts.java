package f0xms.elt.swing;

import static f0xms.elt.swing.core.constants.Layout.LAYOUT;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_ALIGNMENT_X;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_ALIGNMENT_Y;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_GRID_COLUMNS;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_LOCATION;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_MANAGER;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_SPACING;

import java.awt.Dimension;
import java.awt.Point;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Layouts extends f0xms.elt.swing.core.Fluent<Layouts> {

	//@formatter:off
	public static final Constants SET = LAYOUT,
		MANAGER      = LAYOUT_MANAGER,
		ALIGNMENT_X  = LAYOUT_ALIGNMENT_X,
		ALIGNMENT_Y  = LAYOUT_ALIGNMENT_Y,
		GRID_COLUMNS = LAYOUT_GRID_COLUMNS,
		SPACING      = LAYOUT_SPACING,
		LOCATION     = LAYOUT_LOCATION;
	//@formatter:on

	Layouts(Prototype<?> prototype) {
		super(prototype,
			MANAGER,
			ALIGNMENT_X,
			ALIGNMENT_Y,
			GRID_COLUMNS,
			SPACING,
			LOCATION
		);
	}

	public Layouts(Element element) {
		this(element.getPrototype());
	}

	public Layouts() {
		this((Prototype<?>) null);
	}

	public static Layouts to(Element element) {
		return new Layouts(element.getPrototype());
	}

	public Layouts manager(java.awt.LayoutManager value) {
		return setValue(MANAGER, value);
	}

	public Layouts alignmentX(int value) {
		return alignmentX((float) value);
	}

	public Layouts alignmentX(float value) {
		return setValue(ALIGNMENT_X, value);
	}

	public Layouts alignmentY(int value) {
		return alignmentY((float) value);
	}

	public Layouts alignmentY(float value) {
		return setValue(ALIGNMENT_Y, value);
	}

	public Layouts location(Point value) {
		return setValue(LOCATION, value);
	}

	public Layouts location(int x, int y) {
		return location(new Point(x, y));
	}

	public Layouts grid_columns(int value) {
		return setValue(GRID_COLUMNS, value);
	}

	public Layouts spacing(int value) {
		return setValue(SPACING, value);
	}

	public Layouts spacing(int horizontal, int vertical) {
		return setValue(SPACING, new Dimension(horizontal, vertical));
	}
}
