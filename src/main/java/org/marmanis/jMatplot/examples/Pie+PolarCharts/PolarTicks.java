package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.PolarAxes;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * jMatplot equivalent of the matplotlib example: Label labeling method on a polar axis
 */
public class PolarTicks {

    public static Figure create() {
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 100;
        double[] r = new double[n];
        double[] theta = new double[n];
        for (int i = 0; i < n; i++) {
            r[i] = i * 0.03;
            theta[i] = i * 0.1;
        }

        ax.plot(theta, r, "g-");
        ax.setRMax(3.0);
        ax.setRTicks(new double[]{0.5, 1.2, 2.0, 3.0});
        ax.setRLabelPosition(45.0); // Custom radial label angle
        ax.setTitle("Label labeling method on a polar axis");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PolarTicks");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
