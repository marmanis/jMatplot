package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class MixedSubplotsPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes ax2d = fig.addAxes();
        double[] x = {1, 2, 3, 4};
        double[] y = {1, 4, 2, 3};
        ax2d.plot(x, y);
        ax2d.setTitle("2D Plot");

        Axes3D ax3d = fig.addAxes3D();
        double[] x3d = {1, 2, 3, 4};
        double[] y3d = {1, 2, 3, 4};
        double[] z3d = {4, 1, 3, 2};
        ax3d.plot3D(x3d, y3d, z3d, "ro");
        ax3d.setTitle("3D Plot");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("MixedSubplotsPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
