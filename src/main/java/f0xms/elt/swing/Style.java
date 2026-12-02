package f0xms.elt.swing;

public class Style extends Domain {

    public static final Key[] KEYS = {
        Key.TEXT_ALIGN, Key.FONT_NAME, Key.FONT_SIZE, Key.FONT_COLOR,
        Key.FONT_STYLE, Key.FOREGROUND, Key.BACKGROUND, Key.PADDING, Key.BORDER
    };

    public Style(Element element) { super(element); }

    public static Style to(Element element) { return new Style(element); }

    public Style font_size(int value) { return handler(Key.FONT_SIZE, Integer.toString(value)); }
    public Style text_color(String value) { return handler(Key.FONT_COLOR, value); }
    public Style font_style(String value) { return handler(Key.FONT_STYLE, value); }
    public Style font_bold(boolean value) { return font_style(value ? "bold" : ""); }
    public Style font_bold() { return font_bold(true); }
    public Style background_color(String value) { return handler(Key.BACKGROUND, value); }
    public Style padding(int value) { return handler(Key.PADDING, Integer.toString(value)); }
    public Style foreground(String value) { return handler(Key.FOREGROUND, value); }
    public Style font_name(String value) { return handler(Key.FONT_NAME, value); }
    public Style border(String value) { return handler(Key.BORDER, value); }
    public Style text_align(String value) { return handler(Key.TEXT_ALIGN, value); }
}
