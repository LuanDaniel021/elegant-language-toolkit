
package f0xms.elt.swing;

import javax.swing.JComboBox;

final class ComboBox {
    static final Prototype<JComboBox<Object>> PROTOTYPE =
            new Prototype<JComboBox<Object>>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.ITEMS, ComboBox::setItems);
        PROTOTYPE.put(Content.VALUE, ComboBox::setValue);
    }

    private static void setItems(JComboBox<Object> combo, Object value) {
        combo.removeAllItems();
        if (value == null) {
            return;
        }
        if (!(value instanceof Object[])) {
            throw new IllegalArgumentException("ComboBox items must be an Object array.");
        }
        for (Object item : (Object[]) value) {
            combo.addItem(item);
        }
    }

    private static void setValue(JComboBox<Object> combo, Object value) {
        combo.setSelectedItem(value);
    }

}
