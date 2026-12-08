package f0xms.elt.swing;

import static f0xms.elt.swing.core.constants.Dimension.DIMENSION;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_BOUNDS;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_MAXIMUM_SIZE;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_MINIMUM_SIZE;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_PREFERRED_SIZE;
import static f0xms.elt.swing.core.constants.Dimension.DIMENSION_SIZE;

import java.awt.Dimension;
import java.awt.Rectangle;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Fluent;
import f0xms.elt.swing.core.Prototype;

public final class Dimensions extends Fluent<Dimensions> {

	//@formatter:off
	public static final Constants SET = DIMENSION,
		BOUNDS         = DIMENSION_BOUNDS,
		MAXIMUM_SIZE   = DIMENSION_MAXIMUM_SIZE,
		MINIMUM_SIZE   = DIMENSION_MINIMUM_SIZE,
		PREFERRED_SIZE = DIMENSION_PREFERRED_SIZE,
		SIZE           = DIMENSION_SIZE;
	//@formatter:on

	Dimensions(Prototype<?> prototype) {
		super(prototype, BOUNDS, MAXIMUM_SIZE, MINIMUM_SIZE, PREFERRED_SIZE, SIZE);
	}

	public Dimensions(Element element) {
		this(element.getPrototype());
	}

	public Dimensions() {
		this((Prototype<?>) null);
	}

	public static Dimensions to(Element element) {
		return new Dimensions(element.getPrototype());
	}

	public Dimensions bounds(Rectangle value) {
		return setValue(BOUNDS, value);
	}

	public Dimensions bounds(int x, int y, int width, int height) {
		return bounds(new Rectangle(x, y, width, height));
	}

	public Dimensions maximum_size(Dimension value) {
		return setValue(MAXIMUM_SIZE, value);
	}

	public Dimensions maximum_size(int width, int height) {
		return maximum_size(new Dimension(width, height));
	}

	public Dimensions minimum_size(Dimension value) {
		return setValue(MINIMUM_SIZE, value);
	}

	public Dimensions minimum_size(int width, int height) {
		return minimum_size(new Dimension(width, height));
	}

	public Dimensions preferred_size(Dimension value) {
		return setValue(PREFERRED_SIZE, value);
	}

	public Dimensions preferred_size(int width, int height) {
		return preferred_size(new Dimension(width, height));
	}

	public Dimensions size(Dimension value) {
		return setValue(SIZE, value);
	}

	public Dimensions size(int width, int height) {
		return size(new Dimension(width, height));
	}
}
