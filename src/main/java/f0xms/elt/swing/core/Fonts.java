package f0xms.elt.swing.core;

import java.awt.Font;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JComponent;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;

/**
 * Resolves and updates component fonts using the defaults of the active
 * Swing look and feel.
 */
public final class Fonts {

    private static final Map<String, String> DEFAULT_FONT_KEYS = new HashMap<>();

    static {
        DEFAULT_FONT_KEYS.put("ButtonUI", "Button.font");
        DEFAULT_FONT_KEYS.put("ToggleButtonUI", "ToggleButton.font");
        DEFAULT_FONT_KEYS.put("CheckBoxUI", "CheckBox.font");
        DEFAULT_FONT_KEYS.put("RadioButtonUI", "RadioButton.font");
        DEFAULT_FONT_KEYS.put("LabelUI", "Label.font");
        DEFAULT_FONT_KEYS.put("ComboBoxUI", "ComboBox.font");
        DEFAULT_FONT_KEYS.put("ProgressBarUI", "ProgressBar.font");
        DEFAULT_FONT_KEYS.put("SliderUI", "Slider.font");
        DEFAULT_FONT_KEYS.put("SpinnerUI", "Spinner.font");
        DEFAULT_FONT_KEYS.put("TextFieldUI", "TextField.font");
        DEFAULT_FONT_KEYS.put("PasswordFieldUI", "PasswordField.font");
        DEFAULT_FONT_KEYS.put("TextAreaUI", "TextArea.font");
        DEFAULT_FONT_KEYS.put("TextPaneUI", "TextPane.font");
        DEFAULT_FONT_KEYS.put("EditorPaneUI", "EditorPane.font");
        DEFAULT_FONT_KEYS.put("PanelUI", "Panel.font");
        DEFAULT_FONT_KEYS.put("MenuUI", "Menu.font");
        DEFAULT_FONT_KEYS.put("MenuItemUI", "MenuItem.font");
        DEFAULT_FONT_KEYS.put("CheckBoxMenuItemUI", "CheckBoxMenuItem.font");
        DEFAULT_FONT_KEYS.put("RadioButtonMenuItemUI", "RadioButtonMenuItem.font");
        DEFAULT_FONT_KEYS.put("PopupMenuUI", "PopupMenu.font");
    }

    private Fonts() {
    }

    /**
     * Returns the font supplied by Swing for the component's UI delegate.
     */
    public static Font getDefault(JComponent component) {
        String key = DEFAULT_FONT_KEYS.get(component.getUIClassID());
        Font font = key == null ? null : UIManager.getLookAndFeelDefaults().getFont(key);

        if (font == null) {
            font = UIManager.getFont("Label.font");
        }

        if (font == null) {
            font = new FontUIResource("Dialog", Font.PLAIN, 12);
        }

        return font;
    }

    /**
     * Returns the current font, falling back to the Swing look-and-feel font.
     */
    public static Font get(JComponent component) {
        Font font = component.getFont();
        return font == null ? getDefault(component) : font;
    }

    public static void setFont(JComponent component, Object value) {
        component.setFont(value == null ? getDefault(component) : (Font) value);
    }

    public static void setName(JComponent component, String value) {
        Font current = get(component);
        Font defaults = getDefault(component);
        String name = value == null ? defaults.getName() : value;
        component.setFont(new Font(name, current.getStyle(), current.getSize()));
    }

    public static void setSize(JComponent component, Float value) {
        Font current = get(component);
        float size = value == null ? getDefault(component).getSize2D() : value;
        component.setFont(current.deriveFont(size));
    }

    public static void setStyle(JComponent component, Integer value) {
        Font current = get(component);
        int style = value == null ? getDefault(component).getStyle() : value;
        component.setFont(current.deriveFont(style));
    }

    public static void setWeight(JComponent component, Float value) {
        Font current = get(component);
        Font defaults = getDefault(component);
        Float weight = value == null
                ? (Float) defaults.getAttributes().get(TextAttribute.WEIGHT)
                : value;

        Map<TextAttribute, Object> attributes = new HashMap<>(current.getAttributes());
        attributes.put(TextAttribute.WEIGHT, weight);
        component.setFont(current.deriveFont(attributes));
    }
}
