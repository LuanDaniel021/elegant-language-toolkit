package f0xms.elt.swing;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.AbstractButton;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

final class Toolset {

    private static final Map<Prototype<?>, Supplier<JComponent>> COMPONENTS =
            new HashMap<Prototype<?>, Supplier<JComponent>>();

    private Toolset() {
    }

    static <T extends JComponent> void registerComponentStyles(Prototype<T> prototype) {
        prototype.put(Style.FONT_NAME,
                (component, value) -> jComponentSetFontName(component, asString(value)));
        prototype.put(Style.FONT_SIZE,
                (component, value) -> jComponentSetFontSize(component, asString(value)));
        prototype.put(Style.FONT_STYLE,
                (component, value) -> jComponentSetFontStyle(component, asString(value)));
        prototype.put(Style.FONT_COLOR,
                (component, value) -> jComponentSetFontColor(component, asString(value)));
        prototype.put(Style.FOREGROUND,
                (component, value) -> jComponentSetFontColor(component, asString(value)));
        prototype.put(Style.BACKGROUND,
                (component, value) -> backgroundColor(component, value));
        prototype.put(Style.PADDING,
                (component, value) -> padding(component, value));
        prototype.put(Style.TEXT_ALIGN,
                (component, value) -> textAlign(component, asString(value)));
    }

    private static String asString(Object value) {
        return value == null ? null : value.toString();
    }

    private static void registerComponents() {
        if (!COMPONENTS.isEmpty()) {
            return;
        }

        COMPONENTS.put(Factory.PANEL, JPanel::new);
        COMPONENTS.put(Factory.LABEL, JLabel::new);
        COMPONENTS.put(Factory.BUTTON, JButton::new);
        COMPONENTS.put(Factory.INPUT, Input.PlaceholderField::new);
        COMPONENTS.put(Factory.PASSWORD, javax.swing.JPasswordField::new);
        COMPONENTS.put(Factory.TEXT_AREA, JTextArea::new);
        COMPONENTS.put(Factory.CHECK_BOX, JCheckBox::new);
        COMPONENTS.put(Factory.RADIO_BUTTON, JRadioButton::new);
        COMPONENTS.put(Factory.COMBO_BOX, JComboBox::new);
        COMPONENTS.put(Factory.SLIDER, JSlider::new);
        COMPONENTS.put(Factory.PROGRESS_BAR, JProgressBar::new);
        COMPONENTS.put(Factory.SPINNER, Spinner::make);
    }

    @SuppressWarnings("unchecked")
    static <T> T make(Element element) {
        if (element == null) {
            throw new IllegalArgumentException("Cannot render a null element.");
        }

        Target target = element.getTarget();
        Prototype<?> prototype = element.getPrototype();

        if (prototype == Factory.FRAME) {
            JFrame frame = new JFrame();
            target.set(frame);
            return (T) frame;
        }

        registerComponents();
        Supplier<JComponent> supplier = COMPONENTS.get(prototype);
        if (supplier == null) {
            throw new IllegalArgumentException(
                    "No Swing renderer registered for prototype: " + prototype.getClass().getSimpleName());
        }

        JComponent component = supplier.get();
        target.set(component);
        return (T) component;
    }

    static void jButtonSetText(JButton button, String text) {
        if (text != null) {
            button.setText(text);
        }
    }

    static void jLabelSetText(JLabel label, String text) {
        if (text != null) {
            label.setText(text);
        }
    }

    static void jTextFieldSetText(JTextField field, String text) {
        if (text != null) {
            field.setText(text);
        }
    }

    static void jPasswordFieldSetText(JPasswordField field, String text) {
        if (text != null) {
            field.setText(text);
        }
    }

    static void jLabelSetIcon(JLabel label, ImageIcon icon) {
        label.setIcon(icon);
    }

    static void jLabelSetIcon(JLabel label, String path) {
        if (path != null) {
            label.setIcon(new ImageIcon(path));
        }
    }

    static void jFrameSetRoot(JFrame frame, Container component) {
        if (component != null) {
            frame.setContentPane(component);
        }
    }

    static void jPanelAddAll(JPanel panel, List<Element> elements) {
        if (elements == null) {
            return;
        }

        for (Element element : elements) {
            if (element == null) {
                throw new IllegalArgumentException("Panel children cannot contain null elements.");
            }

            Object component = element.getTarget().getRoot();
            if (!(component instanceof Component)) {
                throw new IllegalStateException("Child element has not been rendered.");
            }
            panel.add((Component) component);
        }
    }

    static void backgroundColor(Object component, Object value) {
        if (value == null) {
            return;
        }
        JComponent target = (JComponent) component;
        target.setBackground(parseColor(value.toString()));
        target.setOpaque(true);
    }

    static void padding(JComponent component, Object value) {
        if (value == null) {
            return;
        }
        jComponentSetBorder(component, value.toString());
    }

    static void jComponentSetBorder(JComponent component, String value) {
        jComponentSetBorder(component, Integer.parseInt(value));
    }

    static void jComponentSetBorder(JComponent component, int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Padding cannot be negative.");
        }
        component.setBorder(new EmptyBorder(value, value, value, value));
    }

    static void jComponentSetFont(JComponent component, Font font) {
        if (font != null) {
            component.setFont(font);
        }
    }

    static void jComponentSetFontSize(JComponent component, String value) {
        if (value != null) {
            jComponentSetFontSize(component, Float.parseFloat(value));
        }
    }

    static void jComponentSetFontSize(JComponent component, float size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Font size must be positive.");
        }
        jComponentSetFont(component, component.getFont().deriveFont(size));
    }

    static void jComponentSetFontName(JComponent component, String value) {
        if (value == null) {
            return;
        }
        Font current = component.getFont();
        component.setFont(new Font(value, current.getStyle(), current.getSize()));
    }

    static void jComponentSetFontStyle(JComponent component, String value) {
        if (value == null) {
            return;
        }

        String style = value.toLowerCase();
        int flags = Font.PLAIN;
        if (style.contains("bold")) {
            flags |= Font.BOLD;
        }
        if (style.contains("italic")) {
            flags |= Font.ITALIC;
        }
        jComponentSetFont(component, component.getFont().deriveFont(flags));
    }

    static void jComponentSetFontColor(JComponent component, String value) {
        if (value != null) {
            component.setForeground(parseColor(value));
        }
    }

    private static void textAlign(JComponent component, String value) {
        if (value == null) {
            return;
        }

        String align = value.toLowerCase();
        int horizontal;
        if ("left".equals(align)) {
            horizontal = SwingConstants.LEFT;
        } else if ("center".equals(align)) {
            horizontal = SwingConstants.CENTER;
        } else if ("right".equals(align)) {
            horizontal = SwingConstants.RIGHT;
        } else {
            throw new IllegalArgumentException("Unsupported text alignment: " + value);
        }

        if (component instanceof JLabel) {
            ((JLabel) component).setHorizontalAlignment(horizontal);
        } else if (component instanceof AbstractButton) {
            ((AbstractButton) component).setHorizontalAlignment(horizontal);
        } else if (component instanceof JTextField) {
            ((JTextField) component).setHorizontalAlignment(horizontal);
        } else {
            throw new IllegalArgumentException("Text alignment is not supported by this component.");
        }
    }

    static Color parseColor(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Color cannot be null.");
        }

        String color = value.trim();
        if (color.matches("#[0-9a-fA-F]{3}")) {
            String red = color.substring(1, 2);
            String green = color.substring(2, 3);
            String blue = color.substring(3, 4);
            color = "#" + red + red + green + green + blue + blue;
        }

        if (color.matches("#[0-9a-fA-F]{6}")) {
            return Color.decode(color);
        }

        switch (color.toLowerCase()) {
            case "black": return Color.BLACK;
            case "white": return Color.WHITE;
            case "red": return Color.RED;
            case "green": return Color.GREEN;
            case "blue": return Color.BLUE;
            case "gray":
            case "grey": return Color.GRAY;
            case "yellow": return Color.YELLOW;
            case "orange": return Color.ORANGE;
            case "cyan": return Color.CYAN;
            case "magenta": return Color.MAGENTA;
            default: throw new IllegalArgumentException("Unsupported color: " + color);
        }
    }
}
