package org.marmanis.jMatplot.galleries;

import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.examples.threed.*;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Axes3D;
import org.marmanis.jMatplot.core.Figure;

import java.io.File;

/**
 * Renders all 47 3D examples to JPEG files for the HTML gallery.
 */
public class Gallery3DRenderer {

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "true");

        String outDir = "HTML-gallery/images";
        new File(outDir).mkdirs();

        String[][] examples = {
            {"plot2d_data_3d", "Plot2DData3DPlot"},
            {"bars3d", "Bars3DPlot"},
            {"axlim_clip", "AxLimClipPlot"},
            {"plane_bars3d", "PlaneBars3DPlot"},
            {"box3d", "Box3DPlot"},
            {"contour3d", "Contour3DPlot"},
            {"contour3d_ribbons", "Contour3DRibbonsPlot"},
            {"contour3d_profiles", "Contour3DProfilesPlot"},
            {"contourf3d", "Contourf3DPlot"},
            {"contourf3d_profiles", "Contourf3DProfilesPlot"},
            {"custom_shaded_3d_surface", "CustomShaded3DSurfacePlot"},
            {"errorbar3d", "Errorbar3DPlot"},
            {"fillbetween3d", "FillBetween3DPlot"},
            {"fillunder3d", "FillUnder3DPlot"},
            {"hist3d", "Hist3DPlot"},
            {"imshow3d", "Imshow3DPlot"},
            {"intersecting_planes", "IntersectingPlanesPlot"},
            {"lines3d", "Lines3DPlot"},
            {"lorenz_attractor", "LorenzAttractorPlot"},
            {"mixed_subplots", "MixedSubplotsPlot"},
            {"offset3d", "Offset3DPlot"},
            {"pathpatch3d", "PathPatch3DPlot"},
            {"polys3d", "Polys3DPlot"},
            {"projections3d", "Projections3DPlot"},
            {"quiver3d", "Quiver3DPlot"},
            {"rotate_axes3d", "RotateAxes3DPlot"},
            {"scales3d", "Scales3DPlot"},
            {"scatter3d", "Scatter3DPlot"},
            {"stem3d", "Stem3DPlot"},
            {"subplot3d", "Subplot3DPlot"},
            {"surface3d", "Surface3DPlot"},
            {"surface3d_color", "Surface3DColorPlot"},
            {"surface3d_checkerboard", "Surface3DCheckerboardPlot"},
            {"surface3d_radial", "Surface3DRadialPlot"},
            {"text3d", "Text3DPlot"},
            {"tricontour3d", "Tricontour3DPlot"},
            {"tricontourf3d", "Tricontourf3DPlot"},
            {"trisurf3d", "Trisurf3DPlot"},
            {"trisurf3d_color", "Trisurf3DColorPlot"},
            {"view_planes3d", "ViewPlanes3DPlot"},
            {"voxels", "VoxelsPlot"},
            {"voxels_numpy_logo", "VoxelsNumpyLogoPlot"},
            {"voxels_rgb", "VoxelsRGBPlot"},
            {"voxels_torus", "VoxelsTorusPlot"},
            {"wireframe3d", "Wireframe3DPlot"},
            {"wireframe3d_animation", "Wireframe3DAnimationPlot"},
            {"wireframe3d_zerostride", "Wireframe3DZeroStridePlot"}
        };

        int saved = 0;
        for (String[] ex : examples) {
            String slug = ex[0];
            String className = ex[1];
            try {
                Figure fig = null;
                switch (className) {
                    case "Plot2DData3DPlot": fig = Plot2DData3DPlot.create(); break;
                    case "Bars3DPlot": fig = Bars3DPlot.create(); break;
                    case "AxLimClipPlot": fig = AxLimClipPlot.create(); break;
                    case "PlaneBars3DPlot": fig = PlaneBars3DPlot.create(); break;
                    case "Box3DPlot": fig = Box3DPlot.create(); break;
                    case "Contour3DPlot": fig = Contour3DPlot.create(); break;
                    case "Contour3DRibbonsPlot": fig = Contour3DRibbonsPlot.create(); break;
                    case "Contour3DProfilesPlot": fig = Contour3DProfilesPlot.create(); break;
                    case "Contourf3DPlot": fig = Contourf3DPlot.create(); break;
                    case "Contourf3DProfilesPlot": fig = Contourf3DProfilesPlot.create(); break;
                    case "CustomShaded3DSurfacePlot": fig = CustomShaded3DSurfacePlot.create(); break;
                    case "Errorbar3DPlot": fig = Errorbar3DPlot.create(); break;
                    case "FillBetween3DPlot": fig = FillBetween3DPlot.create(); break;
                    case "FillUnder3DPlot": fig = FillUnder3DPlot.create(); break;
                    case "Hist3DPlot": fig = Hist3DPlot.create(); break;
                    case "Imshow3DPlot": fig = Imshow3DPlot.create(); break;
                    case "IntersectingPlanesPlot": fig = IntersectingPlanesPlot.create(); break;
                    case "Lines3DPlot": fig = Lines3DPlot.create(); break;
                    case "LorenzAttractorPlot": fig = LorenzAttractorPlot.create(); break;
                    case "MixedSubplotsPlot": fig = MixedSubplotsPlot.create(); break;
                    case "Offset3DPlot": fig = Offset3DPlot.create(); break;
                    case "PathPatch3DPlot": fig = PathPatch3DPlot.create(); break;
                    case "Polys3DPlot": fig = Polys3DPlot.create(); break;
                    case "Projections3DPlot": fig = Projections3DPlot.create(); break;
                    case "Quiver3DPlot": fig = Quiver3DPlot.create(); break;
                    case "RotateAxes3DPlot": fig = RotateAxes3DPlot.create(); break;
                    case "Scales3DPlot": fig = Scales3DPlot.create(); break;
                    case "Scatter3DPlot": fig = Scatter3DPlot.create(); break;
                    case "Stem3DPlot": fig = Stem3DPlot.create(); break;
                    case "Subplot3DPlot": fig = Subplot3DPlot.create(); break;
                    case "Surface3DPlot": fig = Surface3DPlot.create(); break;
                    case "Surface3DColorPlot": fig = Surface3DColorPlot.create(); break;
                    case "Surface3DCheckerboardPlot": fig = Surface3DCheckerboardPlot.create(); break;
                    case "Surface3DRadialPlot": fig = Surface3DRadialPlot.create(); break;
                    case "Text3DPlot": fig = Text3DPlot.create(); break;
                    case "Tricontour3DPlot": fig = Tricontour3DPlot.create(); break;
                    case "Tricontourf3DPlot": fig = Tricontourf3DPlot.create(); break;
                    case "Trisurf3DPlot": fig = Trisurf3DPlot.create(); break;
                    case "Trisurf3DColorPlot": fig = Trisurf3DColorPlot.create(); break;
                    case "ViewPlanes3DPlot": fig = ViewPlanes3DPlot.create(); break;
                    case "VoxelsPlot": fig = VoxelsPlot.create(); break;
                    case "VoxelsNumpyLogoPlot": fig = VoxelsNumpyLogoPlot.create(); break;
                    case "VoxelsRGBPlot": fig = VoxelsRGBPlot.create(); break;
                    case "VoxelsTorusPlot": fig = VoxelsTorusPlot.create(); break;
                    case "Wireframe3DPlot": fig = Wireframe3DPlot.create(); break;
                    case "Wireframe3DAnimationPlot": fig = Wireframe3DAnimationPlot.create(); break;
                    case "Wireframe3DZeroStridePlot": fig = Wireframe3DZeroStridePlot.create(); break;
                }

                if (fig != null) {
                    applySettings(fig);
                    fig.savefig(outDir + "/" + slug + ".jpg", 640, 480);
                    System.out.println("  ✓ " + slug);
                    saved++;
                } else {
                    System.out.println("  ✗ " + slug + " (no builder)");
                }
            } catch (Exception e) {
                System.err.println("  ✗ " + slug + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
        System.out.println("Done: " + saved + "/" + examples.length + " 3D images written to " + outDir);
    }

    private static void applySettings(Figure fig) {
        // Spacing and Background
        fig.setHspace(0.3);
        fig.setWspace(0.15000000000000002);
        fig.setBgColor(new java.awt.Color(0x3D, 0x5D, 0x7B));

        // 3D configs
        String defaultTitleFontName3D = "Times New Roman";
        int defaultTitleFontSize3D = 40;
        java.awt.Color defaultTitleFontColor3D = new java.awt.Color(0xF9, 0xF9, 0x2E);
        double defaultTitlePadding3D = 0.0;

        String defaultLabelFontName3D = "Arial";
        int defaultLabelFontSize3D = 18;
        java.awt.Color defaultLabelFontColor3D = new java.awt.Color(0xFF, 0xFF, 0x99);
        double defaultLabelPadding3D = 21.0;

        String defaultXTicksFontName3D = "Monospaced";
        int defaultXTicksFontSize3D = 16;
        java.awt.Color defaultXTicksFontColor3D = new java.awt.Color(0xFF, 0xFF, 0x99);
        double defaultXTicksPadding3D = 10.0;

        String defaultYTicksFontName3D = "Monospaced";
        int defaultYTicksFontSize3D = 18;
        java.awt.Color defaultYTicksFontColor3D = new java.awt.Color(0xFF, 0xFF, 0x99);
        double defaultYTicksPadding3D = 10.0;

        String defaultZTicksFontName3D = "Monospaced";
        int defaultZTicksFontSize3D = 16;
        java.awt.Color defaultZTicksFontColor3D = new java.awt.Color(0xFF, 0xFF, 0x99);
        double defaultZTicksPadding3D = 10.0;

        // Legend configs
        String defaultLegendFontName = "Dialog";
        int defaultLegendFontSize = 14;
        java.awt.Color defaultLegendFontColor = new java.awt.Color(0);

        // Grid & Ticks (3D)
        boolean defaultShowGridX = true;
        boolean defaultShowMinorTicksX = true;
        boolean defaultShowMinorGridX = true;
        double defaultMajorTickWidthX = 2.0;
        double defaultMinorTickWidthX = 1.0;
        double defaultMajorGridWidthX = 2.0;
        String defaultMajorGridStyleX = "Solid";
        double defaultMinorGridWidthX = 0.4;
        String defaultMinorGridStyleX = "Dashed";

        boolean defaultShowGridY = true;
        boolean defaultShowMinorTicksY = true;
        boolean defaultShowMinorGridY = true;
        double defaultMajorTickWidthY = 1.0;
        double defaultMinorTickWidthY = 1.0;
        double defaultMajorGridWidthY = 2.0;
        String defaultMajorGridStyleY = "Solid";
        double defaultMinorGridWidthY = 0.4;
        String defaultMinorGridStyleY = "Dashed";

        boolean defaultShowGridZ = false;
        boolean defaultShowMinorTicksZ = true;
        boolean defaultShowMinorGridZ = true;
        double defaultMajorTickWidthZ = 1.0;
        double defaultMinorTickWidthZ = 1.0;
        double defaultMajorGridWidthZ = 2.0;
        String defaultMajorGridStyleZ = "Solid";
        double defaultMinorGridWidthZ = 0.4;
        String defaultMinorGridStyleZ = "Dashed";

        // View settings
        double defaultElevation = -76.5;
        double defaultAzimuth = -48.0;
        String defaultProjType = "persp";
        double defaultCameraDistance = 5.0;
        double defaultPaddingPercent = 5.0;
        double defaultAmbientLight = 0.55;
        boolean defaultDiffuseShading = true;

        java.awt.Color defaultWallColor = new java.awt.Color(0xC5, 0xC5, 0xC5); // Wait! Let's make sure grid walls colors are set
        java.awt.Color defaultGridColor = new java.awt.Color(0x66, 0x66, 0x00);
        // Let's use the actual values from explorer_settings.properties
        defaultWallColor = new java.awt.Color(0xC5, 0xF3, 0xE4);

        for (Axes ax : fig.getAxes()) {
            ax.setTitleFontName(defaultTitleFontName3D);
            ax.setTitleFontSize(defaultTitleFontSize3D);
            ax.setTitleFontColor(defaultTitleFontColor3D);
            ax.setTitlePadding(defaultTitlePadding3D);

            ax.setLabelFontName(defaultLabelFontName3D);
            ax.setLabelFontSize(defaultLabelFontSize3D);
            ax.setLabelFontColor(defaultLabelFontColor3D);
            ax.setLabelPadding(defaultLabelPadding3D);

            ax.setXTicksFontName(defaultXTicksFontName3D);
            ax.setXTicksFontSize(defaultXTicksFontSize3D);
            ax.setXTicksFontColor(defaultXTicksFontColor3D);
            ax.setXTicksPadding(defaultXTicksPadding3D);

            ax.setYTicksFontName(defaultYTicksFontName3D);
            ax.setYTicksFontSize(defaultYTicksFontSize3D);
            ax.setYTicksFontColor(defaultYTicksFontColor3D);
            ax.setYTicksPadding(defaultYTicksPadding3D);

            ax.setZTicksFontName(defaultZTicksFontName3D);
            ax.setZTicksFontSize(defaultZTicksFontSize3D);
            ax.setZTicksFontColor(defaultZTicksFontColor3D);
            ax.setZTicksPadding(defaultZTicksPadding3D);

            // Apply Legend typography settings
            ax.setLegendFontName(defaultLegendFontName);
            ax.setLegendFontSize(defaultLegendFontSize);
            ax.setLegendFontColor(defaultLegendFontColor);

            ax.setShowGridX(defaultShowGridX);
            ax.setShowMinorTicksX(defaultShowMinorTicksX);
            ax.setShowMinorGridX(defaultShowMinorGridX);
            ax.setMajorTickWidthX(defaultMajorTickWidthX);
            ax.setMinorTickWidthX(defaultMinorTickWidthX);
            ax.setMajorGridWidthX(defaultMajorGridWidthX);
            ax.setMajorGridStyleX(defaultMajorGridStyleX);
            ax.setMinorGridWidthX(defaultMinorGridWidthX);
            ax.setMinorGridStyleX(defaultMinorGridStyleX);

            ax.setShowGridY(defaultShowGridY);
            ax.setShowMinorTicksY(defaultShowMinorTicksY);
            ax.setShowMinorGridY(defaultShowMinorGridY);
            ax.setMajorTickWidthY(defaultMajorTickWidthY);
            ax.setMinorTickWidthY(defaultMinorTickWidthY);
            ax.setMajorGridWidthY(defaultMajorGridWidthY);
            ax.setMajorGridStyleY(defaultMajorGridStyleY);
            ax.setMinorGridWidthY(defaultMinorGridWidthY);
            ax.setMinorGridStyleY(defaultMinorGridStyleY);

            ax.setShowGridZ(defaultShowGridZ);
            ax.setShowMinorTicksZ(defaultShowMinorTicksZ);
            ax.setShowMinorGridZ(defaultShowMinorGridZ);
            ax.setMajorTickWidthZ(defaultMajorTickWidthZ);
            ax.setMinorTickWidthZ(defaultMinorTickWidthZ);
            ax.setMajorGridWidthZ(defaultMajorGridWidthZ);
            ax.setMajorGridStyleZ(defaultMajorGridStyleZ);
            ax.setMinorGridWidthZ(defaultMinorGridWidthZ);
            ax.setMinorGridStyleZ(defaultMinorGridStyleZ);

            if (ax instanceof Axes3D) {
                Axes3D ax3d = (Axes3D) ax;
                ax3d.view_init(defaultElevation, defaultAzimuth);
                ax3d.setProjType(defaultProjType);
                ax3d.setCameraDistance(defaultCameraDistance);
                ax3d.setWallColor(defaultWallColor);
                ax3d.setGridColor(defaultGridColor);
                ax3d.setDiffuseShading(defaultDiffuseShading);
                ax3d.setAmbientLight(defaultAmbientLight);
                ax3d.setPaddingPercent(defaultPaddingPercent);
            }
        }
    }
}
