package f0xms.elt.core;

import java.util.Map;
import java.util.function.BiConsumer;

public interface Prototype {

	public boolean accept( Object key );

	public Map<Object, BiConsumer<Object,Object>> getHandlers();

}
