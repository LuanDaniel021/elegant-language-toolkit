
package f0xms.elt.swing;

import static f0xms.elt.swing.core.constants.Layout.LAYOUT;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_ALIGNMENT_X;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_ALIGNMENT_Y;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_BORDER;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_GAP;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_GRID_COLUMNS;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_LOCATION;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_MANAGER;
import static f0xms.elt.swing.core.constants.Layout.LAYOUT_SPACING;

import java.awt.Point;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Layouts extends f0xms.elt.swing.core.Fluent<Layouts> {

	//@formatter:off
	public static final Constants SET = LAYOUT,
		MANAGER      = LAYOUT_MANAGER,
		BORDER       = LAYOUT_BORDER,
		ALIGNMENT_X  = LAYOUT_ALIGNMENT_X,
		ALIGNMENT_Y  = LAYOUT_ALIGNMENT_Y,
		GAP          = LAYOUT_GAP,
		GRID_COLUMNS = LAYOUT_GRID_COLUMNS,
		SPACING      = LAYOUT_SPACING,
		LOCATION     = LAYOUT_LOCATION;
	//@formatter:on

	Layouts(Prototype<?> prototype) {
		super(prototype,
			ALIGNMENT_X,
			ALIGNMENT_Y,
			GAP,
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

	public static Layouts to(Element el) {
		return new Layouts(el.getPrototype());
	}

	public Layouts alignmentX(int value) {
		return setValue(ALIGNMENT_X, (float) value);
	}

	public Layouts alignmentY(int value) {
		return setValue(ALIGNMENT_Y, (float) value);
	}

	public Layouts location(Point value) {
		return setValue(LOCATION, value);
	}

	public Layouts location(int x, int y) {
		return location(new Point(x, y));
	}

	public Layouts gap(int value) {
		return setValue(GAP, value);
	}

	public Layouts grid_columns(int value) {
		return setValue(GRID_COLUMNS, value);
	}

	public Layouts spacing(int value) {
		return setValue(SPACING, value);
	}

}
