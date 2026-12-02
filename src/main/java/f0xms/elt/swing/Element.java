package f0xms.elt.swing;

import java.util.function.BiConsumer;

public final class Element {
    private final Target target;
    private final Prototype<?> prototype;

    public Element(Prototype<?> prototype) {
        this.target = new Target();
        this.prototype = prototype;
    }

    public void set(Key key, Object value) {
        @SuppressWarnings("unchecked")
        BiConsumer<Object, Object> handler =
                (BiConsumer<Object, Object>) prototype.get(key);

        if (handler != null) {
            handler.accept(target.getRoot(), value);
        }
    }

    public Prototype<?> getPrototype() { return prototype; }
    public Target getTarget() { return target; }
}
