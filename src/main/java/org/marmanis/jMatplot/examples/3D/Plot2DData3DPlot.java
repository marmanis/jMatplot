package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Plot2DData3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = new double[100];
        double[] y = new double[100];
        double[] z = new double[100];
        for(int i=0; i<100; i++) {
            double t = i * 0.1;
            x[i] = Math.sin(t);
            y[i] = Math.cos(t);
            z[i] = 0; // projected onto z=0 plane
        }
        ax.plot3D(x, y, z, "r-");
        ax.setTitle("Plot 2D Data on 3D Plot");
        ax.setXLabel("X");
        ax.setYLabel("Y");
        ax.setZLabel("Z");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Plot2DData3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
