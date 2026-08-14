package org.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class VoxelsPlot implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        boolean[][][] filled = new boolean[3][3][3];
        filled[0][0][0] = true;
        filled[1][1][1] = true;
        filled[2][2][2] = true;
        ax.voxels(filled);
        ax.setTitle("voxels(filled)");
        return fig;
    }
    public static void main(String[] args) {
        new VoxelsPlot().create();
    }
}
