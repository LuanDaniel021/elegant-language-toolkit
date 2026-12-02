package f0xms.elt.swing;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

final class Label {

    public static final Prototype<JLabel> PROTOTYPE = new Prototype<JLabel>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.TEXT, Label::setText);
        PROTOTYPE.put(Content.SRC, Label::setIcon);
    }

    private static void setText(JLabel label, Object value) {
        Toolset.jLabelSetText(label, value == null ? null : value.toString());
    }

    private static void setIcon(JLabel label, Object value) {
        if (value == null) {
            label.setIcon(null);
        } else if (value instanceof ImageIcon) {
            Toolset.jLabelSetIcon(label, (ImageIcon) value);
        } else if (value instanceof String) {
            Toolset.jLabelSetIcon(label, (String) value);
        } else {
            throw new IllegalArgumentException(
                    "JLabel icon must be an ImageIcon, a String path, or null.");
        }
    }
}
