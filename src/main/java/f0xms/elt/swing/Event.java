package f0xms.elt.swing;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

import javax.swing.JComponent;

public class Event {

	public static void onClick( Element element, Consumer<MouseEvent> event ) {
		Target target = element.getTarget();
		JComponent root = (JComponent) target.getRoot();
		root.addMouseListener(
			new MouseAdapter() {
				
				@Override public void mousePressed(MouseEvent e) { event.accept( e ); }
			
			}
		);
	}

}
