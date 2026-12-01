package f0xms.elt.swing;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractButton;
import javax.swing.JComponent;

import f0xms.elt.core.Domain;
import f0xms.elt.core.Element;
import f0xms.elt.core.Event;
import f0xms.elt.core.Origin;

public class Listener extends Domain {

	private final JComponent component;

	public Listener(Element element) {
		super(element);
		this.component = null;
	}

	public Listener(JComponent component) {
		super(null);
		if (component == null) {
			throw new IllegalArgumentException("Component cannot be null.");
		}
		this.component = component;
	}

	public static Listener to(Element element) {
		return new Listener(element);
	}

	public static Listener to(JComponent component) {
		return new Listener(component);
	}

	public Listener click(Event... events) {
		if (events == null) {
			throw new IllegalArgumentException("Events cannot be null.");
		}

		if (component == null) {
			return handler("click", events);
		}

		for (Event event : events) {
			if (event == null) {
				throw new IllegalArgumentException("Click event cannot be null.");
			}

			if (component instanceof AbstractButton) {
				((AbstractButton) component).addActionListener(e ->
					event.event(() -> e.getSource()));
			} else {
				component.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						event.event(() -> e.getSource());
					}
				});
			}
		}

		return this;
	}

	public Listener windowClosing(Event event) { return this; }
	public Listener windowOpened(Event event) { return this; }
	public Listener windowClosed(Event event) { return this; }
	public Listener windowIconified(Event event) { return this; }
	public Listener windowDeiconified(Event event) { return this; }
	public Listener windowActivated(Event event) { return this; }
	public Listener windowDeactivated(Event event) { return this; }
	public Listener resized(Event... events) { return this; }
	public Listener moved(Event... events) { return this; }
}
