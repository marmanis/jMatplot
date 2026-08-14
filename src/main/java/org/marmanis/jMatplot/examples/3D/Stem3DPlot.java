package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Stem3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {1, 1, 1, 1, 1};
        double[] z = {1, 3, 2, 4, 1};
        ax.stem(x, y, z);
        ax.setTitle("3D Stem Plot");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Stem3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
