package org.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class Plot3dSimple implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int n = 100;
        double[] x = new double[n];
        double[] y = new double[n];
        double[] z = new double[n];
        for(int i=0; i<n; i++) {
            double t = i * 0.1;
            x[i] = Math.sin(t);
            y[i] = Math.cos(t);
            z[i] = t;
        }
        ax.plot3D(x, y, z);
        ax.setTitle("plot(xs, ys, zs)");
        return fig;
    }
    public static void main(String[] args) {
        new Plot3dSimple().create();
    }
}
