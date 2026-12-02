
package f0xms.elt.swing;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

import javax.swing.AbstractButton;
import javax.swing.JComponent;

public final class Event {

    private Event() {
    }

    public static void onClick(Element element, Consumer<MouseEvent> handler) {
        if (element == null || handler == null) {
            throw new IllegalArgumentException("Element and click handler cannot be null.");
        }

        Object target = element.getTarget().getRoot();
        if (!(target instanceof JComponent)) {
            throw new IllegalArgumentException("Click events require a Swing JComponent.");
        }

        JComponent component = (JComponent) target;
        component.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                handler.accept(event);
            }
        });
    }

    public static void onAction(Element element, ActionListener handler) {
        if (element == null || handler == null) {
            throw new IllegalArgumentException("Element and action handler cannot be null.");
        }

        Object target = element.getTarget().getRoot();
        if (!(target instanceof AbstractButton)) {
            throw new IllegalArgumentException("Action events require an AbstractButton.");
        }

        ((AbstractButton) target).addActionListener(handler);
    }
}
