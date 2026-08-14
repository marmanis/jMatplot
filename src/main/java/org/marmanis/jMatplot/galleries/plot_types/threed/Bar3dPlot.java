package org.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class Bar3dPlot implements GalleryExample {

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {1, 2, 3, 4, 5};
        double[] z = {0, 0, 0, 0, 0};
        double[] dx = {0.5, 0.5, 0.5, 0.5, 0.5};
        double[] dy = {0.5, 0.5, 0.5, 0.5, 0.5};
        double[] dz = {1, 2, 3, 2, 1};
        ax.bar3D(x, y, z, dx, dy, dz);
        ax.setTitle("bar3d(x, y, z, dx, dy, dz)");
        return fig;
    }
	
    public static void main(String[] args) {
        new Bar3dPlot().create();
    }
}
