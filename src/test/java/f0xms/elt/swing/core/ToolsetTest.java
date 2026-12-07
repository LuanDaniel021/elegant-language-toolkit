package f0xms.elt.swing.core;

import static org.junit.Assert.assertEquals;

import java.awt.Color;
import java.awt.Font;

import javax.swing.SwingConstants;

import org.junit.Test;

public class ToolsetTest {

    @Test
    public void parsesSixDigitHexColor() {
        assertEquals(new Color(0x12, 0x34, 0x56), Toolset.getColor("#123456"));
    }

    @Test
    public void expandsThreeDigitHexColor() {
        assertEquals(new Color(0xaa, 0xbb, 0xcc), Toolset.getColor("#abc"));
    }

    @Test
    public void resolvesNamedColorsCaseInsensitively() {
        assertEquals(Color.BLUE, Toolset.getColor("Blue"));
        assertEquals(Color.GRAY, Toolset.getColor("grey"));
    }

    @Test
    public void resolvesFontAndAlignmentConstants() {
        assertEquals(Integer.valueOf(Font.BOLD), Toolset.getSwingConstant(" BOLD "));
        assertEquals(Integer.valueOf(Font.ITALIC | Font.BOLD), Toolset.getFontConstant("italic-bold"));
        assertEquals(Integer.valueOf(SwingConstants.CENTER), Toolset.getSwingConstant("center"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsUnknownColorNames() {
        Toolset.getColor("ultraviolet");
    }
}
