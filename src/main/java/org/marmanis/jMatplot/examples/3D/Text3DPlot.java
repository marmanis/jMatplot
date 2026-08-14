package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;

import javax.swing.*;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class Text3DPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        ax.text3D(0.5, 0.5, 0.5, "Hello 3D World!");
        ax.setTitle("Text Annotations in 3D");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Text3DPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
