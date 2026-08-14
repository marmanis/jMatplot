package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Contourf3DProfilesPlot {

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
            z[i] = t;
        }
        ax.plot3D(x, y, z);
        double[] zProj = new double[100];
        java.util.Arrays.fill(zProj, 0.0);
        ax.plot3D(x, y, zProj, "g:");
        ax.setTitle("Project Filled Contour Profiles");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Contourf3DProfilesPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
