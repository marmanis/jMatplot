package org.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class Quiver3dPlot implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = {0, 1, 2};
        double[] y = {0, 0, 0};
        double[] z = {0, 0, 0};
        double[] u = {0, 0.5, 1};
        double[] v = {1, 1, 1};
        double[] w = {0.5, 0.5, 0.5};
        ax.quiver(x, y, z, u, v, w);
        ax.setTitle("quiver3d");
        return fig;
    }
    public static void main(String[] args) {
        new Quiver3dPlot().create();
    }
}
