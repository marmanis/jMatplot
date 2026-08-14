package com.marmanis.jMatplot.examples.threed;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.PlotPanel;
import org.marmanis.jMatplot.core.Voxel3D;

import javax.swing.*;
import java.awt.Color;

/**
 * Auto-generated 3D example based on jMatplot.
 */
public class VoxelsRGBPlot {

    public static Figure create() {

        Figure fig = new Figure();
        Axes3D ax = fig.addAxes3D();
        boolean[][][] filled = new boolean[3][3][3];
        Color[][][] colors = new Color[3][3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    filled[i][j][k] = (i + j + k) % 2 == 0;
                    colors[i][j][k] = new Color(i * 80, j * 80, k * 80);
                }
            }
        }
        Voxel3D vox = ax.voxels(filled);
        vox.setVoxelColors(colors);
        ax.setTitle("3D Voxel Plot with RGB Colors");
    
        return fig;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("VoxelsRGBPlot");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new PlotPanel(create()));
            frame.setSize(640, 480);
            frame.setVisible(true);
        });
    }
}
