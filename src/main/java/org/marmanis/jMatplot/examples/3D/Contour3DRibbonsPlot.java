package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Contour3DRibbonsPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        for (int l = 0; l < 5; l++) {
            double zVal = l * 0.5;
            double r = 1.0 + l * 0.3;
            double[] x = new double[100];
            double[] y = new double[100];
            double[] z = new double[100];
            for(int i=0; i<100; i++) {
                double theta = i * 2.0 * Math.PI / 99.0;
                x[i] = r * Math.cos(theta);
                y[i] = r * Math.sin(theta);
                z[i] = zVal;
            }
            for (double dz = -0.05; dz <= 0.05; dz += 0.01) {
                double[] zStacked = new double[100];
                for(int i=0; i<100; i++) zStacked[i] = z[i] + dz;
                ax.plot3D(x, y, zStacked, "r-");
            }
        }
        ax.setTitle("Plot Contour Curves in 3D (Ribbons)");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Contour3DRibbonsPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
