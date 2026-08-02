package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.data.DataGenerator;
import javax.swing.*;
import java.awt.Color;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class CustomShaded3DSurfacePlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int n = 30;
        double[][] X = new double[n][n];
        double[][] Y = new double[n][n];
        double[][] Z = new double[n][n];
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                X[i][j] = -3 + 6.0 * i / (n - 1);
                Y[i][j] = -3 + 6.0 * j / (n - 1);
                double r2 = X[i][j]*X[i][j] + Y[i][j]*Y[i][j];
                Z[i][j] = Math.sin(r2) / (1 + r2);
            }
        }
        Surface3D surf = ax.plotSurface(X, Y, Z);
        surf.setColormap(Colormap.plasma());
        ax.setTitle("Custom Hillshading in 3D Surface");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("CustomShaded3DSurfacePlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
