package f0xms.elt.swing;

import javax.swing.JCheckBox;

final class CheckBox {
    static final Prototype<JCheckBox> PROTOTYPE = new Prototype<JCheckBox>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Key.TEXT, (component, value) ->
                component.setText(value == null ? "" : value.toString()));
        PROTOTYPE.put(Key.SELECTED, (component, value) ->
                component.setSelected(Boolean.TRUE.equals(value)));
    }
}
