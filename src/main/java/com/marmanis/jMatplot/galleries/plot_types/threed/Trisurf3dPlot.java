package com.marmanis.jMatplot.galleries.plot_types.threed;

import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.galleries.GalleryExample;
import com.marmanis.jMatplot.style.StyleSheet;

public class Trisurf3dPlot implements GalleryExample {
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);
        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int n = 15;
        double[][] X = new double[n][n];
        double[][] Y = new double[n][n];
        double[][] Z = new double[n][n];
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                X[i][j] = i;
                Y[i][j] = j;
                Z[i][j] = Math.sin(i * 0.5) * Math.cos(j * 0.5);
            }
        }
        Surface3D surf = ax.plotSurface(X, Y, Z);
        surf.setColormap(Colormap.plasma());
        ax.setTitle("plot_trisurf(X, Y, Z)");
        return fig;
    }
    public static void main(String[] args) {
        new Trisurf3dPlot().create();
    }
}
