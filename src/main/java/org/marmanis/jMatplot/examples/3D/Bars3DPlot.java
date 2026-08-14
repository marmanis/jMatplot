package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Bars3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {1, 2, 3, 4, 5};
        double[] z = {0, 0, 0, 0, 0};
        double[] dx = {0.5, 0.5, 0.5, 0.5, 0.5};
        double[] dy = {0.5, 0.5, 0.5, 0.5, 0.5};
        double[] dz = {1, 2, 3, 2, 1};
        ax.bar3D(x, y, z, dx, dy, dz);
        ax.setTitle("Demo of 3D Bar Charts");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Bars3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
