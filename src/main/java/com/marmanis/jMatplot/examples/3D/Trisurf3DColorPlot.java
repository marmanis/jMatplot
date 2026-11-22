package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.data.DataGenerator;
import javax.swing.*;
import java.awt.Color;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Trisurf3DColorPlot {

    public static Figure create() {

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
                Z[i][j] = (i * i + j * j) * 0.01;
            }
        }
        Surface3D surf = ax.plotSurface(X, Y, Z);
        surf.setColormap(Colormap.viridis());
        ax.setTitle("More Triangular 3D Surfaces");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Trisurf3DColorPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
