package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.data.DataGenerator;
import javax.swing.*;
import java.awt.Color;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Surface3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int n = 30;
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
        ax.setTitle("3D Surface (Colormap)");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Surface3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
