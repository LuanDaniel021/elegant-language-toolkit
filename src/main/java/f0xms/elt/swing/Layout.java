package f0xms.elt.swing;

public class Layout extends Domain {

    public static final Key[] KEYS = {
        Key.SET, Key.GRID, Key.FLOW, Key.SPACING, Key.BORDER_TOP,
        Key.BORDER_LEFT, Key.BORDER_CENTER, Key.BORDER_RIGHT,
        Key.BORDER_BOTTOM, Key.GRID_COLUMNS, Key.GAP
    };

    private Layout(Element element) { super(element); }

    public static Layout to(Element element) { return new Layout(element); }

    public Layout spacing(int value) { return handler(Key.SPACING, Integer.toString(value)); }
    public Layout border_top(int value) { return handler(Key.BORDER_TOP, Integer.toString(value)); }
    public Layout border_left(int value) { return handler(Key.BORDER_LEFT, Integer.toString(value)); }
    public Layout border_center(int value) { return handler(Key.BORDER_CENTER, Integer.toString(value)); }
    public Layout border_right(int value) { return handler(Key.BORDER_RIGHT, Integer.toString(value)); }
    public Layout border_bottom(int value) { return handler(Key.BORDER_BOTTOM, Integer.toString(value)); }
    public Layout grid_columns(int value) { return handler(Key.GRID_COLUMNS, Integer.toString(value)); }
    public Layout gap(int value) { return handler(Key.GAP, Integer.toString(value)); }
}
