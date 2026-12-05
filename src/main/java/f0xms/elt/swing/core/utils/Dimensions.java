
package f0xms.elt.swing.core.utils;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;

public class Dimensions {

	private Rectangle bounds;

	private Point location;

	private Dimension size;

	private Dimension minimumSize;

	private Dimension preferredSize;

	private Dimension maximumSize;

	public Rectangle getBounds() {
		return bounds;
	}

	public void setBounds(Rectangle bounds) {
		this.bounds = bounds;
	}

	public Point getLocation() {
		return location;
	}

	public void setLocation(Point location) {
		this.location = location;
	}

	public Dimension getSize() {
		return size;
	}

	public void setSize(Dimension size) {
		this.size = size;
	}

	public Dimension getMinimumSize() {
		return minimumSize;
	}

	public void setMinimumSize(Dimension minimum_size) {
		this.minimumSize = minimum_size;
	}

	public Dimension getPreferredSize() {
		return preferredSize;
	}

	public void setPreferredSize(Dimension preferred_size) {
		this.preferredSize = preferred_size;
	}

	public Dimension getMaximumSize() {
		return maximumSize;
	}

	public void setMaximumSize(Dimension maximum_size) {
		this.maximumSize = maximum_size;
	}

}
