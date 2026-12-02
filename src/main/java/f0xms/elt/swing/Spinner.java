
package f0xms.elt.swing;

import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

final class Spinner {
    static final Prototype<JSpinner> PROTOTYPE = new Prototype<JSpinner>();

    static {
        Toolset.registerComponentStyles(PROTOTYPE);
        PROTOTYPE.put(Content.VALUE, Spinner::setValue);
    }

    private static void setValue(JSpinner spinner, Object value) {
        if (!(value instanceof Number)) {
            throw new IllegalArgumentException("Spinner value must be a number.");
        }
        spinner.setValue(value);
    }

    static JSpinner make() {
        return new JSpinner(new SpinnerNumberModel(0, null, null, 1));
    }
}
