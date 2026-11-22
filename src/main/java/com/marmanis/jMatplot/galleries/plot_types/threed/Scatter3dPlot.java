package com.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.data.DataGenerator;
import com.marmanis.jMatplot.galleries.GalleryExample;
import com.marmanis.jMatplot.style.StyleSheet;

public class Scatter3dPlot implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = DataGenerator.normalRandom(42L, 0.0, 1.0, 50);
        double[] y = DataGenerator.normalRandom(43L, 0.0, 1.0, 50);
        double[] z = DataGenerator.normalRandom(44L, 0.0, 1.0, 50);
        ax.scatter3D(x, y, z);
        ax.setTitle("scatter3d");
        return fig;
    }
    public static void main(String[] args) {
        new Scatter3dPlot().create();
    }
}
