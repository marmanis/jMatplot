package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Errorbar3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {2, 3, 1, 4, 2};
        double[] z = {1, 2, 3, 4, 5};
        ax.plot3D(x, y, z, "bo");
        for (int i = 0; i < 5; i++) {
            ax.plot3D(new double[]{x[i], x[i]}, new double[]{y[i], y[i]}, new double[]{z[i] - 0.5, z[i] + 0.5}, "r-");
        }
        ax.setTitle("3D Errorbars");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Errorbar3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
