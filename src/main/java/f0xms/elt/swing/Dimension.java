
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.DIMENSIONS;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_BOUNDS;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_LOCATION;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_MAXIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_MINIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_PREFERRED_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_SIZE;

import java.awt.Point;
import java.awt.Rectangle;

import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.utils.Dimensions;

public class Dimension implements f0xms.elt.core.Fluent {

	public static Constants SET = DIMENSIONS,
		BOUNDS = DIMENSIONS_BOUNDS,
		LOCATION = DIMENSIONS_LOCATION,
		SIZE = DIMENSIONS_SIZE,
		MINIMUM_SIZE = DIMENSIONS_MINIMUM_SIZE,
		PREFERRED_SIZE = DIMENSIONS_PREFERRED_SIZE,
		MAXIMUM_SIZE = DIMENSIONS_MAXIMUM_SIZE;

	public static Constants[] KEYS = {
		BOUNDS,
		LOCATION,
		SIZE,
		MINIMUM_SIZE,
		PREFERRED_SIZE,
		MAXIMUM_SIZE,
	};

	Dimensions dimensions = new Dimensions();

	Fluent fluent;

	Dimension(Element element) {
		fluent = new Fluent(element);
	}

	public Dimension() {
		this(null);
	}

	public static Dimension to(Element element) {
		return new Dimension(element);
	}

	@Override
	public Object[] getValues() {
		return new Object[] {
			dimensions.getBounds(),
			dimensions.getLocation(),
			dimensions.getSize(),
			dimensions.getMinimumSize(),
			dimensions.getPreferredSize(),
			dimensions.getMaximumSize(),
		};
	}

	@Override
	public Constants[] getKeys() {
		return KEYS;
	}

	public Dimension bounds(Rectangle value) {
		dimensions.setBounds(value);
		fluent.handler(BOUNDS, value);
		return this;
	}

	public Dimension location(Point value) {
		dimensions.setLocation(value);
		fluent.handler(LOCATION, value);
		return this;
	}

	public Dimension size(java.awt.Dimension value) {
		dimensions.setSize(value);
		fluent.handler(SIZE, value);
		return this;
	}

	public Dimension size(int w, int h) {
		return size(new java.awt.Dimension(w, h));
	}

	public Dimension minimum_size(java.awt.Dimension value) {
		dimensions.setMinimumSize(value);
		fluent.handler(MINIMUM_SIZE, value);
		return this;
	}

	public Dimension minimum_size(int w, int h) {
		return minimum_size(new java.awt.Dimension(w, h));
	}

	public Dimension preferred_size(java.awt.Dimension value) {
		dimensions.setPreferredSize(value);
		fluent.handler(PREFERRED_SIZE, value);
		return this;
	}

	public Dimension preferred_size(int w, int h) {
		return preferred_size(new java.awt.Dimension(w, h));
	}

	public Dimension maximum_size(java.awt.Dimension value) {
		dimensions.setMaximumSize(value);
		fluent.handler(MAXIMUM_SIZE, value);
		return this;
	}

	public Dimension maximum_size(int w, int h) {
		return maximum_size(new java.awt.Dimension(w, h));
	}

}
