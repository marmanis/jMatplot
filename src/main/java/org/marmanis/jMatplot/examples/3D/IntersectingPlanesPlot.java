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
public class IntersectingPlanesPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        double[][] X1 = {{0, 1}, {0, 1}};
        double[][] Y1 = {{0, 0}, {1, 1}};
        double[][] Z1 = {{0.5, 0.5}, {0.5, 0.5}};
        Surface3D s1 = ax.plotSurface(X1, Y1, Z1);
        s1.setColor(new Color(255, 0, 0, 120));

        double[][] X2 = {{0.5, 0.5}, {0.5, 0.5}};
        double[][] Y2 = {{0, 1}, {0, 1}};
        double[][] Z2 = {{0, 0}, {1, 1}};
        Surface3D s2 = ax.plotSurface(X2, Y2, Z2);
        s2.setColor(new Color(0, 0, 255, 120));

        ax.setTitle("Intersecting Planes");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("IntersectingPlanesPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
