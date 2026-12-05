
package f0xms.elt.swing.core.utils;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.border.Border;

public class Appearance {

	private Color foreground;

	private Color background;

	private Font font;

	private Border border;

	private Cursor cursor;

	private String fontName;

	private Float fontWeight;

	private Integer textAlignment;

	private Float fontSize;

	private Integer fontStyle;

	public Color getForeground() {
		return foreground;
	}

	public void setForeground(Color foreground) {
		this.foreground = foreground;
	}

	public Color getBackground() {
		return background;
	}

	public void setBackground(Color background) {
		this.background = background;
	}

	public Font getFont() {
		return font;
	}

	public void setFont(Font font) {
		this.font = font;
	}

	public Border getBorder() {
		return border;
	}

	public void setBorder(Border border) {
		this.border = border;
	}

	public Cursor getCursor() {
		return cursor;
	}

	public void setCursor(Cursor cursor) {
		this.cursor = cursor;
	}

	public Integer getTextAlignment() {
		return textAlignment;
	}

	public void setTextAlignment(Integer textAlignment) {
		this.textAlignment = textAlignment;
	}

	public String getFontName() {
		return fontName;
	}

	public void setFontName(String fontName) {
		this.fontName = fontName;
	}

	public Float getFontWeight() {
		return fontWeight;
	}

	public void setFontWeight(Float fontWeight) {
		this.fontWeight = fontWeight;
	}

	public Float getFontSize() {
		return fontSize;
	}

	public void setFontSize(Float fontSize) {
		this.fontSize = fontSize;
	}

	public Integer getFontStyle() {
		return fontStyle;
	}

	public void setFontStyle(Integer fontStyle) {
		this.fontStyle = fontStyle;
	}

}
