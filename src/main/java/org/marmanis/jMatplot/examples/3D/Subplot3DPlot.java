package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Subplot3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax1 = fig.addAxes3D();
        double[] x1 = {0, 1, 2};
        double[] y1 = {0, 1, 2};
        double[] z1 = {0, 1, 2};
        ax1.plot3D(x1, y1, z1, "b-");
        ax1.setTitle("Plot 1");

        Axes3D ax2 = fig.addAxes3D();
        ax2.plot3D(x1, y1, z1, "r*");
        ax2.setTitle("Plot 2");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Subplot3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
