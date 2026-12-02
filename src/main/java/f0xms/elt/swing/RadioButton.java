
package f0xms.elt.swing;

import javax.swing.JRadioButton;

final class RadioButton {
    static final Prototype<JRadioButton> PROTOTYPE = new Prototype<JRadioButton>();

    static {
        PROTOTYPE.put(Content.TEXT, (component, value) ->
                component.setText(value == null ? "" : value.toString()));
        PROTOTYPE.put(Content.SELECTED, (component, value) ->
                component.setSelected(Boolean.TRUE.equals(value)));
    }
}
