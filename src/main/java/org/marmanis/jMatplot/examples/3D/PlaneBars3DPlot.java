package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class PlaneBars3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        for (int plane = 0; plane < 4; plane++) {
            double[] x = {1, 2, 3, 4, 5};
            double[] y = new double[5];
            java.util.Arrays.fill(y, plane);
            double[] z = new double[5];
            double[] dx = {0.4, 0.4, 0.4, 0.4, 0.4};
            double[] dy = {0.1, 0.1, 0.1, 0.1, 0.1};
            double[] dz = {1 + plane, 2 + plane, 1.5 + plane, 3 + plane, 2 + plane};
            ax.bar3D(x, y, z, dx, dy, dz);
        }
        ax.setTitle("2D Bar Graphs in Different Planes");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PlaneBars3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
