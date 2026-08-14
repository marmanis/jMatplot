package org.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PolarAxes;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class PolarDemo implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 200;
        double[] r = DataGenerator.linspace(0.0, 2.0, n);
        double[] theta = new double[n];
        for (int i = 0; i < n; i++) {
            theta[i] = 2.0 * Math.PI * r[i];
        }

        ax.plot(theta, r, "b-");
        ax.setRMax(2.0);
        ax.setRTicks(new double[]{0.5, 1.0, 1.5, 2.0});
        ax.setRLabelPosition(-22.5);
        ax.setTitle("Polar chart");
        return fig;
    }
}
