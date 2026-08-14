package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class AxLimClipPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[] x = new double[100];
        double[] y = new double[100];
        double[] z = new double[100];
        for(int i=0; i<100; i++) {
            x[i] = i * 0.1;
            y[i] = Math.sin(x[i]);
            z[i] = Math.cos(x[i]);
        }
        ax.plot3D(x, y, z);
        ax.setXLim(2, 8);
        ax.setTitle("Clip Data to Limits");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("AxLimClipPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
