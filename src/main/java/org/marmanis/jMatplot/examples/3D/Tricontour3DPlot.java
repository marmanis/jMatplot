package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Tricontour3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        for (int r = 1; r <= 3; r++) {
            double[] x = new double[20];
            double[] y = new double[20];
            double[] z = new double[20];
            for(int i=0; i<20; i++) {
                double theta = i * 2.0 * Math.PI / 19.0;
                x[i] = r * Math.cos(theta);
                y[i] = r * Math.sin(theta);
                z[i] = r * 0.5;
            }
            ax.plot3D(x, y, z, "g-");
        }
        ax.setTitle("Triangular 3D Contour Plot");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tricontour3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
