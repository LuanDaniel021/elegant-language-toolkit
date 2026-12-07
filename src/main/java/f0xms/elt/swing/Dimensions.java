
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.DIMENSION;
import static f0xms.elt.swing.core.Constants.DIMENSION_BOUNDS;
import static f0xms.elt.swing.core.Constants.DIMENSION_LOCATION;
import static f0xms.elt.swing.core.Constants.DIMENSION_MAXIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSION_MINIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSION_PREFERRED_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSION_SIZE;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.Prototype;

public final class Dimensions extends Fluent<Dimensions> {

	private static final Map<Constants, BiConsumer<Dimensions, Object>> map = new HashMap<>();

	//@formatter:off
	public static Constants SET = DIMENSION,
		BOUNDS         = DIMENSION_BOUNDS,
		LOCATION       = DIMENSION_LOCATION,
		MAXIMUM_SIZE   = DIMENSION_MAXIMUM_SIZE,
		MINIMUM_SIZE   = DIMENSION_MINIMUM_SIZE,
		PREFERRED_SIZE = DIMENSION_PREFERRED_SIZE,
		SIZE           = DIMENSION_SIZE;
	static {
		map.put(BOUNDS,         ( dimension, value ) -> dimension.bounds        = (Rectangle) value);
		map.put(LOCATION,       ( dimension, value ) -> dimension.location      = (Point)     value);
		map.put(MAXIMUM_SIZE,   ( dimension, value ) -> dimension.maximumSize   = (Dimension) value);
		map.put(MINIMUM_SIZE,   ( dimension, value ) -> dimension.minimumSize   = (Dimension) value);
		map.put(PREFERRED_SIZE, ( dimension, value ) -> dimension.preferredSize = (Dimension) value);
		map.put(SIZE,           ( dimension, value ) -> dimension.size          = (Dimension) value);
	}
	//@formatter:on

	protected Rectangle bounds;

	protected Point location;

	protected Dimension maximumSize;

	protected Dimension minimumSize;

	protected Dimension preferredSize;

	protected Dimension size;

	Dimensions(Prototype<?> prototype) {
		super(map, prototype);
	}

	public Dimensions(Element element) {
		this(element.getPrototype());
	}

	public Dimensions() {
		this((Prototype<?>) null);
	}

	public static Dimensions to(Element el) {
		return new Dimensions(el.getPrototype());
	}

	public Dimensions bounds(Rectangle value) {
		return setValueWithKey(BOUNDS, value);
	}

	public Dimensions location(Point value) {
		return setValueWithKey(LOCATION, value);
	}

	public Dimensions maximum_size(Dimension value) {
		return setValueWithKey(MAXIMUM_SIZE, value);
	}

	public Dimensions maximum_size(int w, int h) {
		return maximum_size(new Dimension(w, h));
	}

	public Dimensions minimum_size(Dimension value) {
		return setValueWithKey(MINIMUM_SIZE, value);
	}

	public Dimensions minimum_size(int w, int h) {
		return minimum_size(new Dimension(w, h));
	}

	public Dimensions preferred_size(Dimension value) {
		return setValueWithKey(PREFERRED_SIZE, value);
	}

	public Dimensions preferred_size(int w, int h) {
		return preferred_size(new Dimension(w, h));
	}

	public Dimensions size(Dimension value) {
		return setValueWithKey(SIZE, value);
	}

	public Dimensions size(int w, int h) {
		return size(new Dimension(w, h));
	}

	//@formatter:off
	@Override
	public Map<Constants, Object> getValues() {
		Map<Constants, Object> map = new HashMap<>();
		map.put(DIMENSION_BOUNDS,         bounds       );
		map.put(DIMENSION_LOCATION,       location     );
		map.put(DIMENSION_MAXIMUM_SIZE,   maximumSize  );
		map.put(DIMENSION_MINIMUM_SIZE,   minimumSize  );
		map.put(DIMENSION_PREFERRED_SIZE, preferredSize);
		map.put(DIMENSION_SIZE,           size         );
		return map;
	}
}
