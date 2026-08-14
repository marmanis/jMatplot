package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.data.DataGenerator;
import javax.swing.*;
import java.awt.Color;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Surface3DRadialPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        int nr = 15, nt = 30;
        double[][] X = new double[nr][nt];
        double[][] Y = new double[nr][nt];
        double[][] Z = new double[nr][nt];
        for (int r = 0; r < nr; r++) {
            double radius = 0.1 + r * 0.9 / (nr - 1);
            for (int t = 0; t < nt; t++) {
                double theta = t * 2.0 * Math.PI / (nt - 1);
                X[r][t] = radius * Math.cos(theta);
                Y[r][t] = radius * Math.sin(theta);
                Z[r][t] = Math.sin(radius * 5.0) * Math.cos(theta);
            }
        }
        Surface3D surf = ax.plotSurface(X, Y, Z);
        surf.setColormap(Colormap.plasma());
        ax.setTitle("3D Surface with Polar Coordinates");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Surface3DRadialPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
