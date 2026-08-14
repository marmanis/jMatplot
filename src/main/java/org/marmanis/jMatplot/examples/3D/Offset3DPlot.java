package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Offset3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = {1, 2, 3};
        double[] y = {1, 2, 3};
        double[] z = {1, 2, 3};
        ax.plot3D(x, y, z, "k-");
        ax.text3D(1.0, 1.0, 1.0, "Point A");
        ax.text3D(2.0, 2.0, 2.0, "Point B");
        ax.text3D(3.0, 3.0, 3.0, "Point C");
        ax.setTitle("Automatic Text Offsetting");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Offset3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
