package org.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class FillBetween3d implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = new double[50];
        double[] y = new double[50];
        double[] z1 = new double[50];
        double[] z2 = new double[50];
        for(int i=0; i<50; i++) {
            x[i] = i * 0.2;
            y[i] = Math.sin(x[i]);
            z1[i] = 1.0;
            z2[i] = 1.0 + Math.cos(x[i]);
        }
        for (int i = 0; i < 50; i++) {
            ax.plot3D(new double[]{x[i], x[i]}, new double[]{y[i], y[i]}, new double[]{z1[i], z2[i]}, "y-");
        }
        ax.setTitle("fill_between-3d");
        return fig;
    }
    public static void main(String[] args) {
        new FillBetween3d().create();
    }
}
