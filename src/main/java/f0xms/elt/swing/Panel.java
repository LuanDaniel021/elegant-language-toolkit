package f0xms.elt.swing;

import java.util.List;

import javax.swing.JPanel;

final class Panel {

    public static final Prototype<JPanel> PROTOTYPE = new Prototype<JPanel>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.CHILDREN, Panel::addChildren);
    }

    @SuppressWarnings("unchecked")
    private static void addChildren(JPanel panel, Object value) {
        if (value != null && !(value instanceof List<?>)) {
            throw new IllegalArgumentException("Panel children must be a List<Element>.");
        }
        Toolset.jPanelAddAll(panel, (List<Element>) value);
    }
}
