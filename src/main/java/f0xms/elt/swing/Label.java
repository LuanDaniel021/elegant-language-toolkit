package f0xms.elt.swing;

import javax.swing.JLabel;

final class Label extends Prototype<JLabel> {

	public Label() {
		put(Content.TEXT,     Toolset::jLabelSetText);
		put(Content.SRC,      Toolset::jLabelSetIcon);
		put(Style.FONT_NAME,  Toolset::jLabelSetFontName);
		put(Style.FONT_SIZE,  Toolset::jLabelSetFontSize);
		put(Style.FONT_STYLE, Toolset::jLabelSetFontStyle);
		put(Style.FONT_COLOR, Toolset::jLabelSetFontColor);
	}

}
