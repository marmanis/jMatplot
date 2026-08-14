package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class LorenzAttractorPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int n = 1000;
        double[] x = new double[n];
        double[] y = new double[n];
        double[] z = new double[n];
        double cx = 0.1, cy = 0.0, cz = 0.0;
        double dt = 0.01;
        double sigma = 10.0, rho = 28.0, beta = 8.0/3.0;
        for (int i = 0; i < n; i++) {
            double dx = sigma * (cy - cx);
            double dy = cx * (rho - cz) - cy;
            double dz = cx * cy - beta * cz;
            cx += dx * dt;
            cy += dy * dt;
            cz += dz * dt;
            x[i] = cx;
            y[i] = cy;
            z[i] = cz;
        }
        ax.plot3D(x, y, z, "m-");
        ax.setTitle("Lorenz Attractor");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("LorenzAttractorPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
