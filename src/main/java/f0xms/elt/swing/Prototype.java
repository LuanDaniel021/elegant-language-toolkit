package f0xms.elt.swing;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

class Prototype<T> {
    private final Map<Key, BiConsumer<T, Object>> handlers = new HashMap<>();

    public void put(Key key, BiConsumer<T, Object> value) {
        if (key == null || value == null) {
            throw new IllegalArgumentException("Key and handler cannot be null.");
        }
        handlers.put(key, value);
    }

    public BiConsumer<T, Object> get(Key key) {
        return handlers.get(key);
    }
}
