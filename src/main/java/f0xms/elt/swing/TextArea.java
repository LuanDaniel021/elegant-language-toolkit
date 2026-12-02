
package f0xms.elt.swing;

import javax.swing.JTextArea;

final class TextArea {
    static final Prototype<JTextArea> PROTOTYPE = new Prototype<JTextArea>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.VALUE, (component, value) ->
                component.setText(value == null ? "" : value.toString()));
    }
}
