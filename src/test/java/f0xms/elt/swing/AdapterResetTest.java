package f0xms.elt.swing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import org.junit.Test;

import f0xms.elt.swing.core.Constants;
import f0xms.elt.swing.core.Fonts;
import f0xms.elt.swing.core.SwingStyles;

public class AdapterResetTest {

    @Test
    public void nullTextClearsTextComponents() {
        Element label = Factory.Label("Text");
        Element button = Factory.Button("Text");
        Element field = Factory.TextField("Text");

        label.set(Constants.CONTENT_TEXT, null);
        button.set(Constants.CONTENT_TEXT, null);
        field.set(Constants.CONTENT_TEXT, null);

        assertEquals("", ((JLabel) label.getRoot()).getText());
        assertEquals("", ((JButton) button.getRoot()).getText());
        assertEquals("", ((JTextField) field.getRoot()).getText());
    }

    @Test
    public void nullStyleRestoresInheritedSwingValues() {
        Element element = Factory.Label("Styled");
        JLabel label = (JLabel) element.getRoot();

        label.setForeground(Color.RED);
        label.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        element.set(Constants.STYLE_FOREGROUND, null);
        element.set(Constants.STYLE_BORDER, null);

        assertEquals(SwingStyles.getDefaultForeground(label), label.getForeground());
        assertEquals(SwingStyles.getDefaultBorder(label), label.getBorder());

        label.setBackground(Color.RED);
        element.set(Constants.STYLE_BACKGROUND, null);
        assertEquals(SwingStyles.getDefaultBackground(label), label.getBackground());
    }

    @Test
    public void nullStateRestoresDefaultBooleanValues() {
        Element element = Factory.Button("Enabled");
        JButton button = (JButton) element.getRoot();

        button.setEnabled(false);
        button.setFocusable(false);
        element.set(Constants.STATE_ENABLED, null);
        element.set(Constants.STATE_FOCUSABLE, null);

        assertTrue(button.isEnabled());
        assertTrue(button.isFocusable());
    }

    @Test
    public void nullAlignmentRestoresComponentDefault() {
        Element label = Factory.Label("Aligned");
        JLabel rendered = (JLabel) label.getRoot();

        rendered.setHorizontalAlignment(SwingConstants.RIGHT);
        label.set(Constants.STYLE_TEXT_ALIGNMENT, null);

        assertEquals(SwingConstants.CENTER, rendered.getHorizontalAlignment());
    }

    @Test
    public void nullItemsClearsComboBox() {
        Element element = Factory.ComboBox("A", "B");
        JComboBox<?> combo = (JComboBox<?>) element.getRoot();

        element.set(Constants.CONTENT_ITEMS, null);

        assertEquals(0, combo.getItemCount());
        assertNull(combo.getSelectedItem());
    }

    @Test
    public void nullNumericValuesRestoreRangeDefaults() {
        Element element = Factory.ProgressBar(0, 200);
        JProgressBar bar = (JProgressBar) element.getRoot();

        element.set(Constants.CONTENT_MINIMUM, null);
        element.set(Constants.CONTENT_MAXIMUM, null);
        element.set(Constants.CONTENT_VALUE, null);

        assertEquals(0, bar.getMinimum());
        assertEquals(100, bar.getMaximum());
        assertEquals(0, bar.getValue());
    }

    @Test
    public void nullPreferredSizeClearsExplicitSize() {
        Element element = Factory.Label("Size");
        JLabel label = (JLabel) element.getRoot();

        element.set(Constants.DIMENSION_PREFERRED_SIZE, new Dimension(100, 40));
        element.set(Constants.DIMENSION_PREFERRED_SIZE, null);

        assertFalse(label.isPreferredSizeSet());
    }
    @Test
    public void nullFontPropertiesRestoreSwingThemeDefaults() {
        Element element = Factory.Label("Font");
        JLabel label = (JLabel) element.getRoot();
        Font defaults = Fonts.getDefault(label);

        element.set(Constants.STYLE_FONT_SIZE, 24f);
        assertEquals(24f, label.getFont().getSize2D(), 0f);
        element.set(Constants.STYLE_FONT_SIZE, null);
        assertEquals(defaults.getSize2D(), label.getFont().getSize2D(), 0f);

        element.set(Constants.STYLE_FONT_NAME, "Monospaced");
        assertEquals("Monospaced", label.getFont().getName());
        element.set(Constants.STYLE_FONT_NAME, null);
        assertEquals(defaults.getName(), label.getFont().getName());

        element.set(Constants.STYLE_FONT_STYLE, Font.BOLD);
        assertEquals(Font.BOLD, label.getFont().getStyle());
        element.set(Constants.STYLE_FONT_STYLE, null);
        assertEquals(defaults.getStyle(), label.getFont().getStyle());

        element.set(Constants.STYLE_FONT, null);
        assertNotNull(label.getFont());
        assertEquals(defaults, label.getFont());
    }

    @Test
    public void fontPropertiesCanBeAppliedAfterNullFont() {
        Element element = Factory.Label("Font");
        JLabel label = (JLabel) element.getRoot();

        element.set(Constants.STYLE_FONT, null);
        element.set(Constants.STYLE_FONT_SIZE, 19f);

        assertNotNull(label.getFont());
        assertEquals(19f, label.getFont().getSize2D(), 0f);
    }
}

