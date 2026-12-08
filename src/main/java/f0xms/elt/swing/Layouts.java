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

import java.awt.BorderLayout;
import java.awt.Dimension;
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
			MANAGER,
			BORDER,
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

	public static Layouts to(Element element) {
		return new Layouts(element.getPrototype());
	}

	public Layouts manager(java.awt.LayoutManager value) {
		return setValue(MANAGER, value);
	}

	public Layouts border(String value) {
		if (value == null) return setValue(BORDER, null);
		switch (value.trim().toLowerCase()) {
			case "north":
			case "top": return setValue(BORDER, BorderLayout.NORTH);
			case "south":
			case "bottom": return setValue(BORDER, BorderLayout.SOUTH);
			case "east":
			case "right": return setValue(BORDER, BorderLayout.EAST);
			case "west":
			case "left": return setValue(BORDER, BorderLayout.WEST);
			case "center": return setValue(BORDER, BorderLayout.CENTER);
			case "page_start": return setValue(BORDER, BorderLayout.PAGE_START);
			case "page_end": return setValue(BORDER, BorderLayout.PAGE_END);
			case "line_start": return setValue(BORDER, BorderLayout.LINE_START);
			case "line_end": return setValue(BORDER, BorderLayout.LINE_END);
			default: throw new IllegalArgumentException("Unsupported BorderLayout region: " + value);
		}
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

	public Layouts gap(int value) {
		return setValue(GAP, value);
	}

	public Layouts gap(int horizontal, int vertical) {
		return setValue(GAP, new Dimension(horizontal, vertical));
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
