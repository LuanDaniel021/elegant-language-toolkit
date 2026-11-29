package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;

public final class Element implements f0xms.elt.core.Element {
    private final Map<Object, Object> attributes = new HashMap<>();
    private final Prototype prototype;

    public Element(Prototype prototype) {
        if (prototype == null) throw new IllegalArgumentException("An element must have a prototype.");
        this.prototype = prototype;

        // Domain attributes exist on every element; put remains the explicit creation operation.
        for (String key : Content.KEYS) attributes.put(key, null);
        for (String key : Style.KEYS) attributes.put(key, null);
        for (String key : Layout.KEYS) attributes.put(key, null);
        for (Object key : prototype.getHandlers().keySet()) attributes.putIfAbsent(key, null);
    }

    @Override
    public void put(Object key, Object value) {
        attributes.put(key, value);
    }

    @Override
    public void set(Object key, Object value) {
        if (!attributes.containsKey(key)) {
            throw new IllegalArgumentException("Unknown element attribute: " + key);
        }
        attributes.put(key, value);
    }

    @Override
    public Object get(Object key) {
        return attributes.get(key);
    }

    @Override
    public Prototype getPrototype() {
        return prototype;
    }
}
