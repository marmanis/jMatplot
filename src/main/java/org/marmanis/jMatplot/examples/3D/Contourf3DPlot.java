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
public class Contourf3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int levels = 5;
        for (int l = 0; l < levels; l++) {
            double r1 = l * 0.4;
            double r2 = (l + 1) * 0.4;
            double[][] X = new double[2][50];
            double[][] Y = new double[2][50];
            double[][] Z = new double[2][50];
            for (int j = 0; j < 50; j++) {
                double theta = j * 2.0 * Math.PI / 49.0;
                X[0][j] = r1 * Math.cos(theta);
                Y[0][j] = r1 * Math.sin(theta);
                Z[0][j] = l * 0.5;

                X[1][j] = r2 * Math.cos(theta);
                Y[1][j] = r2 * Math.sin(theta);
                Z[1][j] = l * 0.5;
            }
            Surface3D disc = ax.plotSurface(X, Y, Z);
            disc.setColor(new Color(50, 100 + l * 30, 200));
        }
        ax.setTitle("Filled Contours");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Contourf3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
