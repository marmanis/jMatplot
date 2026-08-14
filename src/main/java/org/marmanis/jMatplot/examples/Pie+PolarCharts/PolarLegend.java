package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Line2D;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.PolarAxes;
import org.marmanis.jMatplot.data.DataGenerator;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * jMatplot equivalent of the matplotlib example: Legend on a polar plot
 */
public class PolarLegend {

    public static Figure create() {
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 100;
        double[] theta = DataGenerator.linspace(0.0, 2.0 * Math.PI, n);
        double[] r1 = new double[n];
        double[] r2 = new double[n];
        for (int i = 0; i < n; i++) {
            r1[i] = 1.0 + Math.sin(theta[i]);
            r2[i] = 1.0 + Math.cos(theta[i]);
        }

        Line2D line1 = ax.plot(theta, r1, "r-");
        line1.setLabel("Cardioid (Sine)");

        Line2D line2 = ax.plot(theta, r2, "b-");
        line2.setLabel("Cardioid (Cosine)");

        ax.setRMax(2.5);
        ax.setRTicks(new double[]{0.5, 1.0, 1.5, 2.0, 2.5});
        ax.legend();
        ax.setTitle("Legend on a polar plot");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PolarLegend");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
