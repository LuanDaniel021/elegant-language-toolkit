package f0xms.elt.swing;

public class Content extends Domain {

    public static final Key[] KEYS = {
        Key.ROOT, Key.VALUE, Key.TEXT, Key.SRC, Key.PLACEHOLDER,
        Key.CHILD, Key.CHILDREN, Key.SELECTED, Key.ITEMS,
        Key.MINIMUM, Key.MAXIMUM
    };

    private Content(Element element) { super(element); }

    public static Content to(Element element) { return new Content(element); }

    public Content src(String value) { return handler(Key.SRC, value); }
    public Content text(String value) { return handler(Key.TEXT, value); }
    public Content placeholder(String value) { return handler(Key.PLACEHOLDER, value); }
}
