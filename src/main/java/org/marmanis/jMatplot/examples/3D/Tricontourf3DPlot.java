package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.Surface3D;

import javax.swing.*;
import java.awt.Color;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Tricontourf3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        for (int r = 1; r <= 3; r++) {
            double[][] X = new double[2][20];
            double[][] Y = new double[2][20];
            double[][] Z = new double[2][20];
            for (int j = 0; j < 20; j++) {
                double theta = j * 2.0 * Math.PI / 19.0;
                X[0][j] = (r-0.2) * Math.cos(theta);
                Y[0][j] = (r-0.2) * Math.sin(theta);
                Z[0][j] = r * 0.5;

                X[1][j] = (r+0.2) * Math.cos(theta);
                Y[1][j] = (r+0.2) * Math.sin(theta);
                Z[1][j] = r * 0.5;
            }
            Surface3D band = ax.plotSurface(X, Y, Z);
            band.setColor(new Color(150, 100, 50 * r));
        }
        ax.setTitle("Triangular 3D Filled Contour Plot");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tricontourf3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
