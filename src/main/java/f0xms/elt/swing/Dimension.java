
package f0xms.elt.swing;

import static f0xms.elt.swing.core.Constants.DIMENSION;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_BOUNDS;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_LOCATION;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_MAXIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_MINIMUM_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_PREFERRED_SIZE;
import static f0xms.elt.swing.core.Constants.DIMENSIONS_SIZE;

import java.awt.Point;
import java.awt.Rectangle;

import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Prototype;
import f0xms.elt.swing.core.utils.Dimensions;

public class Dimension implements f0xms.elt.core.Fluent {

	public static Constants SET = DIMENSION,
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

	Element element;

	Dimension(Element element) {
		this.element = element;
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
		apply(BOUNDS, value);
		return this;
	}

	public Dimension location(Point value) {
		dimensions.setLocation(value);
		apply(LOCATION, value);
		return this;
	}

	public Dimension size(java.awt.Dimension value) {
		dimensions.setSize(value);
		apply(SIZE, value);
		return this;
	}

	public Dimension size(int w, int h) {
		return size(new java.awt.Dimension(w, h));
	}

	public Dimension minimum_size(java.awt.Dimension value) {
		dimensions.setMinimumSize(value);
		apply(MINIMUM_SIZE, value);
		return this;
	}

	public Dimension minimum_size(int w, int h) {
		return minimum_size(new java.awt.Dimension(w, h));
	}

	public Dimension preferred_size(java.awt.Dimension value) {
		dimensions.setPreferredSize(value);
		apply(PREFERRED_SIZE, value);
		return this;
	}

	public Dimension preferred_size(int w, int h) {
		return preferred_size(new java.awt.Dimension(w, h));
	}

	public Dimension maximum_size(java.awt.Dimension value) {
		dimensions.setMaximumSize(value);
		apply(MAXIMUM_SIZE, value);
		return this;
	}

	public Dimension maximum_size(int w, int h) {
		return maximum_size(new java.awt.Dimension(w, h));
	}

	@Override
	public Prototype<?> getPrototype() {
		return element.getPrototype();
	}

}
