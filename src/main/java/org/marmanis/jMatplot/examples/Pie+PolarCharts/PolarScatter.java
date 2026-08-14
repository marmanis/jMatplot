package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.PolarAxes;

import java.awt.Color;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * jMatplot equivalent of the matplotlib example: Polar scatter plot
 */
public class PolarScatter {

    public static Figure create() {
        Figure fig = new Figure();
        PolarAxes ax = fig.addPolarAxes();

        int n = 150;
        double[] theta = new double[n];
        double[] r = new double[n];
        float[] sizes = new float[n];
        Color[] colors = new Color[n];

        Random rng = new Random(42);
        for (int i = 0; i < n; i++) {
            theta[i] = rng.nextDouble() * 2.0 * Math.PI;
            r[i] = rng.nextDouble() * 2.0;
            sizes[i] = (float) (10.0 + rng.nextDouble() * 40.0);
            float hue = (float) (theta[i] / (2.0 * Math.PI));
            colors[i] = Color.getHSBColor(hue, 0.8f, 0.8f);
        }

        ax.scatter(theta, r, sizes, colors, 0.75f);
        ax.setRMax(2.0);
        ax.setRTicks(new double[]{0.5, 1.0, 1.5, 2.0});
        ax.setTitle("Polar scatter plot");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PolarScatter");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
