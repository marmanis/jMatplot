package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.Surface3D;

import javax.swing.*;
import java.awt.Color;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Polys3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        for (int l = 0; l < 4; l++) {
            double[][] X = {{0, 1}, {0, 1}};
            double[][] Y = {{l, l}, {l+0.8, l+0.8}};
            double[][] Z = {{l*0.5, l*0.5}, {l*0.5, l*0.5}};
            Surface3D poly = ax.plotSurface(X, Y, Z);
            poly.setColor(new Color(100, 200 - l * 30, 100));
        }
        ax.setTitle("Generate 3D Polygons");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Polys3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
