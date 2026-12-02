package f0xms.elt.swing;

import javax.swing.JPasswordField;

final class Password {
    static final Prototype<JPasswordField> PROTOTYPE = new Prototype<JPasswordField>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.VALUE, (component, value) ->
                component.setText(value == null ? "" : value.toString()));
    }
}
