package com.marmanis.jMatplot.examples.piepolarcharts;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Pie;
import org.marmanis.jMatplot.core.PlotPanel;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class PieAndDonut {

    public static Figure create() {
        Figure fig = new Figure();
        Axes ax = fig.addAxes();

        double[] sizes = {375, 75, 250, 300};
        String[] labels = {"flour", "sugar", "butter", "berries"};
        Color[] colors = {
            new Color(0x1F, 0x77, 0xB4),
            new Color(0xFF, 0x7F, 0x0E),
            new Color(0x2C, 0xA0, 0x2C),
            new Color(0xD6, 0x27, 0x28)
        };

        Pie pie = ax.pie(sizes);
        pie.setRadius(1.0);
        pie.setWedgeWidth(0.4);
        pie.setLabels(labels);
        pie.setColors(colors);
        pie.setAutopct("%1.1f%%");

        ax.setTitle("Matplotlib bakery: A pie");

        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PieAndDonut");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
