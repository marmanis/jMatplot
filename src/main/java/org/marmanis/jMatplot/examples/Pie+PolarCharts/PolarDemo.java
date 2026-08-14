package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.PolarAxes;
import org.marmanis.jMatplot.data.DataGenerator;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * jMatplot equivalent of the matplotlib example: Polar chart
 */
public class PolarDemo {

    public static Figure create() {
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 200;
        double[] r = DataGenerator.linspace(0.0, 2.0, n);
        double[] theta = new double[n];
        for (int i = 0; i < n; i++) {
            theta[i] = 2.0 * Math.PI * r[i];
        }

        ax.plot(theta, r, "b-");
        ax.setRMax(2.0);
        ax.setRTicks(new double[]{0.5, 1.0, 1.5, 2.0});
        ax.setRLabelPosition(-22.5);
        ax.setTitle("Polar chart");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PolarDemo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
