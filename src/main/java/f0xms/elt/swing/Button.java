package f0xms.elt.swing;

import javax.swing.JButton;

final class Button {

    public static final Prototype<JButton> PROTOTYPE = new Prototype<JButton>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.TEXT, Button::setText);
    }

    private static void setText(JButton button, Object value) {
        if (value != null) {
            Toolset.jButtonSetText(button, value.toString());
        }
    }
}
