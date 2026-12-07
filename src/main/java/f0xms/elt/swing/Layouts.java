
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.LAYOUT;
import static f0xms.elt.swing.core.Constants.LAYOUT_ALIGNMENT_X;
import static f0xms.elt.swing.core.Constants.LAYOUT_ALIGNMENT_Y;
import static f0xms.elt.swing.core.Constants.LAYOUT_BORDER;
import static f0xms.elt.swing.core.Constants.LAYOUT_GAP;
import static f0xms.elt.swing.core.Constants.LAYOUT_GRID_COLUMNS;
import static f0xms.elt.swing.core.Constants.LAYOUT_MANAGER;
import static f0xms.elt.swing.core.Constants.LAYOUT_SPACING;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public class Layouts extends f0xms.elt.swing.core.Fluent<Layouts> {

	private static final Map<Constants, BiConsumer<Layouts, Object>> HANDLERS = new HashMap<>();

	//@formatter:off
	public static final Constants SET = LAYOUT,
		MANAGER      = LAYOUT_MANAGER,
		BORDER       = LAYOUT_BORDER,
		ALIGNMENT_X  = LAYOUT_ALIGNMENT_X,
		ALIGNMENT_Y  = LAYOUT_ALIGNMENT_Y,
		GAP          = LAYOUT_GAP,
		GRID_COLUMNS = LAYOUT_GRID_COLUMNS,
		SPACING      = LAYOUT_SPACING;
	static {
		HANDLERS.put(ALIGNMENT_X,  ( layout, value ) -> layout.alignmentX  = (Float)   value);
		HANDLERS.put(ALIGNMENT_Y,  ( layout, value ) -> layout.alignmentY  = (Float)   value);
		HANDLERS.put(GAP,          ( layout, value ) -> layout.gap         = (Integer) value);
		HANDLERS.put(GRID_COLUMNS, ( layout, value ) -> layout.gridColumns = (Integer) value);
		HANDLERS.put(SPACING,      ( layout, value ) -> layout.spacing     = (Integer) value);
	}
	//@formatter:on

	protected Float alignmentX;

	protected Float alignmentY;

	protected Integer gap;

	protected Integer gridColumns;

	protected Integer spacing;

	Layouts(Prototype<?> prototype) {
		super(HANDLERS, prototype);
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
		return setValueWithKey(ALIGNMENT_X, (float) value);
	}

	public Layouts alignmentY(int value) {
		return setValueWithKey(ALIGNMENT_Y, (float) value);
	}

	public Layouts gap(int value) {
		return setValueWithKey(GAP, value);
	}

	public Layouts grid_columns(int value) {
		return setValueWithKey(GRID_COLUMNS, value);
	}

	public Layouts spacing(int value) {
		return setValueWithKey(SPACING, value);
	}
}
