package f0xms.elt.swing.core.adapters;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import javax.swing.JSeparator;

import f0xms.elt.core.Constants;
import f0xms.elt.swing.core.Prototype;

public final class Separator extends Prototype<JSeparator> {

    public static final Map<Constants, BiConsumer<JSeparator, Object>> HANDLERS = new HashMap<>();

    static {
        Component.setup(new Prototype<JSeparator>(null, HANDLERS));
    }

    public Separator() {
        super(new JSeparator(), HANDLERS);
    }
}
