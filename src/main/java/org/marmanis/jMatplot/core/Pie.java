package org.marmanis.jMatplot.core;

import org.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;

/**
 * A pie chart artist — renders wedges of a circle corresponding to value proportions.
 */
public class Pie extends Artist {
    private double[] values;
    private double[] explode;
    private String[] labels;
    private Color[] colors;
    private String autopct;
    private boolean shadow;
    private double startAngle;
    private double pctdistance = 0.6;
    private double labeldistance = 1.1;
    private double wedgeWidth = 1.0; // absolute radial width
    private double radius = 1.0;
    private Color borderColor = Color.WHITE;

    private String labelFontName = "SansSerif";
    private int labelFontSize = 11;
    private Color labelFontColor = Color.BLACK;
    private double labelPadding = 10.0;

    private String pctFontName = "SansSerif";
    private int pctFontSize = 10;
    private Color pctFontColor = null;

    private static final Color[] DEFAULT_COLORS = {
        new Color(0x1F77B4), new Color(0xFF7F0E), new Color(0x2CA02C),
        new Color(0xD62728), new Color(0x9467BD), new Color(0x8C564B),
        new Color(0xE377C2), new Color(0x7F7F7F), new Color(0xBCBD22),
        new Color(0x17BECF)
    };

    public Pie(double[] values) {
        this.values = values;
        this.colors = new Color[values.length];
        for (int i = 0; i < values.length; i++) {
            this.colors[i] = DEFAULT_COLORS[i % DEFAULT_COLORS.length];
        }
    }

    public void setExplode(double[] explode) { this.explode = explode; }
    public void setLabels(String[] labels) { this.labels = labels; }
    public void setColors(Color[] colors) { this.colors = colors; }
    public void setAutopct(String autopct) { this.autopct = autopct; }
    public void setShadow(boolean shadow) { this.shadow = shadow; }
    public void setStartAngle(double startAngle) { this.startAngle = startAngle; }
    public void setPctdistance(double pctdistance) { this.pctdistance = pctdistance; }
    public void setLabeldistance(double labeldistance) { this.labeldistance = labeldistance; }
    public void setWedgeWidth(double wedgeWidth) { this.wedgeWidth = wedgeWidth; }
    public void setRadius(double radius) { this.radius = radius; }
    public void setBorderColor(Color borderColor) { this.borderColor = borderColor; }

    public String getLabelFontName() { return labelFontName; }
    public void setLabelFontName(String labelFontName) { this.labelFontName = labelFontName; }

    public int getLabelFontSize() { return labelFontSize; }
    public void setLabelFontSize(int labelFontSize) { this.labelFontSize = labelFontSize; }

    public Color getLabelFontColor() { return labelFontColor; }
    public void setLabelFontColor(Color labelFontColor) { this.labelFontColor = labelFontColor; }

    public double getLabelPadding() { return labelPadding; }
    public void setLabelPadding(double labelPadding) {
        this.labelPadding = labelPadding;
        this.labeldistance = 1.0 + (labelPadding / 100.0);
    }

    public String getPctFontName() { return pctFontName; }
    public void setPctFontName(String pctFontName) { this.pctFontName = pctFontName; }

    public int getPctFontSize() { return pctFontSize; }
    public void setPctFontSize(int pctFontSize) { this.pctFontSize = pctFontSize; }

    public Color getPctFontColor() { return pctFontColor; }
    public void setPctFontColor(Color pctFontColor) { this.pctFontColor = pctFontColor; }

    @Override
    public void draw(Backend backend) {
        if (values == null || values.length == 0) return;

        double total = 0;
        for (double v : values) {
            total += v;
        }
        if (total == 0) return;

        double currentAngle = startAngle;

        // 1. Draw shadows first (if enabled)
        if (shadow) {
            currentAngle = startAngle;
            for (int i = 0; i < values.length; i++) {
                double extent = (values[i] / total) * 360.0;
                double midAngle = currentAngle + extent / 2.0;

                double exp = (explode != null && i < explode.length) ? explode[i] : 0.0;
                double shiftX = exp * Math.cos(Math.toRadians(midAngle)) + 0.03 * radius;
                double shiftY = exp * Math.sin(Math.toRadians(midAngle)) - 0.03 * radius;

                Path2D.Double path = createWedgePath(shiftX, shiftY, radius, wedgeWidth, currentAngle, extent);
                backend.drawPath(path, null, new Color(0, 0, 0, 45), 0f);

                currentAngle += extent;
            }
        }

        // 2. Draw main wedges
        currentAngle = startAngle;
        for (int i = 0; i < values.length; i++) {
            double extent = (values[i] / total) * 360.0;
            double midAngle = currentAngle + extent / 2.0;

            double exp = (explode != null && i < explode.length) ? explode[i] : 0.0;
            double cx = exp * Math.cos(Math.toRadians(midAngle));
            double cy = exp * Math.sin(Math.toRadians(midAngle));

            Color color = colors[i % colors.length];
            Path2D.Double path = createWedgePath(cx, cy, radius, wedgeWidth, currentAngle, extent);
            backend.drawPath(path, borderColor, color, 1.5f);

            // Draw Category Label
            if (labels != null && i < labels.length && labels[i] != null && !labels[i].isEmpty()) {
                double lx = cx + labeldistance * radius * Math.cos(Math.toRadians(midAngle));
                double ly = cy + labeldistance * radius * Math.sin(Math.toRadians(midAngle));
                double sx = backend.transformX(lx);
                double sy = backend.transformY(ly);
                Color cColor = (labelFontColor != null) ? labelFontColor : Color.BLACK;
                double tw = backend.measureTextWidth(labels[i], labelFontName, labelFontSize);
                backend.drawScreenText(labels[i], sx - tw / 2.0, sy + 4, cColor, labelFontName, labelFontSize);
            }

            // Draw Percentage Label
            if (autopct != null && !autopct.isEmpty()) {
                double pct = (values[i] / total) * 100.0;
                String pctText = String.format(autopct, pct);

                double pr = (wedgeWidth < radius) ? (radius - wedgeWidth / 2.0) : (pctdistance * radius);
                double px = cx + pr * Math.cos(Math.toRadians(midAngle));
                double py = cy + pr * Math.sin(Math.toRadians(midAngle));
                double sx = backend.transformX(px);
                double sy = backend.transformY(py);

                Color textCol = pctFontColor;
                if (textCol == null) {
                    double luminance = (0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue());
                    textCol = (luminance < 140) ? Color.WHITE : Color.BLACK;
                }
                double tw = backend.measureTextWidth(pctText, pctFontName, pctFontSize);
                backend.drawScreenText(pctText, sx - tw / 2.0, sy + 4, textCol, pctFontName, pctFontSize);
            }

            currentAngle += extent;
        }
    }

    private Path2D.Double createWedgePath(double cx, double cy, double r_out, double w_width, double start, double extent) {
        Path2D.Double path = new Path2D.Double();
        double r_in = Math.max(0.0, r_out - w_width);

        int steps = Math.max(16, (int) (Math.abs(extent) / 2.0));

        // Outer arc (from start to start + extent)
        for (int i = 0; i <= steps; i++) {
            double a = Math.toRadians(start + (extent * i) / steps);
            double x = cx + r_out * Math.cos(a);
            double y = cy + r_out * Math.sin(a);
            if (i == 0) {
                path.moveTo(x, y);
            } else {
                path.lineTo(x, y);
            }
        }

        // Inner arc or center point
        if (r_in <= 0.001) {
            path.lineTo(cx, cy);
        } else {
            for (int i = steps; i >= 0; i--) {
                double a = Math.toRadians(start + (extent * i) / steps);
                double x = cx + r_in * Math.cos(a);
                double y = cy + r_in * Math.sin(a);
                path.lineTo(x, y);
            }
        }

        path.closePath();
        return path;
    }
}
