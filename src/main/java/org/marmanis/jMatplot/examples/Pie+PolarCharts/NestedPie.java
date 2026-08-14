package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Pie;
import org.marmanis.jMatplot.core.PlotPanel;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class NestedPie {

    public static Figure create() {
        Figure fig = new Figure();
        Axes ax = fig.addAxes();

        double[] outerSizes = {92, 77, 39};
        double[] innerSizes = {60, 32, 37, 40, 29, 10};

        Color[] outerColors = {
            new Color(0x31, 0x82, 0xBD),
            new Color(0xE6, 0x55, 0x0D),
            new Color(0x31, 0xA3, 0x54)
        };

        Color[] innerColors = {
            new Color(0x6B, 0xAE, 0xD6), new Color(0x9E, 0xCA, 0xE1),
            new Color(0xFD, 0x8D, 0x3C), new Color(0xFD, 0xAE, 0x6B),
            new Color(0x74, 0xC4, 0x76), new Color(0xA1, 0xD9, 0x9B)
        };

        Pie outer = ax.pie(outerSizes);
        outer.setRadius(1.0);
        outer.setWedgeWidth(0.3);
        outer.setColors(outerColors);

        Pie inner = ax.pie(innerSizes);
        inner.setRadius(0.7);
        inner.setWedgeWidth(0.3);
        inner.setColors(innerColors);

        ax.setTitle("Nested pie charts");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("NestedPie");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
