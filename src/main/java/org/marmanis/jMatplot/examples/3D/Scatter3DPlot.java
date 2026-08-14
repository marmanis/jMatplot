package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.data.DataGenerator;
import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Scatter3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = DataGenerator.normalRandom(42L, 0.0, 1.0, 100);
        double[] y = DataGenerator.normalRandom(43L, 0.0, 1.0, 100);
        double[] z = DataGenerator.normalRandom(44L, 0.0, 1.0, 100);
        ax.scatter3D(x, y, z);
        ax.setTitle("3D Scatterplot");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Scatter3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
