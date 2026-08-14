package org.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

public class PieFeatures implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes ax = fig.addAxes();

        double[] sizes = {15, 30, 45, 10};
        String[] labels = {"Frogs", "Hogs", "Dogs", "Logs"};
        double[] explode = {0, 0.1, 0, 0};
        Color[] colors = {
            new Color(0xff, 0x99, 0x99),
            new Color(0x66, 0xb3, 0xff),
            new Color(0x99, 0xff, 0x99),
            new Color(0xff, 0xcc, 0x99)
        };

        ax.pie(sizes, explode, labels, colors, "%1.1f%%", true, 90);
        ax.setTitle("Pie charts");
        return fig;
    }
}
