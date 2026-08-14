package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class FillBetween3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = new double[50];
        double[] y = new double[50];
        double[] z1 = new double[50];
        double[] z2 = new double[50];
        for(int i=0; i<50; i++) {
            x[i] = i * 0.2;
            y[i] = Math.sin(x[i]);
            z1[i] = 1.0;
            z2[i] = 1.0 + Math.cos(x[i]);
        }
        for (int i = 0; i < 50; i++) {
            ax.plot3D(new double[]{x[i], x[i]}, new double[]{y[i], y[i]}, new double[]{z1[i], z2[i]}, "y-");
        }
        ax.plot3D(x, y, z1, "k-");
        ax.plot3D(x, y, z2, "k-");
        ax.setTitle("Fill Between 3D Lines");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("FillBetween3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
