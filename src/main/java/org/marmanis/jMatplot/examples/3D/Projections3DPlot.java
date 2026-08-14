package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Projections3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax1 = fig.addAxes3D();
        ax1.setProjType("persp");
        ax1.setTitle("Perspective");

        Axes3D ax2 = fig.addAxes3D();
        ax2.setProjType("ortho");
        ax2.setTitle("Orthographic");

        double[] x = {0, 1, 1, 0, 0};
        double[] y = {0, 0, 1, 1, 0};
        double[] z = {0, 0, 0, 0, 0};
        ax1.plot3D(x, y, z, "b-");
        ax2.plot3D(x, y, z, "r-");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Projections3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
