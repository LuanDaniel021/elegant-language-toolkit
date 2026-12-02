
package f0xms.elt.swing;

import javax.swing.JCheckBox;

final class CheckBox {
    static final Prototype<JCheckBox> PROTOTYPE = new Prototype<JCheckBox>();

    static {
        PROTOTYPE.put(Content.TEXT, (component, value) ->
                component.setText(value == null ? "" : value.toString()));
        PROTOTYPE.put(Content.SELECTED, (component, value) ->
                component.setSelected(Boolean.TRUE.equals(value)));
    }
}
