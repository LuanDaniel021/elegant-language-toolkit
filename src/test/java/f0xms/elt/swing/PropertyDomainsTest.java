package f0xms.elt.swing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;

import org.junit.Test;

public class PropertyDomainsTest {

    @Test
    public void contentsDomainChangesLabelText() {
        Element element = Factory.Label("before");

        Contents.to(element).text("after");

        assertEquals("after", ((JLabel) element.getRoot()).getText());
    }

    @Test
    public void stylesDomainChangesFontAndForeground() {
        Element element = Factory.Label("Styled");
        JLabel label = (JLabel) element.getRoot();

        Styles.to(element)
            .font_size(21)
            .foreground("#123456");

        assertEquals(21, label.getFont().getSize());
        assertEquals(new Color(0x12, 0x34, 0x56), label.getForeground());
    }

    @Test
    public void dimensionsDomainChangesPreferredSize() {
        Element element = Factory.Label("Sized");
        Dimension expected = new Dimension(160, 32);

        Dimensions.to(element).preferred_size(expected);

        assertEquals(expected, ((JLabel) element.getRoot()).getPreferredSize());
    }

    @Test
    public void statesDomainChangesEnabledState() {
        Element element = Factory.Button("Disabled");

        States.to(element).enabled(false);

        assertFalse(((javax.swing.JButton) element.getRoot()).isEnabled());
    }

    @Test
    public void fluentDomainsCanBeChained() {
        Element element = Factory.Label("Chain");

        Styles.to(element).font_size(17).font_style("bold");
        States.to(element).visible(true);

        JLabel label = (JLabel) element.getRoot();
        assertEquals(17, label.getFont().getSize());
        assertTrue(label.isVisible());
        assertTrue(label.getFont().isBold());
    }
}
