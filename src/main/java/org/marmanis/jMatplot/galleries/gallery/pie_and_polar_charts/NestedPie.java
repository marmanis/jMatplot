package org.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Pie;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

public class NestedPie implements GalleryExample {

    /**
     * Create and return the Figure for this example.
     * @return the configured Figure ready to render
     */
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes ax = fig.addAxes();

        double[] outerSizes = {92, 77, 39};
        double[] innerSizes = {60, 32, 37, 40, 29, 10};

        Color[] outerColors = {
            new Color(0x31, 0x82, 0xBD),
            new Color(0xE6, 0x55, 0x0D),
            new Color(0x31, 0xA3, 0x54)
        };

        Color[] innerColors = {
            new Color(0x6B, 0xAE, 0xD6), new Color(0x9E, 0xCA, 0xE1),
            new Color(0xFD, 0x8D, 0x3C), new Color(0xFD, 0xAE, 0x6B),
            new Color(0x74, 0xC4, 0x76), new Color(0xA1, 0xD9, 0x9B)
        };

        Pie outer = ax.pie(outerSizes);
        outer.setRadius(1.0);
        outer.setWedgeWidth(0.3);
        outer.setColors(outerColors);

        Pie inner = ax.pie(innerSizes);
        inner.setRadius(0.7);
        inner.setWedgeWidth(0.3);
        inner.setColors(innerColors);

        ax.setTitle("Nested pie charts");

        return fig;
    }
}
