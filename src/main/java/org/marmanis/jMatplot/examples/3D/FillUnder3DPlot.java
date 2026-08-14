package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class FillUnder3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = new double[50];
        double[] y = new double[50];
        double[] z = new double[50];
        for(int i=0; i<50; i++) {
            x[i] = i * 0.2;
            y[i] = i * 0.1;
            z[i] = Math.sin(x[i]) * Math.sin(y[i]) + 1.0;
        }
        for (int i = 0; i < 50; i++) {
            ax.plot3D(new double[]{x[i], x[i]}, new double[]{y[i], y[i]}, new double[]{0.0, z[i]}, "c-");
        }
        ax.plot3D(x, y, z, "b-");
        ax.setTitle("Fill Under 3D Line Graphs");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("FillUnder3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
