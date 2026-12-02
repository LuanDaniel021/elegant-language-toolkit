
package f0xms.elt.swing;

import javax.swing.JProgressBar;

final class ProgressBar {
    static final Prototype<JProgressBar> PROTOTYPE = new Prototype<JProgressBar>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.MINIMUM, (component, value) ->
                component.setMinimum(number(value, "minimum")));
        PROTOTYPE.put(Content.MAXIMUM, (component, value) ->
                component.setMaximum(number(value, "maximum")));
        PROTOTYPE.put(Content.VALUE, (component, value) ->
                component.setValue(number(value, "value")));
    }

    private static int number(Object value, String name) {
        if (!(value instanceof Number)) {
            throw new IllegalArgumentException("ProgressBar " + name + " must be a number.");
        }
        return ((Number) value).intValue();
    }
}
