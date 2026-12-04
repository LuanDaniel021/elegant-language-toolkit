package f0xms.elt.swing.utils;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;

public class Utils {

	public static final Map<String,Integer> FONT_STYLE = new HashMap<>();
	
	static {
		FONT_STYLE.put("plain", Font.PLAIN);
		FONT_STYLE.put("bold", Font.BOLD);
		FONT_STYLE.put("italic", Font.ITALIC);
		FONT_STYLE.put("italic-bold", Font.ITALIC | Font.BOLD);
	}
	
}
