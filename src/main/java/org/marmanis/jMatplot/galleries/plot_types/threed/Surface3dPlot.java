package org.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Colormap;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Surface3D;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

public class Surface3dPlot implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int n = 20;
        double[][] X = new double[n][n];
        double[][] Y = new double[n][n];
        double[][] Z = new double[n][n];
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                X[i][j] = -2 + 4.0 * i / (n - 1);
                Y[i][j] = -2 + 4.0 * j / (n - 1);
                Z[i][j] = Math.sin(Math.sqrt(X[i][j]*X[i][j] + Y[i][j]*Y[i][j]));
            }
        }
        Surface3D surf = ax.plotSurface(X, Y, Z);
        surf.setColormap(Colormap.viridis());
        ax.setTitle("plot_surface(X, Y, Z)");
        return fig;
    }
    public static void main(String[] args) {
        new Surface3dPlot().create();
    }
}
