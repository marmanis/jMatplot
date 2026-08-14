package org.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class Stem3dPlot implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {1, 1, 1, 1, 1};
        double[] z = {1, 3, 2, 4, 1};
        ax.stem(x, y, z);
        ax.setTitle("stem3d");
        return fig;
    }
    public static void main(String[] args) {
        new Stem3dPlot().create();
    }
}
