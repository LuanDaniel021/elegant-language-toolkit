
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

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.Prototype;

public final class Dimensions extends Fluent<Dimensions> {

	//@formatter:off
	public static Constants SET = DIMENSION,
		BOUNDS         = DIMENSION_BOUNDS,
		LOCATION       = DIMENSION_LOCATION,
		MAXIMUM_SIZE   = DIMENSION_MAXIMUM_SIZE,
		MINIMUM_SIZE   = DIMENSION_MINIMUM_SIZE,
		PREFERRED_SIZE = DIMENSION_PREFERRED_SIZE,
		SIZE           = DIMENSION_SIZE;
	//@formatter:on

	Dimensions(Prototype<?> prototype) {
		super(prototype,
			BOUNDS,
			LOCATION,
			MAXIMUM_SIZE,
			MINIMUM_SIZE,
			PREFERRED_SIZE,
			SIZE
		);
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
		return setValue(BOUNDS, value);
	}

	public Dimensions location(Point value) {
		return setValue(LOCATION, value);
	}

	public Dimensions maximum_size(Dimension value) {
		return setValue(MAXIMUM_SIZE, value);
	}

	public Dimensions maximum_size(int w, int h) {
		return maximum_size(new Dimension(w, h));
	}

	public Dimensions minimum_size(Dimension value) {
		return setValue(MINIMUM_SIZE, value);
	}

	public Dimensions minimum_size(int w, int h) {
		return minimum_size(new Dimension(w, h));
	}

	public Dimensions preferred_size(Dimension value) {
		return setValue(PREFERRED_SIZE, value);
	}

	public Dimensions preferred_size(int w, int h) {
		return preferred_size(new Dimension(w, h));
	}

	public Dimensions size(Dimension value) {
		return setValue(SIZE, value);
	}

	public Dimensions size(int w, int h) {
		return size(new Dimension(w, h));
	}

}
