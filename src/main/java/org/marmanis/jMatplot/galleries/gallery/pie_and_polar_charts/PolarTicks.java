package org.marmanis.jMatplot.galleries.gallery.pie_and_polar_charts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PolarAxes;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class PolarTicks implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 100;
        double[] r = new double[n];
        double[] theta = new double[n];
        for (int i = 0; i < n; i++) {
            r[i] = i * 0.03;
            theta[i] = i * 0.1;
        }

        ax.plot(theta, r, "g-");
        ax.setRMax(3.0);
        ax.setRTicks(new double[]{0.5, 1.2, 2.0, 3.0});
        ax.setRLabelPosition(45.0);
        ax.setTitle("Label labeling method on a polar axis");
        return fig;
    }
}
