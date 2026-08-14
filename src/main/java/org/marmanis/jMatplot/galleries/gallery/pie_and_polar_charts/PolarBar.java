package org.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PolarAxes;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;
import java.util.Random;

public class PolarBar implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 20;
        double[] theta = new double[n];
        double[] radii = new double[n];
        Color[] colors = new Color[n];

        Random rng = new Random(42);
        for (int i = 0; i < n; i++) {
            theta[i] = (i / (double) n) * 2.0 * Math.PI;
            radii[i] = 2.0 + rng.nextDouble() * 8.0;
            float hue = (float) (radii[i] / 10.0);
            colors[i] = Color.getHSBColor(hue, 0.7f, 0.9f);
        }

        double width = (2.0 * Math.PI / n) * 0.8;
        ax.bar(theta, radii, width, 0.0, colors, 0.6f);
        ax.setRMax(10.0);
        ax.setRTicks(new double[]{2.0, 4.0, 6.0, 8.0, 10.0});
        ax.setTitle("Bar chart on polar axis");
        return fig;
    }
}
