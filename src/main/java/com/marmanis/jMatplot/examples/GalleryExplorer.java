package com.marmanis.jMatplot.examples;

import com.marmanis.jMatplot.backend.SwingBackend;
import com.marmanis.jMatplot.core.*;
import com.marmanis.jMatplot.examples.threed.*;
import com.marmanis.jMatplot.examples.piepolarcharts.*;
import com.marmanis.jMatplot.galleries.gallery.images_contours_and_fields.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * GalleryExplorer is an interactive Swing application that allows users to select
 * and run all 2D and 3D jMatplot examples. It supports mouse drag to rotate 3D plots
 * and mouse wheel to zoom in and out.
 */
public class GalleryExplorer extends JFrame {

    private JTree tree;
    private PlotPanel plotPanel;
    private JLabel statusLabel;

    private File settingsFile;

    // Animation player fields
    private Timer animTimer;
    private JPanel animControlPanel;
    private JButton animPlayButton;
    private JSlider animFrameSlider;
    private JLabel animFrameLabel;
    private JSlider animSpeedSlider;
    private int animCurrentFrame = 0;
    private int animTotalFrames = 0;
    private Animatable currentAnimatable = null;
    private Figure currentAnimFigure = null;

    // JTree filtering fields
    private DefaultMutableTreeNode originalRoot;
    private JTextField filterField;

    // Source-code viewer/editor theme preference (remembered for the session)
    private boolean darkCodeTheme = false;

    // Configurable Settings Fields with Defaults (loaded/saved via properties)
    private double defaultElevation = 0.0;
    private double defaultAzimuth = -45.0;
    private String defaultProjType = "persp";
    private double defaultCameraDistance = 2.0;
    private Color defaultWallColor = new Color(228, 228, 228);
    private Color defaultGridColor = Color.WHITE;
    private Color defaultFigureBgColor = Color.WHITE;
    private boolean defaultDiffuseShading = true;
    private double defaultAmbientLight = 0.55;
    private double defaultPaddingPercent = 0.0;
    private double defaultScaleFactor = 0.65;
    private double defaultSubplotsHspace = 0.2;
    private double defaultSubplotsWspace = 0.2;

    // Per-Axis Defaults
    private boolean defaultShowGridX = true;
    private boolean defaultShowMinorTicksX = false;
    private boolean defaultShowMinorGridX = false;
    private double defaultMajorTickWidthX = 1.0;
    private double defaultMinorTickWidthX = 1.0;
    private double defaultMajorGridWidthX = 0.6;
    private String defaultMajorGridStyleX = "Solid";
    private double defaultMinorGridWidthX = 0.4;
    private String defaultMinorGridStyleX = "Dashed";

    private boolean defaultShowGridY = true;
    private boolean defaultShowMinorTicksY = false;
    private boolean defaultShowMinorGridY = false;
    private double defaultMajorTickWidthY = 1.0;
    private double defaultMinorTickWidthY = 1.0;
    private double defaultMajorGridWidthY = 0.6;
    private String defaultMajorGridStyleY = "Solid";
    private double defaultMinorGridWidthY = 0.4;
    private String defaultMinorGridStyleY = "Dashed";

    private boolean defaultShowGridZ = true;
    private boolean defaultShowMinorTicksZ = false;
    private boolean defaultShowMinorGridZ = false;
    private double defaultMajorTickWidthZ = 1.0;
    private double defaultMinorTickWidthZ = 1.0;
    private double defaultMajorGridWidthZ = 0.6;
    private String defaultMajorGridStyleZ = "Solid";
    private double defaultMinorGridWidthZ = 0.4;
    private String defaultMinorGridStyleZ = "Dashed";

    // Font Configurations Settings Fields 2D
    private String defaultTitleFontName2D = "SansSerif";
    private int defaultTitleFontSize2D = 12;
    private Color defaultTitleFontColor2D = new Color(32, 32, 32);
    private double defaultTitlePadding2D = 6.0;

    private String defaultLabelFontName2D = "SansSerif";
    private int defaultLabelFontSize2D = 11;
    private Color defaultLabelFontColor2D = new Color(32, 32, 32);
    private double defaultLabelPadding2D = 26.0;

    private String defaultXTicksFontName2D = "SansSerif";
    private int defaultXTicksFontSize2D = 9;
    private Color defaultXTicksFontColor2D = new Color(32, 32, 32);
    private double defaultXTicksPadding2D = 11.0;

    private String defaultYTicksFontName2D = "SansSerif";
    private int defaultYTicksFontSize2D = 9;
    private Color defaultYTicksFontColor2D = new Color(32, 32, 32);
    private double defaultYTicksPadding2D = 11.0;
    private String defaultYTicksInherit2D = "Same as X";

    // Font Configurations Settings Fields Legend
    private String defaultLegendFontName = "SansSerif";
    private int defaultLegendFontSize = 10;
    private Color defaultLegendFontColor = Color.BLACK;

    // Font Configurations Settings Fields 3D
    private String defaultTitleFontName3D = "SansSerif";
    private int defaultTitleFontSize3D = 12;
    private Color defaultTitleFontColor3D = new Color(32, 32, 32);
    private double defaultTitlePadding3D = 6.0;

    private String defaultLabelFontName3D = "SansSerif";
    private int defaultLabelFontSize3D = 11;
    private Color defaultLabelFontColor3D = new Color(32, 32, 32);
    private double defaultLabelPadding3D = 26.0;

    private String defaultXTicksFontName3D = "SansSerif";
    private int defaultXTicksFontSize3D = 9;
    private Color defaultXTicksFontColor3D = new Color(32, 32, 32);
    private double defaultXTicksPadding3D = 11.0;

    private String defaultYTicksFontName3D = "SansSerif";
    private int defaultYTicksFontSize3D = 9;
    private Color defaultYTicksFontColor3D = new Color(32, 32, 32);
    private double defaultYTicksPadding3D = 11.0;
    private String defaultYTicksInherit3D = "Same as X";

    private String defaultZTicksFontName3D = "SansSerif";
    private int defaultZTicksFontSize3D = 9;
    private Color defaultZTicksFontColor3D = new Color(32, 32, 32);
    private double defaultZTicksPadding3D = 11.0;
    private String defaultZTicksInherit3D = "Same as X";

    // Font Configurations Settings Fields Pie & Polar
    private String defaultTitleFontNamePiePolar = "SansSerif";
    private int defaultTitleFontSizePiePolar = 12;
    private Color defaultTitleFontColorPiePolar = new Color(32, 32, 32);
    private double defaultTitlePaddingPiePolar = 6.0;

    private String defaultLabelFontNamePiePolar = "SansSerif";
    private int defaultLabelFontSizePiePolar = 9;
    private Color defaultLabelFontColorPiePolar = new Color(32, 32, 32);
    private double defaultLabelPaddingPiePolar = 10.0;

    private String defaultRadialTicksFontNamePiePolar = "SansSerif";
    private int defaultRadialTicksFontSizePiePolar = 8;
    private Color defaultRadialTicksFontColorPiePolar = new Color(80, 80, 80);
    private double defaultRadialTicksPaddingPiePolar = 3.0;

    public GalleryExplorer() {
        this("explorer_settings.properties");
    }

    public GalleryExplorer(String settingsFilePath) {
        this.settingsFile = new File(settingsFilePath);
        loadSettings();

        setTitle("jMatplot Interactive Gallery Explorer (" + settingsFile.getName() + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void resolveTicksSettings() {
        if ("Same as X".equals(defaultYTicksInherit2D)) {
            defaultYTicksFontName2D = defaultXTicksFontName2D;
            defaultYTicksFontSize2D = defaultXTicksFontSize2D;
            defaultYTicksFontColor2D = defaultXTicksFontColor2D;
            defaultYTicksPadding2D = defaultXTicksPadding2D;
        }

        if ("Same as X".equals(defaultYTicksInherit3D)) {
            defaultYTicksFontName3D = defaultXTicksFontName3D;
            defaultYTicksFontSize3D = defaultXTicksFontSize3D;
            defaultYTicksFontColor3D = defaultXTicksFontColor3D;
            defaultYTicksPadding3D = defaultXTicksPadding3D;
        }
        if ("Same as X".equals(defaultZTicksInherit3D)) {
            defaultZTicksFontName3D = defaultXTicksFontName3D;
            defaultZTicksFontSize3D = defaultXTicksFontSize3D;
            defaultZTicksFontColor3D = defaultXTicksFontColor3D;
            defaultZTicksPadding3D = defaultXTicksPadding3D;
        } else if ("Same as Y".equals(defaultZTicksInherit3D)) {
            defaultZTicksFontName3D = defaultYTicksFontName3D;
            defaultZTicksFontSize3D = defaultYTicksFontSize3D;
            defaultZTicksFontColor3D = defaultYTicksFontColor3D;
            defaultZTicksPadding3D = defaultYTicksPadding3D;
        }
    }

    private void loadSettings() {
        if (!settingsFile.exists()) return;
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(settingsFile)) {
            props.load(fis);

            defaultElevation = Double.parseDouble(props.getProperty("defaultElevation", "0.0"));
            defaultAzimuth = Double.parseDouble(props.getProperty("defaultAzimuth", "-45.0"));
            defaultProjType = props.getProperty("defaultProjType", "persp");
            defaultCameraDistance = Double.parseDouble(props.getProperty("defaultCameraDistance", "2.0"));
            defaultPaddingPercent = Double.parseDouble(props.getProperty("defaultPaddingPercent", "0.0"));
            defaultAmbientLight = Double.parseDouble(props.getProperty("defaultAmbientLight", "0.55"));
            defaultScaleFactor = Double.parseDouble(props.getProperty("defaultScaleFactor", "0.65"));
            defaultSubplotsHspace = Double.parseDouble(props.getProperty("defaultSubplotsHspace", "0.2"));
            defaultSubplotsWspace = Double.parseDouble(props.getProperty("defaultSubplotsWspace", "0.2"));
            defaultDiffuseShading = Boolean.parseBoolean(props.getProperty("defaultDiffuseShading", "true"));

            defaultFigureBgColor = parseColor(props.getProperty("defaultFigureBgColor"), Color.WHITE);
            defaultWallColor = parseColor(props.getProperty("defaultWallColor"), new Color(228, 228, 228));
            defaultGridColor = parseColor(props.getProperty("defaultGridColor"), Color.WHITE);

            // Backward compatibility fallback for generic settings
            String oldShowGrid = props.getProperty("defaultShowGrid", "true");
            String oldShowMinorTicks = props.getProperty("defaultShowMinorTicks", "false");
            String oldShowMinorGrid = props.getProperty("defaultShowMinorGrid", "false");
            String oldMajorTickWidth = props.getProperty("defaultMajorTickWidth", "1.0");
            String oldMinorTickWidth = props.getProperty("defaultMinorTickWidth", "1.0");
            String oldMajorGridWidth = props.getProperty("defaultMajorGridWidth", "0.6");
            String oldMajorGridStyle = props.getProperty("defaultMajorGridStyle", "Solid");
            String oldMinorGridWidth = props.getProperty("defaultMinorGridWidth", "0.4");
            String oldMinorGridStyle = props.getProperty("defaultMinorGridStyle", "Dashed");

            // X Axis loading
            defaultShowGridX = Boolean.parseBoolean(props.getProperty("defaultShowGridX", props.getProperty("defaultShowGrid", oldShowGrid)));
            defaultShowMinorTicksX = Boolean.parseBoolean(props.getProperty("defaultShowMinorTicksX", oldShowMinorTicks));
            defaultShowMinorGridX = Boolean.parseBoolean(props.getProperty("defaultShowMinorGridX", oldShowMinorGrid));
            defaultMajorTickWidthX = Double.parseDouble(props.getProperty("defaultMajorTickWidthX", oldMajorTickWidth));
            defaultMinorTickWidthX = Double.parseDouble(props.getProperty("defaultMinorTickWidthX", oldMinorTickWidth));
            defaultMajorGridWidthX = Double.parseDouble(props.getProperty("defaultMajorGridWidthX", oldMajorGridWidth));
            defaultMajorGridStyleX = props.getProperty("defaultMajorGridStyleX", oldMajorGridStyle);
            defaultMinorGridWidthX = Double.parseDouble(props.getProperty("defaultMinorGridWidthX", oldMinorGridWidth));
            defaultMinorGridStyleX = props.getProperty("defaultMinorGridStyleX", oldMinorGridStyle);

            // Y Axis loading
            defaultShowGridY = Boolean.parseBoolean(props.getProperty("defaultShowGridY", props.getProperty("defaultShowGrid", oldShowGrid)));
            defaultShowMinorTicksY = Boolean.parseBoolean(props.getProperty("defaultShowMinorTicksY", oldShowMinorTicks));
            defaultShowMinorGridY = Boolean.parseBoolean(props.getProperty("defaultShowMinorGridY", oldShowMinorGrid));
            defaultMajorTickWidthY = Double.parseDouble(props.getProperty("defaultMajorTickWidthY", oldMajorTickWidth));
            defaultMinorTickWidthY = Double.parseDouble(props.getProperty("defaultMinorTickWidthY", oldMinorTickWidth));
            defaultMajorGridWidthY = Double.parseDouble(props.getProperty("defaultMajorGridWidthY", oldMajorGridWidth));
            defaultMajorGridStyleY = props.getProperty("defaultMajorGridStyleY", oldMajorGridStyle);
            defaultMinorGridWidthY = Double.parseDouble(props.getProperty("defaultMinorGridWidthY", oldMinorGridWidth));
            defaultMinorGridStyleY = props.getProperty("defaultMinorGridStyleY", oldMinorGridStyle);

            // Z Axis loading
            defaultShowGridZ = Boolean.parseBoolean(props.getProperty("defaultShowGridZ", props.getProperty("defaultShowGrid", oldShowGrid)));
            defaultShowMinorTicksZ = Boolean.parseBoolean(props.getProperty("defaultShowMinorTicksZ", oldShowMinorTicks));
            defaultShowMinorGridZ = Boolean.parseBoolean(props.getProperty("defaultShowMinorGridZ", oldShowMinorGrid));
            defaultMajorTickWidthZ = Double.parseDouble(props.getProperty("defaultMajorTickWidthZ", oldMajorTickWidth));
            defaultMinorTickWidthZ = Double.parseDouble(props.getProperty("defaultMinorTickWidthZ", oldMinorTickWidth));
            defaultMajorGridWidthZ = Double.parseDouble(props.getProperty("defaultMajorGridWidthZ", oldMajorGridWidth));
            defaultMajorGridStyleZ = props.getProperty("defaultMajorGridStyleZ", oldMajorGridStyle);
            defaultMinorGridWidthZ = Double.parseDouble(props.getProperty("defaultMinorGridWidthZ", oldMinorGridWidth));
            defaultMinorGridStyleZ = props.getProperty("defaultMinorGridStyleZ", oldMinorGridStyle);

            // Font configurations loading 2D (with fallback to old general keys)
            defaultTitleFontName2D = props.getProperty("defaultTitleFontName2D", props.getProperty("defaultTitleFontName", "SansSerif"));
            defaultTitleFontSize2D = Integer.parseInt(props.getProperty("defaultTitleFontSize2D", props.getProperty("defaultTitleFontSize", "12")));
            defaultTitleFontColor2D = parseColor(props.getProperty("defaultTitleFontColor2D", props.getProperty("defaultTitleFontColor")), new Color(32, 32, 32));
            defaultTitlePadding2D = Double.parseDouble(props.getProperty("defaultTitlePadding2D", props.getProperty("defaultTitlePadding", "6.0")));

            defaultLabelFontName2D = props.getProperty("defaultLabelFontName2D", props.getProperty("defaultLabelFontName", "SansSerif"));
            defaultLabelFontSize2D = Integer.parseInt(props.getProperty("defaultLabelFontSize2D", props.getProperty("defaultLabelFontSize", "11")));
            defaultLabelFontColor2D = parseColor(props.getProperty("defaultLabelFontColor2D", props.getProperty("defaultLabelFontColor")), new Color(32, 32, 32));
            defaultLabelPadding2D = Double.parseDouble(props.getProperty("defaultLabelPadding2D", props.getProperty("defaultLabelPadding", "26.0")));

            defaultXTicksFontName2D = props.getProperty("defaultXTicksFontName2D", props.getProperty("defaultXTicksFontName", "SansSerif"));
            defaultXTicksFontSize2D = Integer.parseInt(props.getProperty("defaultXTicksFontSize2D", props.getProperty("defaultXTicksFontSize", "9")));
            defaultXTicksFontColor2D = parseColor(props.getProperty("defaultXTicksFontColor2D", props.getProperty("defaultXTicksFontColor")), new Color(32, 32, 32));
            defaultXTicksPadding2D = Double.parseDouble(props.getProperty("defaultXTicksPadding2D", props.getProperty("defaultXTicksPadding", "11.0")));

            defaultYTicksFontName2D = props.getProperty("defaultYTicksFontName2D", props.getProperty("defaultYTicksFontName", "SansSerif"));
            defaultYTicksFontSize2D = Integer.parseInt(props.getProperty("defaultYTicksFontSize2D", props.getProperty("defaultYTicksFontSize", "9")));
            defaultYTicksFontColor2D = parseColor(props.getProperty("defaultYTicksFontColor2D", props.getProperty("defaultYTicksFontColor")), new Color(32, 32, 32));
            defaultYTicksPadding2D = Double.parseDouble(props.getProperty("defaultYTicksPadding2D", props.getProperty("defaultYTicksPadding", "11.0")));
            defaultYTicksInherit2D = props.getProperty("defaultYTicksInherit2D", props.getProperty("defaultYTicksInherit", "Same as X"));

            defaultLegendFontName = props.getProperty("defaultLegendFontName", "SansSerif");
            defaultLegendFontSize = Integer.parseInt(props.getProperty("defaultLegendFontSize", "10"));
            defaultLegendFontColor = parseColor(props.getProperty("defaultLegendFontColor"), Color.BLACK);

            // Font configurations loading 3D (with fallback to old general keys)
            defaultTitleFontName3D = props.getProperty("defaultTitleFontName3D", props.getProperty("defaultTitleFontName", "SansSerif"));
            defaultTitleFontSize3D = Integer.parseInt(props.getProperty("defaultTitleFontSize3D", props.getProperty("defaultTitleFontSize", "12")));
            defaultTitleFontColor3D = parseColor(props.getProperty("defaultTitleFontColor3D", props.getProperty("defaultTitleFontColor")), new Color(32, 32, 32));
            defaultTitlePadding3D = Double.parseDouble(props.getProperty("defaultTitlePadding3D", props.getProperty("defaultTitlePadding", "6.0")));

            defaultLabelFontName3D = props.getProperty("defaultLabelFontName3D", props.getProperty("defaultLabelFontName", "SansSerif"));
            defaultLabelFontSize3D = Integer.parseInt(props.getProperty("defaultLabelFontSize3D", props.getProperty("defaultLabelFontSize", "11")));
            defaultLabelFontColor3D = parseColor(props.getProperty("defaultLabelFontColor3D", props.getProperty("defaultLabelFontColor")), new Color(32, 32, 32));
            defaultLabelPadding3D = Double.parseDouble(props.getProperty("defaultLabelPadding3D", props.getProperty("defaultLabelPadding", "26.0")));

            defaultXTicksFontName3D = props.getProperty("defaultXTicksFontName3D", props.getProperty("defaultXTicksFontName", "SansSerif"));
            defaultXTicksFontSize3D = Integer.parseInt(props.getProperty("defaultXTicksFontSize3D", props.getProperty("defaultXTicksFontSize", "9")));
            defaultXTicksFontColor3D = parseColor(props.getProperty("defaultXTicksFontColor3D", props.getProperty("defaultXTicksFontColor")), new Color(32, 32, 32));
            defaultXTicksPadding3D = Double.parseDouble(props.getProperty("defaultXTicksPadding3D", props.getProperty("defaultXTicksPadding", "11.0")));

            defaultYTicksFontName3D = props.getProperty("defaultYTicksFontName3D", props.getProperty("defaultYTicksFontName", "SansSerif"));
            defaultYTicksFontSize3D = Integer.parseInt(props.getProperty("defaultYTicksFontSize3D", props.getProperty("defaultYTicksFontSize", "9")));
            defaultYTicksFontColor3D = parseColor(props.getProperty("defaultYTicksFontColor3D", props.getProperty("defaultYTicksFontColor")), new Color(32, 32, 32));
            defaultYTicksPadding3D = Double.parseDouble(props.getProperty("defaultYTicksPadding3D", props.getProperty("defaultYTicksPadding", "11.0")));
            defaultYTicksInherit3D = props.getProperty("defaultYTicksInherit3D", props.getProperty("defaultYTicksInherit", "Same as X"));

            defaultZTicksFontName3D = props.getProperty("defaultZTicksFontName3D", props.getProperty("defaultZTicksFontName", "SansSerif"));
            defaultZTicksFontSize3D = Integer.parseInt(props.getProperty("defaultZTicksFontSize3D", props.getProperty("defaultZTicksFontSize", "9")));
            defaultZTicksFontColor3D = parseColor(props.getProperty("defaultZTicksFontColor3D", props.getProperty("defaultZTicksFontColor")), new Color(32, 32, 32));
            defaultZTicksPadding3D = Double.parseDouble(props.getProperty("defaultZTicksPadding3D", props.getProperty("defaultZTicksPadding", "11.0")));
            defaultZTicksInherit3D = props.getProperty("defaultZTicksInherit3D", props.getProperty("defaultZTicksInherit", "Same as X"));

            // Font configurations loading Pie & Polar
            defaultTitleFontNamePiePolar = props.getProperty("defaultTitleFontNamePiePolar", "SansSerif");
            defaultTitleFontSizePiePolar = Integer.parseInt(props.getProperty("defaultTitleFontSizePiePolar", "12"));
            defaultTitleFontColorPiePolar = parseColor(props.getProperty("defaultTitleFontColorPiePolar"), new Color(32, 32, 32));
            defaultTitlePaddingPiePolar = Double.parseDouble(props.getProperty("defaultTitlePaddingPiePolar", "6.0"));

            defaultLabelFontNamePiePolar = props.getProperty("defaultLabelFontNamePiePolar", "SansSerif");
            defaultLabelFontSizePiePolar = Integer.parseInt(props.getProperty("defaultLabelFontSizePiePolar", "9"));
            defaultLabelFontColorPiePolar = parseColor(props.getProperty("defaultLabelFontColorPiePolar"), new Color(32, 32, 32));
            defaultLabelPaddingPiePolar = Double.parseDouble(props.getProperty("defaultLabelPaddingPiePolar", "10.0"));

            defaultRadialTicksFontNamePiePolar = props.getProperty("defaultRadialTicksFontNamePiePolar", "SansSerif");
            defaultRadialTicksFontSizePiePolar = Integer.parseInt(props.getProperty("defaultRadialTicksFontSizePiePolar", "8"));
            defaultRadialTicksFontColorPiePolar = parseColor(props.getProperty("defaultRadialTicksFontColorPiePolar"), new Color(80, 80, 80));
            defaultRadialTicksPaddingPiePolar = Double.parseDouble(props.getProperty("defaultRadialTicksPaddingPiePolar", "3.0"));

            resolveTicksSettings();
        } catch (Exception e) {
            System.err.println("Warning: Failed to load settings from " + settingsFile.getName() + ": " + e.getMessage());
        }
    }

    private void saveSettings() {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(settingsFile), StandardCharsets.UTF_8)))) {
            pw.println("# jMatplot Gallery Explorer Settings");
            pw.println("# Saved on: " + new java.util.Date());
            pw.println();

            pw.println("# ─── CAMERA / PROJECTION CONFIGURATIONS ──────────────────────");
            pw.println("# 3D view elevation angle in degrees");
            pw.println("defaultElevation=" + defaultElevation);
            pw.println("# 3D view azimuth angle in degrees");
            pw.println("defaultAzimuth=" + defaultAzimuth);
            pw.println("# Projection type for 3D axes ('persp' or 'ortho')");
            pw.println("defaultProjType=" + defaultProjType);
            pw.println("# Camera distance/zoom for 3D plots");
            pw.println("defaultCameraDistance=" + defaultCameraDistance);
            pw.println("# Inner padding percentage for 3D axes");
            pw.println("defaultPaddingPercent=" + defaultPaddingPercent);
            pw.println("# Ambient light coefficient (0.0 to 1.0) for 3D shading");
            pw.println("defaultAmbientLight=" + defaultAmbientLight);
            pw.println("# Scale factor / zoom level for 2D and Polar plots");
            pw.println("defaultScaleFactor=" + defaultScaleFactor);
            pw.println("# Vertical spacing height between subplots");
            pw.println("defaultSubplotsHspace=" + defaultSubplotsHspace);
            pw.println("# Horizontal spacing width between subplots");
            pw.println("defaultSubplotsWspace=" + defaultSubplotsWspace);
            pw.println("# Whether diffuse shading is enabled for 3D plots");
            pw.println("defaultDiffuseShading=" + defaultDiffuseShading);
            pw.println();

            pw.println("# ─── FIGURE / WALL / GRID COLORS ────────────────────────────");
            pw.println("# Background color of the figure (Hex format)");
            pw.println("defaultFigureBgColor=" + toHex(defaultFigureBgColor));
            pw.println("# Background color of 3D walls (Hex format)");
            pw.println("defaultWallColor=" + toHex(defaultWallColor));
            pw.println("# Grid line color for 3D plots (Hex format)");
            pw.println("defaultGridColor=" + toHex(defaultGridColor));
            pw.println();

            pw.println("# ─── X AXIS GRID & TICKS CONFIGURATIONS ─────────────────────");
            pw.println("# Whether grid lines are visible on X axis");
            pw.println("defaultShowGridX=" + defaultShowGridX);
            pw.println("# Whether minor tick marks are shown on X axis");
            pw.println("defaultShowMinorTicksX=" + defaultShowMinorTicksX);
            pw.println("# Whether minor grid lines are shown on X axis");
            pw.println("defaultShowMinorGridX=" + defaultShowMinorGridX);
            pw.println("# Line width of major X ticks");
            pw.println("defaultMajorTickWidthX=" + defaultMajorTickWidthX);
            pw.println("# Line width of minor X ticks");
            pw.println("defaultMinorTickWidthX=" + defaultMinorTickWidthX);
            pw.println("# Line width of major X grid lines");
            pw.println("defaultMajorGridWidthX=" + defaultMajorGridWidthX);
            pw.println("# Line style of major X grid lines (Solid, Dashed, Dotted)");
            pw.println("defaultMajorGridStyleX=" + defaultMajorGridStyleX);
            pw.println("# Line width of minor X grid lines");
            pw.println("defaultMinorGridWidthX=" + defaultMinorGridWidthX);
            pw.println("# Line style of minor X grid lines (Solid, Dashed, Dotted)");
            pw.println("defaultMinorGridStyleX=" + defaultMinorGridStyleX);
            pw.println();

            pw.println("# ─── Y AXIS GRID & TICKS CONFIGURATIONS ─────────────────────");
            pw.println("# Whether grid lines are visible on Y axis");
            pw.println("defaultShowGridY=" + defaultShowGridY);
            pw.println("# Whether minor tick marks are shown on Y axis");
            pw.println("defaultShowMinorTicksY=" + defaultShowMinorTicksY);
            pw.println("# Whether minor grid lines are shown on Y axis");
            pw.println("defaultShowMinorGridY=" + defaultShowMinorGridY);
            pw.println("# Line width of major Y ticks");
            pw.println("defaultMajorTickWidthY=" + defaultMajorTickWidthY);
            pw.println("# Line width of minor Y ticks");
            pw.println("defaultMinorTickWidthY=" + defaultMinorTickWidthY);
            pw.println("# Line width of major Y grid lines");
            pw.println("defaultMajorGridWidthY=" + defaultMajorGridWidthY);
            pw.println("# Line style of major Y grid lines (Solid, Dashed, Dotted)");
            pw.println("defaultMajorGridStyleY=" + defaultMajorGridStyleY);
            pw.println("# Line width of minor Y grid lines");
            pw.println("defaultMinorGridWidthY=" + defaultMinorGridWidthY);
            pw.println("# Line style of minor Y grid lines (Solid, Dashed, Dotted)");
            pw.println("defaultMinorGridStyleY=" + defaultMinorGridStyleY);
            pw.println();

            pw.println("# ─── Z AXIS GRID & TICKS CONFIGURATIONS ─────────────────────");
            pw.println("# Whether grid lines are visible on Z axis");
            pw.println("defaultShowGridZ=" + defaultShowGridZ);
            pw.println("# Whether minor tick marks are shown on Z axis");
            pw.println("defaultShowMinorTicksZ=" + defaultShowMinorTicksZ);
            pw.println("# Whether minor grid lines are shown on Z axis");
            pw.println("defaultShowMinorGridZ=" + defaultShowMinorGridZ);
            pw.println("# Line width of major Z ticks");
            pw.println("defaultMajorTickWidthZ=" + defaultMajorTickWidthZ);
            pw.println("# Line width of minor Z ticks");
            pw.println("defaultMinorTickWidthZ=" + defaultMinorTickWidthZ);
            pw.println("# Line width of major Z grid lines");
            pw.println("defaultMajorGridWidthZ=" + defaultMajorGridWidthZ);
            pw.println("# Line style of major Z grid lines (Solid, Dashed, Dotted)");
            pw.println("defaultMajorGridStyleZ=" + defaultMajorGridStyleZ);
            pw.println("# Line width of minor Z grid lines");
            pw.println("defaultMinorGridWidthZ=" + defaultMinorGridWidthZ);
            pw.println("# Line style of minor Z grid lines (Solid, Dashed, Dotted)");
            pw.println("defaultMinorGridStyleZ=" + defaultMinorGridStyleZ);
            pw.println();

            pw.println("# ─── TYPOGRAPHY CONFIGURATIONS (2D) ──────────────────────────");
            pw.println("# Font family name for 2D plot titles");
            pw.println("defaultTitleFontName2D=" + defaultTitleFontName2D);
            pw.println("# Font size for 2D plot titles");
            pw.println("defaultTitleFontSize2D=" + defaultTitleFontSize2D);
            pw.println("# Font color for 2D plot titles (Hex format)");
            pw.println("defaultTitleFontColor2D=" + toHex(defaultTitleFontColor2D));
            pw.println("# Vertical padding space above 2D plot titles");
            pw.println("defaultTitlePadding2D=" + defaultTitlePadding2D);

            pw.println("# Font family name for 2D axes labels (X/Y axis labels)");
            pw.println("defaultLabelFontName2D=" + defaultLabelFontName2D);
            pw.println("# Font size for 2D axes labels");
            pw.println("defaultLabelFontSize2D=" + defaultLabelFontSize2D);
            pw.println("# Font color for 2D axes labels (Hex format)");
            pw.println("defaultLabelFontColor2D=" + toHex(defaultLabelFontColor2D));
            pw.println("# Padding distance for 2D axes labels");
            pw.println("defaultLabelPadding2D=" + defaultLabelPadding2D);

            pw.println("# Font family name for X-axis tick labels");
            pw.println("defaultXTicksFontName2D=" + defaultXTicksFontName2D);
            pw.println("# Font size for X-axis tick labels");
            pw.println("defaultXTicksFontSize2D=" + defaultXTicksFontSize2D);
            pw.println("# Font color for X-axis tick labels (Hex format)");
            pw.println("defaultXTicksFontColor2D=" + toHex(defaultXTicksFontColor2D));
            pw.println("# Padding distance for X-axis tick labels");
            pw.println("defaultXTicksPadding2D=" + defaultXTicksPadding2D);

            pw.println("# Font family name for Y-axis tick labels");
            pw.println("defaultYTicksFontName2D=" + defaultYTicksFontName2D);
            pw.println("# Font size for Y-axis tick labels");
            pw.println("defaultYTicksFontSize2D=" + defaultYTicksFontSize2D);
            pw.println("# Font color for Y-axis tick labels (Hex format)");
            pw.println("defaultYTicksFontColor2D=" + toHex(defaultYTicksFontColor2D));
            pw.println("# Padding distance for Y-axis tick labels");
            pw.println("defaultYTicksPadding2D=" + defaultYTicksPadding2D);
            pw.println("# Inheritance rule for Y-axis ticks ('Custom' or 'Same as X')");
            pw.println("defaultYTicksInherit2D=" + defaultYTicksInherit2D);
            pw.println();

            pw.println("# ─── TYPOGRAPHY CONFIGURATIONS (LEGEND) ──────────────────────");
            pw.println("# Font family name for Legend labels");
            pw.println("defaultLegendFontName=" + defaultLegendFontName);
            pw.println("# Font size for Legend labels");
            pw.println("defaultLegendFontSize=" + defaultLegendFontSize);
            pw.println("# Font color for Legend labels (Hex format)");
            pw.println("defaultLegendFontColor=" + toHex(defaultLegendFontColor));
            pw.println();

            pw.println("# ─── TYPOGRAPHY CONFIGURATIONS (3D) ──────────────────────────");
            pw.println("# Font family name for 3D plot titles");
            pw.println("defaultTitleFontName3D=" + defaultTitleFontName3D);
            pw.println("# Font size for 3D plot titles");
            pw.println("defaultTitleFontSize3D=" + defaultTitleFontSize3D);
            pw.println("# Font color for 3D plot titles (Hex format)");
            pw.println("defaultTitleFontColor3D=" + toHex(defaultTitleFontColor3D));
            pw.println("# Vertical padding space above 3D plot titles");
            pw.println("defaultTitlePadding3D=" + defaultTitlePadding3D);

            pw.println("# Font family name for 3D axes labels (X/Y/Z axis labels)");
            pw.println("defaultLabelFontName3D=" + defaultLabelFontName3D);
            pw.println("# Font size for 3D axes labels");
            pw.println("defaultLabelFontSize3D=" + defaultLabelFontSize3D);
            pw.println("# Font color for 3D axes labels (Hex format)");
            pw.println("defaultLabelFontColor3D=" + toHex(defaultLabelFontColor3D));
            pw.println("# Padding distance for 3D axes labels");
            pw.println("defaultLabelPadding3D=" + defaultLabelPadding3D);

            pw.println("# Font family name for 3D X-axis tick labels");
            pw.println("defaultXTicksFontName3D=" + defaultXTicksFontName3D);
            pw.println("# Font size for 3D X-axis tick labels");
            pw.println("defaultXTicksFontSize3D=" + defaultXTicksFontSize3D);
            pw.println("# Font color for 3D X-axis tick labels (Hex format)");
            pw.println("defaultXTicksFontColor3D=" + toHex(defaultXTicksFontColor3D));
            pw.println("# Padding distance for 3D X-axis tick labels");
            pw.println("defaultXTicksPadding3D=" + defaultXTicksPadding3D);

            pw.println("# Font family name for 3D Y-axis tick labels");
            pw.println("defaultYTicksFontName3D=" + defaultYTicksFontName3D);
            pw.println("# Font size for 3D Y-axis tick labels");
            pw.println("defaultYTicksFontSize3D=" + defaultYTicksFontSize3D);
            pw.println("# Font color for 3D Y-axis tick labels (Hex format)");
            pw.println("defaultYTicksFontColor3D=" + toHex(defaultYTicksFontColor3D));
            pw.println("# Padding distance for 3D Y-axis tick labels");
            pw.println("defaultYTicksPadding3D=" + defaultYTicksPadding3D);
            pw.println("# Inheritance rule for 3D Y-axis ticks ('Custom' or 'Same as X')");
            pw.println("defaultYTicksInherit3D=" + defaultYTicksInherit3D);

            pw.println("# Font family name for 3D Z-axis tick labels");
            pw.println("defaultZTicksFontName3D=" + defaultZTicksFontName3D);
            pw.println("# Font size for 3D Z-axis tick labels");
            pw.println("defaultZTicksFontSize3D=" + defaultZTicksFontSize3D);
            pw.println("# Font color for 3D Z-axis tick labels (Hex format)");
            pw.println("defaultZTicksFontColor3D=" + toHex(defaultZTicksFontColor3D));
            pw.println("# Padding distance for 3D Z-axis tick labels");
            pw.println("defaultZTicksPadding3D=" + defaultZTicksPadding3D);
            pw.println("# Inheritance rule for 3D Z-axis ticks ('Custom', 'Same as X', or 'Same as Y')");
            pw.println("defaultZTicksInherit3D=" + defaultZTicksInherit3D);
            pw.println();

            pw.println("# ─── TYPOGRAPHY CONFIGURATIONS (PIE & POLAR) ─────────────────");
            pw.println("# Font family name for Pie & Polar titles");
            pw.println("defaultTitleFontNamePiePolar=" + defaultTitleFontNamePiePolar);
            pw.println("# Font size for Pie & Polar titles");
            pw.println("defaultTitleFontSizePiePolar=" + defaultTitleFontSizePiePolar);
            pw.println("# Font color for Pie & Polar titles (Hex format)");
            pw.println("defaultTitleFontColorPiePolar=" + toHex(defaultTitleFontColorPiePolar));
            pw.println("# Vertical padding space above Pie & Polar titles");
            pw.println("defaultTitlePaddingPiePolar=" + defaultTitlePaddingPiePolar);

            pw.println("# Font family name for polar theta degree labels and pie category labels");
            pw.println("defaultLabelFontNamePiePolar=" + defaultLabelFontNamePiePolar);
            pw.println("# Font size for polar theta degree labels and pie category labels");
            pw.println("defaultLabelFontSizePiePolar=" + defaultLabelFontSizePiePolar);
            pw.println("# Font color for polar theta degree labels and pie category labels (Hex format)");
            pw.println("defaultLabelFontColorPiePolar=" + toHex(defaultLabelFontColorPiePolar));
            pw.println("# Padding/distance offset for polar theta degree labels and pie category labels");
            pw.println("defaultLabelPaddingPiePolar=" + defaultLabelPaddingPiePolar);

            pw.println("# Font family name for radial axis ticks (numbers)");
            pw.println("defaultRadialTicksFontNamePiePolar=" + defaultRadialTicksFontNamePiePolar);
            pw.println("# Font size for radial axis ticks (numbers)");
            pw.println("defaultRadialTicksFontSizePiePolar=" + defaultRadialTicksFontSizePiePolar);
            pw.println("# Font color for radial axis ticks (numbers) (Hex format)");
            pw.println("defaultRadialTicksFontColorPiePolar=" + toHex(defaultRadialTicksFontColorPiePolar));
            pw.println("# Padding/distance offset for radial axis ticks (numbers)");
            pw.println("defaultRadialTicksPaddingPiePolar=" + defaultRadialTicksPaddingPiePolar);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to save settings to " + settingsFile.getName() + ": " + e.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Color parseColor(String hex, Color defaultColor) {
        if (hex == null || hex.isEmpty()) return defaultColor;
        try {
            return new Color(Integer.parseInt(hex, 16));
        } catch (Exception e) {
            return defaultColor;
        }
    }

    private String toHex(Color c) {
        return Integer.toHexString(c.getRGB() & 0xFFFFFF).toUpperCase();
    }

    private void initComponents() {
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(320);

        // Build JTree Root and Categories
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Visualization Examples with jMatplot");
        DefaultMutableTreeNode category2D = new DefaultMutableTreeNode("Lines, Bars, and Markers");
        DefaultMutableTreeNode linesNode = new DefaultMutableTreeNode("Lines");
        DefaultMutableTreeNode barsNode = new DefaultMutableTreeNode("Bars");
        DefaultMutableTreeNode markersNode = new DefaultMutableTreeNode("Markers");
        DefaultMutableTreeNode logScalesNode = new DefaultMutableTreeNode("Log scales");

        category2D.add(linesNode);
        category2D.add(barsNode);
        category2D.add(markersNode);
        category2D.add(logScalesNode);

        DefaultMutableTreeNode category3D = new DefaultMutableTreeNode("3D Examples");
        DefaultMutableTreeNode categoryPiePolar = new DefaultMutableTreeNode("Pie and Polar Charts");
        DefaultMutableTreeNode categoryContours = new DefaultMutableTreeNode("Contours & Streams");
        DefaultMutableTreeNode categoryAnimation = new DefaultMutableTreeNode("Animation");

        root.add(category2D);
        root.add(categoryContours);
        root.add(category3D);
        root.add(categoryPiePolar);
        root.add(categoryAnimation);

        // Populate 2D examples into sub-categories
        // --- 1. Lines ---
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "CapStyle", "CapstyleExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.CapstyleExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Comparison of step() and stairs()", "StepVsStairsExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.StepVsStairsExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Confidence Bands", "ConfidenceBandsExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.ConfidenceBandsExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Dashed Line Style Configuration", "LineDemoDashControlExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.LineDemoDashControlExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Eventplot Demo", "EventplotDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.EventplotDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Fill area between curves", "FillAreaBetweenCurvesExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.FillAreaBetweenCurvesExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Fill Between with Alpha", "FillBetweenAlphaExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.FillBetweenAlphaExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Filled Polygon", "FillExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.FillExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Filling the Area Between Lines", "FillBetweenDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.FillBetweenDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "hlines and vlines", "VlineHlineDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.VlineHlineDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Infinite Lines", "AxlineExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.AxlineExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "JoinStyle", "JoinstyleExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.JoinstyleExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Lines with a Ticked Patheffect", "LinesWithTicksDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.LinesWithTicksDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Linestyles", "LinestylesExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.LinestylesExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Multicolored Line", "MulticoloredLineExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MulticoloredLineExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Plotting Categorical Variables", "CategoricalVariablesExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.CategoricalVariablesExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Plotting Masked and NaN Values", "MaskedDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MaskedDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Selective filling of horizontal regions", "SelectiveFillingHorizontalRegionsExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.SelectiveFillingHorizontalRegionsExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Selective filling of horizontal regions across whole axes", "SelectiveFillingHorizontalRegionsWholeAxesExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.SelectiveFillingHorizontalRegionsWholeAxesExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Shade Regions with fill_between", "SpanRegionsExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.SpanRegionsExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Simple Plot", "SimplePlotExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.SimplePlotExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Spectrum Representations", "SpectrumDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.SpectrumDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Stackplots and Streamgraphs", "StackplotDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.StackplotDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Stairs Demo", "StairsDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.StairsDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Step Demo", "StepDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.StepDemoExample.createFigure())));
        linesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Timeline with Lines, Dates, and Text", "TimelineExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.TimelineExample.createFigure())));

        // --- 2. Bars ---
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Bar Chart with Gradients", "GradientBarExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.GradientBarExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Bar Color Demo", "BarColorsExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.BarColorsExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Bar Label Demo", "BarLabelDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.BarLabelDemoExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Broken Horizontal Bars", "BrokenBarhExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.BrokenBarhExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Discrete Distribution as Horizontal Bar Chart", "HorizontalBarchartDistributionExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.HorizontalBarchartDistributionExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Grouped Bar Chart", "BarchartExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.BarchartExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Hat Graph", "HatGraphExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.HatGraphExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Horizontal Bar Chart", "BarhExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.BarhExample.createFigure())));
        barsNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Stacked Bar Chart", "BarStackedExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.BarStackedExample.createFigure())));

        // --- 3. Markers ---
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "EventCollection Demo", "EventcollectionDemoExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.EventcollectionDemoExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Marker examples", "MarkerExamplesExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MarkerExamplesExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Marker Reference", "MarkerReferenceExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MarkerReferenceExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Markevery with linear scales", "MarkeveryLinearExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MarkeveryLinearExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "markevery with log scales", "MarkeveryLogExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MarkeveryLogExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Markevery with polar plots", "MarkeveryPolarExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MarkeveryPolarExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Markevery with zoomed plots", "MarkeveryZoomedExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MarkeveryZoomedExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Multivariate Marker Plot", "MultivariateMarkerPlotExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.MultivariateMarkerPlotExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Scatter Demo", "ScatterDemo2Example", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.ScatterDemo2Example.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Scatter Masked", "ScatterMaskedExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.ScatterMaskedExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Scatter with Histograms", "ScatterHistExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.ScatterHistExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Scatter with Legend", "ScatterWithLegendExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.ScatterWithLegendExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Star Polygon Scatter", "ScatterStarPolyExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.ScatterStarPolyExample.createFigure())));
        markersNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Stem Plot", "StemPlotExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.StemPlotExample.createFigure())));

        // --- 4. Log scales ---
        logScalesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Convenience functions semilogx, semilogy, and loglog", "LogDemoConvenienceExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.LogDemoConvenienceExample.createFigure())));
        logScalesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Logarithms with other bases", "LogDemoBasesExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.LogDemoBasesExample.createFigure())));
        logScalesNode.add(new DefaultMutableTreeNode(new ExampleItem("Lines, Bars, and Markers", "Dealing with negative values", "LogDemoNegativeExample", () ->
            com.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers.LogDemoNegativeExample.createFigure())));

        // Populate 3D examples
        DefaultMutableTreeNode linesScatterNode = new DefaultMutableTreeNode("Lines & Scatter");
        DefaultMutableTreeNode surfacesWireframesNode = new DefaultMutableTreeNode("Surfaces & Wireframes");
        DefaultMutableTreeNode barsVoxelsNode = new DefaultMutableTreeNode("Bars & Voxels");
        DefaultMutableTreeNode contoursPolygonsNode = new DefaultMutableTreeNode("Contours & Polygons");
        DefaultMutableTreeNode subplotsCustomizationNode = new DefaultMutableTreeNode("Subplots & Customization");

        category3D.add(linesScatterNode);
        category3D.add(surfacesWireframesNode);
        category3D.add(barsVoxelsNode);
        category3D.add(contoursPolygonsNode);
        category3D.add(subplotsCustomizationNode);

        // Populate 3D examples into sub-categories
        // --- 1. Lines & Scatter ---
        linesScatterNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Parametric Spiral", "Lines3DPlot", Lines3DPlot::create)));
        linesScatterNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Scatterplot", "Scatter3DPlot", Scatter3DPlot::create)));
        linesScatterNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Lorenz Attractor", "LorenzAttractorPlot", LorenzAttractorPlot::create)));
        linesScatterNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Plot 2D Data in 3D Space", "Plot2DData3DPlot", Plot2DData3DPlot::create)));
        linesScatterNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Stem Plot", "Stem3DPlot", Stem3DPlot::create)));
        linesScatterNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Errorbars", "Errorbar3DPlot", Errorbar3DPlot::create)));

        // --- 2. Surfaces & Wireframes ---
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Surface (Colormap)", "Surface3DPlot", Surface3DPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Surface (Solid Color)", "Surface3DColorPlot", Surface3DColorPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Surface (Checkerboard)", "Surface3DCheckerboardPlot", Surface3DCheckerboardPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Surface (Polar Coordinates)", "Surface3DRadialPlot", Surface3DRadialPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Triangular Surface (Colormap)", "Trisurf3DPlot", Trisurf3DPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Triangular Surface (Quadratic)", "Trisurf3DColorPlot", Trisurf3DColorPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Box Surface Plot", "Box3DPlot", Box3DPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Custom Hillshading", "CustomShaded3DSurfacePlot", CustomShaded3DSurfacePlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Wireframe Plot", "Wireframe3DPlot", Wireframe3DPlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Wireframe in One Direction", "Wireframe3DZeroStridePlot", Wireframe3DZeroStridePlot::create)));
        surfacesWireframesNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Wireframe Animation Static Frame", "Wireframe3DAnimationPlot", Wireframe3DAnimationPlot::create)));

        // --- 3. Bars & Voxels ---
        barsVoxelsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Bar Chart", "Bars3DPlot", Bars3DPlot::create)));
        barsVoxelsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "2D Bars in Different Planes", "PlaneBars3DPlot", PlaneBars3DPlot::create)));
        barsVoxelsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Histogram of 2D Data", "Hist3DPlot", Hist3DPlot::create)));
        barsVoxelsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Voxel Plot", "VoxelsPlot", VoxelsPlot::create)));
        barsVoxelsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Voxel NumPy Logo", "VoxelsNumpyLogoPlot", VoxelsNumpyLogoPlot::create)));
        barsVoxelsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "RGB Voxels", "VoxelsRGBPlot", VoxelsRGBPlot::create)));
        barsVoxelsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Voxels in Cylindrical Coordinates", "VoxelsTorusPlot", VoxelsTorusPlot::create)));

        // --- 4. Contours & Polygons ---
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Contour Curves in 3D", "Contour3DPlot", Contour3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Contour Ribbons", "Contour3DRibbonsPlot", Contour3DRibbonsPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Projected Contour Profiles", "Contour3DProfilesPlot", Contour3DProfilesPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Filled Contours", "Contourf3DPlot", Contourf3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Projected Filled Contour Profiles", "Contourf3DProfilesPlot", Contourf3DProfilesPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Triangular Contour Plot", "Tricontour3DPlot", Tricontour3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Triangular Filled Contour", "Tricontourf3DPlot", Tricontourf3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Fill Between 3D Lines", "FillBetween3DPlot", FillBetween3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Fill Under 3D Line Graphs", "FillUnder3DPlot", FillUnder3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Generate 3D Polygons", "Polys3DPlot", Polys3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Draw Flat Objects in 3D Plot", "PathPatch3DPlot", PathPatch3DPlot::create)));
        contoursPolygonsNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Intersecting Planes", "IntersectingPlanesPlot", IntersectingPlanesPlot::create)));

        // --- 5. Subplots & Customization ---
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Clip Data to Limits", "AxLimClipPlot", AxLimClipPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "3D Quiver Plot", "Quiver3DPlot", Quiver3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Text Annotations in 3D", "Text3DPlot", Text3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Automatic Text Offsetting", "Offset3DPlot", Offset3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Projections (Ortho vs Persp)", "Projections3DPlot", Projections3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Primary 3D View Planes", "ViewPlanes3DPlot", ViewPlanes3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Rotating a 3D Plot", "RotateAxes3DPlot", RotateAxes3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Scales on 3D Plot", "Scales3DPlot", Scales3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Mixed Subplots (2D/3D)", "MixedSubplotsPlot", MixedSubplotsPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "Subplots containing 3D plots", "Subplot3DPlot", Subplot3DPlot::create)));
        subplotsCustomizationNode.add(new DefaultMutableTreeNode(new ExampleItem("3D Examples", "2D Images in 3D", "Imshow3DPlot", Imshow3DPlot::create)));

        // Populate Pie & Polar examples
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Nested pie charts", "NestedPie", NestedPie::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Pie and Donut Charts", "PieAndDonut", PieAndDonut::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Pie Demo2", "PieDemo2", PieDemo2::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Pie charts", "PieFeatures", PieFeatures::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Bar chart on polar axis", "PolarBar", PolarBar::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Polar chart", "PolarDemo", PolarDemo::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Legend on a polar plot", "PolarLegend", PolarLegend::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Polar scatter plot", "PolarScatter", PolarScatter::create)));
        categoryPiePolar.add(new DefaultMutableTreeNode(new ExampleItem("Pie and Polar Charts", "Label labeling method on a polar axis", "PolarTicks", PolarTicks::create)));

        // Populate Contours & Streams examples
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Contour Demo", "ContourDemo", () -> new ContourDemo().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Irregular Data Grid", "IrregularDataGrid", () -> new IrregularDataGrid().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Contour Label Demo", "ContourLabelDemo", () -> new ContourLabelDemo().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Quiver Simple Demo", "QuiverSimpleDemo", () -> new QuiverSimpleDemo().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Quiver Demo", "QuiverDemo", () -> new QuiverDemo().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Streamplots", "Streamplots", () -> new Streamplots().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Streamline Computation", "StreamlineComputation", () -> new StreamlineComputation().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "Many ways to plot images", "ImageDemo", () -> new ImageDemo().create())));
        categoryContours.add(new DefaultMutableTreeNode(new ExampleItem("Contours & Streams", "imshow(Z)", "ImshowPlot", () -> new com.marmanis.jMatplot.galleries.plot_types.arrays.ImshowPlot().create())));

        // Populate Animation examples
        categoryAnimation.add(new DefaultMutableTreeNode(new ExampleItem("Animation", "Animated Sine Wave", "SineWave", () -> new com.marmanis.jMatplot.galleries.gallery.animation.SineWave().create())));
        categoryAnimation.add(new DefaultMutableTreeNode(new ExampleItem("Animation", "Circle Animation", "SimpleAnim", () -> new com.marmanis.jMatplot.galleries.gallery.animation.SimpleAnim().create())));
        categoryAnimation.add(new DefaultMutableTreeNode(new ExampleItem("Animation", "Decay Animation", "AnimatingDecay", () -> new com.marmanis.jMatplot.galleries.gallery.animation.AnimatingDecay().create())));
        categoryAnimation.add(new DefaultMutableTreeNode(new ExampleItem("Animation", "3D Pond Ripple", "PondRipple3D", () -> new com.marmanis.jMatplot.galleries.gallery.animation.PondRipple3D().create())));
        categoryAnimation.add(new DefaultMutableTreeNode(new ExampleItem("Animation", "3D Helix Animation", "HelixAnimation3D", () -> new com.marmanis.jMatplot.galleries.gallery.animation.HelixAnimation3D().create())));

        loadUserExamples(root);
        originalRoot = root;
        tree = new JTree(root);
        tree.setRootVisible(true);
        tree.setCellRenderer(new ExampleTreeCellRenderer());
        
        // Expand the top categories
        for (int i = 0; i < tree.getRowCount(); i++) {
            tree.expandRow(i);
        }

        tree.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
            if (node == null) return;
            Object userObject = node.getUserObject();
            if (userObject instanceof ExampleItem) {
                loadExample((ExampleItem) userObject);
            }
        });

        // Add MouseListener to toggle expansion dynamically on category click
        tree.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (javax.swing.SwingUtilities.isLeftMouseButton(e)) {
                    int row = tree.getRowForLocation(e.getX(), e.getY());
                    if (row != -1) {
                        TreePath path = tree.getPathForRow(row);
                        DefaultMutableTreeNode node = (DefaultMutableTreeNode) path.getLastPathComponent();
                        if (!node.isLeaf()) {
                            if (tree.isExpanded(path)) {
                                tree.collapsePath(path);
                            } else {
                                tree.expandPath(path);
                            }
                        }
                    }
                }
            }

            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                if (e.isPopupTrigger()) {
                    showPopupMenu(e);
                }
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                if (e.isPopupTrigger()) {
                    showPopupMenu(e);
                }
            }

            private void showPopupMenu(java.awt.event.MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                int row = tree.getRowForLocation(x, y);
                if (row == -1) return;
                TreePath path = tree.getPathForRow(row);
                if (path == null) return;
                
                // Select the node on right click
                tree.setSelectionPath(path);
                
                DefaultMutableTreeNode node = (DefaultMutableTreeNode) path.getLastPathComponent();
                if (node == null || !node.isLeaf()) return;
                
                // Check if it is under a "User examples" node
                boolean isUserExample = false;
                DefaultMutableTreeNode parent = (DefaultMutableTreeNode) node.getParent();
                if (parent != null && "User examples".equals(parent.getUserObject().toString())) {
                    isUserExample = true;
                }
                
                if (isUserExample && node.getUserObject() instanceof ExampleItem) {
                    ExampleItem item = (ExampleItem) node.getUserObject();
                    
                    javax.swing.JPopupMenu popup = new javax.swing.JPopupMenu();
                    javax.swing.JMenuItem deleteItem = new javax.swing.JMenuItem("Delete Example");
                    deleteItem.addActionListener(ae -> {
                        int confirm = javax.swing.JOptionPane.showConfirmDialog(
                            GalleryExplorer.this,
                            "Are you sure you want to delete the user example '" + item.name + "'?",
                            "Confirm Delete",
                            javax.swing.JOptionPane.YES_NO_OPTION,
                            javax.swing.JOptionPane.WARNING_MESSAGE
                        );
                        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                            deleteUserExample(node, item);
                        }
                    });
                    popup.add(deleteItem);
                    popup.show(tree, x, y);
                }
            }
        });

        // Left panel with filter textfield
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBackground(new Color(245, 245, 245));
        
        JPanel filterPanel = new JPanel(new BorderLayout(5, 5));
        filterPanel.setOpaque(false);
        filterPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JLabel filterLabel = new JLabel("Filter:");
        filterLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        filterField = new JTextField();
        filterField.setPreferredSize(new java.awt.Dimension(150, 24));
        
        // Add doc listener to perform filtering on keystroke
        filterField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            private void filter() {
                String text = filterField.getText().trim();
                filterTree(text);
            }
        });
        
        filterPanel.add(filterLabel, java.awt.BorderLayout.WEST);
        filterPanel.add(filterField, java.awt.BorderLayout.CENTER);
        leftPanel.add(filterPanel, java.awt.BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(tree);
        leftPanel.add(scrollPane, java.awt.BorderLayout.CENTER);
        
        splitPane.setLeftComponent(leftPanel);

        // Plot Panel Area (Wrapper)
        JPanel plotWrapper = new JPanel(new BorderLayout());
        plotPanel = new PlotPanel(null);
        plotPanel.setBackground(defaultFigureBgColor);
        plotWrapper.add(plotPanel, BorderLayout.CENTER);

        // Toolbar for controls
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        toolbar.setBackground(new Color(245, 245, 245));
        toolbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        JButton sourceBtn = new JButton("Source Code");
        sourceBtn.setFocusable(false);
        sourceBtn.addActionListener(e -> {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
            if (node != null && node.getUserObject() instanceof ExampleItem) {
                showSourceCode((ExampleItem) node.getUserObject());
            }
        });

        JButton settingsBtn = new JButton("Settings");
        settingsBtn.setFocusable(false);
        settingsBtn.addActionListener(e -> showSettings());

        JButton printBtn = new JButton("Print...");
        printBtn.setFocusable(false);
        printBtn.addActionListener(e -> {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
            if (node != null && node.getUserObject() instanceof ExampleItem) {
                savePlotAsJpeg((ExampleItem) node.getUserObject());
            }
        });

        toolbar.add(sourceBtn);
        toolbar.add(settingsBtn);
        toolbar.add(printBtn);
        plotWrapper.add(toolbar, BorderLayout.NORTH);

        // Status bar instructions and animation controls container
        JPanel southContainer = new JPanel(new BorderLayout());
        southContainer.setOpaque(false);

        animControlPanel = createAnimationControlPanel();
        animControlPanel.setVisible(false);
        southContainer.add(animControlPanel, BorderLayout.NORTH);

        statusLabel = new JLabel(" Select an example from the tree. Drag mouse to rotate 3D. Scroll wheel / Ctrl +/- to zoom.");
        statusLabel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
        statusLabel.setPreferredSize(new Dimension(1000, 24));
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        southContainer.add(statusLabel, BorderLayout.SOUTH);

        plotWrapper.add(southContainer, BorderLayout.SOUTH);

        splitPane.setRightComponent(plotWrapper);
        add(splitPane, BorderLayout.CENTER);

        // Select first leaf node under 2D Category by default
        DefaultMutableTreeNode firstLeaf = category2D.getFirstLeaf();
        if (firstLeaf != null) {
            tree.setSelectionPath(new TreePath(firstLeaf.getPath()));
        }
    }

    private void loadExample(ExampleItem item) {
        try {
            // Stop and hide existing animation
            if (animTimer != null) {
                animTimer.stop();
            }
            currentAnimatable = null;
            currentAnimFigure = null;
            if (animControlPanel != null) {
                animControlPanel.setVisible(false);
            }

            Figure fig = item.builder.build();
            fig.setHspace(defaultSubplotsHspace);
            fig.setWspace(defaultSubplotsWspace);
            plotPanel.setFigure(fig);
            plotPanel.setBackground(defaultFigureBgColor);

            // Set up animation if figure is Animatable
            if (fig.getAnimator() != null) {
                currentAnimatable = fig.getAnimator();
                currentAnimFigure = fig;
                animTotalFrames = currentAnimatable.getFramesCount();
                animCurrentFrame = 0;

                animFrameSlider.setMaximum(animTotalFrames - 1);
                animFrameSlider.setValue(0);
                animFrameLabel.setText("Frame: 0 / " + animTotalFrames);
                animSpeedSlider.setValue(currentAnimatable.getFrameDelayMs());

                animPlayButton.setText("Play");
                animPlayButton.setBackground(new Color(0, 120, 215));

                animTimer = new Timer(currentAnimatable.getFrameDelayMs(), ae -> advanceAnimationFrame());
                animControlPanel.setVisible(true);
            }
            boolean is3D = false;
            for (Axes ax : fig.getAxes()) {
                if (ax instanceof Axes3D) {
                    is3D = true;
                    break;
                }
            }

            for (Axes ax : fig.getAxes()) {
                if (ax instanceof PolarAxes) {
                    PolarAxes pax = (PolarAxes) ax;
                    pax.setTitleFontName(defaultTitleFontNamePiePolar);
                    pax.setTitleFontSize(defaultTitleFontSizePiePolar);
                    pax.setTitleFontColor(defaultTitleFontColorPiePolar);
                    pax.setTitlePadding(defaultTitlePaddingPiePolar);

                    pax.setThetaFontName(defaultLabelFontNamePiePolar);
                    pax.setThetaFontSize(defaultLabelFontSizePiePolar);
                    pax.setThetaFontColor(defaultLabelFontColorPiePolar);
                    pax.setLabelPadding(defaultLabelPaddingPiePolar);

                    pax.setRTicksFontName(defaultRadialTicksFontNamePiePolar);
                    pax.setRTicksFontSize(defaultRadialTicksFontSizePiePolar);
                    pax.setRTicksFontColor(defaultRadialTicksFontColorPiePolar);
                } else if ("Pie and Polar Charts".equals(item.category)) {
                    ax.setTitleFontName(defaultTitleFontNamePiePolar);
                    ax.setTitleFontSize(defaultTitleFontSizePiePolar);
                    ax.setTitleFontColor(defaultTitleFontColorPiePolar);
                    ax.setTitlePadding(defaultTitlePaddingPiePolar);

                    ax.setLabelFontName(defaultLabelFontNamePiePolar);
                    ax.setLabelFontSize(defaultLabelFontSizePiePolar);
                    ax.setLabelFontColor(defaultLabelFontColorPiePolar);
                    ax.setLabelPadding(defaultLabelPaddingPiePolar);

                    for (Artist a : ax.getArtists()) {
                        if (a instanceof Pie) {
                            Pie pie = (Pie) a;
                            pie.setLabelFontName(defaultLabelFontNamePiePolar);
                            pie.setLabelFontSize(defaultLabelFontSizePiePolar);
                            pie.setLabelFontColor(defaultLabelFontColorPiePolar);
                            pie.setLabelPadding(defaultLabelPaddingPiePolar);
                            pie.setPctFontName(defaultLabelFontNamePiePolar);
                            pie.setPctFontSize(defaultLabelFontSizePiePolar);
                        }
                    }
                } else if (is3D) {
                    // Apply Typography 3D settings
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
                } else {
                    // Apply Typography 2D settings
                    ax.setTitleFontName(defaultTitleFontName2D);
                    ax.setTitleFontSize(defaultTitleFontSize2D);
                    ax.setTitleFontColor(defaultTitleFontColor2D);
                    ax.setTitlePadding(defaultTitlePadding2D);

                    ax.setLabelFontName(defaultLabelFontName2D);
                    ax.setLabelFontSize(defaultLabelFontSize2D);
                    ax.setLabelFontColor(defaultLabelFontColor2D);
                    ax.setLabelPadding(defaultLabelPadding2D);

                    ax.setXTicksFontName(defaultXTicksFontName2D);
                    ax.setXTicksFontSize(defaultXTicksFontSize2D);
                    ax.setXTicksFontColor(defaultXTicksFontColor2D);
                    ax.setXTicksPadding(defaultXTicksPadding2D);

                    ax.setYTicksFontName(defaultYTicksFontName2D);
                    ax.setYTicksFontSize(defaultYTicksFontSize2D);
                    ax.setYTicksFontColor(defaultYTicksFontColor2D);
                    ax.setYTicksPadding(defaultYTicksPadding2D);
                }

                // Apply Legend typography settings
                ax.setLegendFontName(defaultLegendFontName);
                ax.setLegendFontSize(defaultLegendFontSize);
                ax.setLegendFontColor(defaultLegendFontColor);

                // Apply general zoom/scale factor
                ax.setScaleFactor(defaultScaleFactor);

                // Apply per-axis grids, ticks, and lines settings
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

                if (is3D) {
                    ax.setShowGridZ(defaultShowGridZ);
                    ax.setShowMinorTicksZ(defaultShowMinorTicksZ);
                    ax.setShowMinorGridZ(defaultShowMinorGridZ);
                    ax.setMajorTickWidthZ(defaultMajorTickWidthZ);
                    ax.setMinorTickWidthZ(defaultMinorTickWidthZ);
                    ax.setMajorGridWidthZ(defaultMajorGridWidthZ);
                    ax.setMajorGridStyleZ(defaultMajorGridStyleZ);
                    ax.setMinorGridWidthZ(defaultMinorGridWidthZ);
                    ax.setMinorGridStyleZ(defaultMinorGridStyleZ);
                } else {
                    ax.setShowGridZ(false);
                }

                if (ax instanceof Axes3D) {
                    Axes3D ax3d = (Axes3D) ax;
                    // Apply 3D-specific properties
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
            if (is3D) {
                statusLabel.setText(" [3D Mode] Drag inside: Pan | Drag outside: Rotate | Ctrl + Scroll: Resize Viewport | Scroll / Ctrl +/-: Zoom Plot");
            } else {
                statusLabel.setText(" [2D Mode] Drag inside: Pan | Ctrl + Scroll: Resize Viewport | Scroll / Ctrl +/-: Zoom Plot");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading example: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // ─── Source-code viewer/editor: syntax highlighting + theming ────────────

    /** Immutable colour palette for the Java source viewer/editor, one per theme. */
    private static final class CodePalette {
        final Color background, defaultText, keyword, string, comment, javadoc, number, annotation, caret, selection;

        CodePalette(Color background, Color defaultText, Color keyword, Color string,
                    Color comment, Color javadoc, Color number, Color annotation, Color caret, Color selection) {
            this.background = background;
            this.defaultText = defaultText;
            this.keyword = keyword;
            this.string = string;
            this.comment = comment;
            this.javadoc = javadoc;
            this.number = number;
            this.annotation = annotation;
            this.caret = caret;
            this.selection = selection;
        }

        /** Light theme (IntelliJ-light inspired). */
        static CodePalette light() {
            return new CodePalette(
                new Color(0xFFFFFF), new Color(0x1E1E1E), new Color(0x0033B3),
                new Color(0x067D17), new Color(0x8C8C8C), new Color(0xCC6600), new Color(0x1750EB),
                new Color(0x9E880D), new Color(0x1E1E1E), new Color(0xADD6FF));
        }

        /** Dark theme (Darcula inspired). */
        static CodePalette dark() {
            return new CodePalette(
                new Color(0x2B2B2B), new Color(0xA9B7C6), new Color(0xCC7832),
                new Color(0x6A8759), new Color(0x808080), new Color(0x629755), new Color(0x6897BB),
                new Color(0xBBB529), new Color(0xFFFFFF), new Color(0x214283));
        }
    }

    private static final String JAVA_KEYWORDS =
          "abstract|assert|boolean|break|byte|case|catch|char|class|const|continue|default|do|double|"
        + "else|enum|extends|final|finally|float|for|goto|if|implements|import|instanceof|int|interface|"
        + "long|native|new|package|private|protected|public|return|short|static|strictfp|super|switch|"
        + "synchronized|this|throw|throws|transient|try|void|volatile|while|var|record|sealed|permits|"
        + "yield|true|false|null";

    /**
     * Single ordered-alternation scanner for Java tokens. Because {@link Matcher#find}
     * matches left-to-right and comments/strings appear first in the alternation, a
     * keyword or number lying inside a comment or string is consumed by that region
     * first and never mis-highlighted.
     */
    private static final Pattern JAVA_TOKENS = Pattern.compile(
          "(?<javadoc>/\\*\\*[\\s\\S]*?\\*/)"
        + "|(?<comment>/\\*[\\s\\S]*?\\*/|//[^\\n]*)"
        + "|(?<string>\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*')"
        + "|(?<annotation>@\\w+)"
        + "|(?<number>\\b(?:0[xX][0-9A-Fa-f_]+|\\d[\\d_]*\\.?[\\d_]*(?:[eE][+-]?\\d+)?[fFdDlL]?)\\b)"
        + "|(?<keyword>\\b(?:" + JAVA_KEYWORDS + ")\\b)");

    /**
     * Build a code pane with Java syntax highlighting. The pane does not line-wrap
     * (so long lines scroll horizontally, like the previous JTextArea), and, when
     * editable, re-highlights itself after each edit.
     *
     * @param code     initial source text
     * @param editable whether the pane is editable
     * @param palette  single-element holder for the active palette (so a later theme
     *                 toggle re-highlights against the current colours)
     */
    private JTextPane createCodePane(String code, boolean editable, CodePalette[] palette) {
        JTextPane pane = new JTextPane() {
            @Override
            public boolean getScrollableTracksViewportWidth() {
                // Disable line wrapping: only track the viewport when content is narrower.
                Component parent = getParent();
                return parent == null || getUI().getPreferredSize(this).width <= parent.getSize().width;
            }
        };
        pane.setEditable(editable);
        pane.setText(code);
        pane.setFont(new Font("Monospaced", Font.PLAIN, 13));
        pane.setCaretPosition(0);
        applyCodeTheme(pane, palette[0]);

        if (editable) {
            pane.getDocument().addDocumentListener(new DocumentListener() {
                private boolean scheduled = false;
                private void schedule() {
                    if (scheduled) return;
                    scheduled = true;
                    SwingUtilities.invokeLater(() -> {
                        scheduled = false;
                        highlightJava(pane, palette[0]);
                    });
                }
                @Override public void insertUpdate(DocumentEvent e) { schedule(); }
                @Override public void removeUpdate(DocumentEvent e) { schedule(); }
                @Override public void changedUpdate(DocumentEvent e) { /* attribute-only: ignore to avoid loops */ }
            });
        }
        return pane;
    }

    /** Apply a palette's chrome (background, caret, selection) and re-highlight. */
    private void applyCodeTheme(JTextPane pane, CodePalette p) {
        pane.setBackground(p.background);
        pane.setCaretColor(p.caret);
        pane.setSelectionColor(p.selection);
        highlightJava(pane, p);
    }

    /** Recolour the entire document according to the palette. */
    private void highlightJava(JTextPane pane, CodePalette p) {
        StyledDocument doc = pane.getStyledDocument();
        String text;
        try {
            text = doc.getText(0, doc.getLength());
        } catch (BadLocationException ex) {
            return;
        }

        SimpleAttributeSet def = codeAttr(p.defaultText, false, false);
        doc.setCharacterAttributes(0, text.length(), def, true);

        SimpleAttributeSet kw  = codeAttr(p.keyword, true, false);
        SimpleAttributeSet str = codeAttr(p.string, false, false);
        SimpleAttributeSet com = codeAttr(p.comment, false, true);
        SimpleAttributeSet jdoc = codeAttr(p.javadoc, false, true);
        SimpleAttributeSet num = codeAttr(p.number, false, false);
        SimpleAttributeSet ann = codeAttr(p.annotation, false, false);

        Matcher m = JAVA_TOKENS.matcher(text);
        while (m.find()) {
            SimpleAttributeSet a = null;
            if (m.group("javadoc") != null)         a = jdoc;
            else if (m.group("comment") != null)    a = com;
            else if (m.group("string") != null)     a = str;
            else if (m.group("annotation") != null) a = ann;
            else if (m.group("number") != null)     a = num;
            else if (m.group("keyword") != null)    a = kw;
            if (a != null) {
                doc.setCharacterAttributes(m.start(), m.end() - m.start(), a, false);
            }
        }
    }

    private static SimpleAttributeSet codeAttr(Color color, boolean bold, boolean italic) {
        SimpleAttributeSet a = new SimpleAttributeSet();
        StyleConstants.setForeground(a, color);
        if (bold) StyleConstants.setBold(a, true);
        if (italic) StyleConstants.setItalic(a, true);
        return a;
    }

    private String getSourceCodePath(ExampleItem item) {
        if (item.builder instanceof DynamicClassBuilder) {
            return ((DynamicClassBuilder) item.builder).getJavaFilePath();
        }
        String baseDir = "src/main/java/com/marmanis/jMatplot/";
        if ("ImshowPlot".equals(item.className)) {
            return baseDir + "galleries/plot_types/arrays/ImshowPlot.java";
        }
        if ("Lines, Bars, and Markers".equals(item.category)) {
            return baseDir + "galleries/gallery/lines_bars_and_markers/" + item.className + ".java";
        } else if ("Pie and Polar Charts".equals(item.category)) {
            return baseDir + "examples/Pie+PolarCharts/" + item.className + ".java";
        } else if ("Contours & Streams".equals(item.category)) {
            return baseDir + "galleries/gallery/images_contours_and_fields/" + item.className + ".java";
        } else if ("Animation".equals(item.category)) {
            return baseDir + "galleries/gallery/animation/" + item.className + ".java";
        } else {
            return baseDir + "examples/3D/" + item.className + ".java";
        }
    }

    private void showSourceCode(ExampleItem item) {
        String path = getSourceCodePath(item);
        File file = new File(path);
        String code = "";
        if (file.exists()) {
            try {
                code = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
            } catch (Exception e) {
                code = "Error reading source file: " + e.getMessage();
            }
        } else {
            code = "Source file not found at:\n" + file.getAbsolutePath();
        }

        JDialog dialog = new JDialog(this, "Source Code - " + item.name, true);
        dialog.setSize(800, 600);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        final CodePalette[] palette = { darkCodeTheme ? CodePalette.dark() : CodePalette.light() };
        JTextPane textArea = createCodePane(code, false, palette);

        JScrollPane scroll = new JScrollPane(textArea);
        scroll.getViewport().setBackground(palette[0].background);
        dialog.add(scroll, BorderLayout.CENTER);

        JToggleButton themeBtn = new JToggleButton(darkCodeTheme ? "Light theme" : "Dark theme", darkCodeTheme);
        themeBtn.addActionListener(e -> {
            darkCodeTheme = !darkCodeTheme;
            palette[0] = darkCodeTheme ? CodePalette.dark() : CodePalette.light();
            applyCodeTheme(textArea, palette[0]);
            scroll.getViewport().setBackground(palette[0].background);
            themeBtn.setText(darkCodeTheme ? "Light theme" : "Dark theme");
        });

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dialog.dispose());
        JButton cloneBtn = new JButton(item.builder instanceof DynamicClassBuilder ? "Edit" : "Clone");
        cloneBtn.setEnabled(file.exists());
        final String finalCode = code;
        cloneBtn.addActionListener(e -> {
            dialog.dispose();
            showClonedEditor(item, finalCode);
        });

        JPanel bp = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bp.add(cloneBtn);
        bp.add(closeBtn);

        JPanel south = new JPanel(new BorderLayout());
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT));
        left.add(themeBtn);
        south.add(left, BorderLayout.WEST);
        south.add(bp, BorderLayout.EAST);
        dialog.add(south, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void showClonedEditor(ExampleItem item, String originalCode) {
        final boolean isUserExample = item.builder instanceof DynamicClassBuilder;
        String simpleName = item.className;
        int lastDot = simpleName.lastIndexOf('.');
        if (lastDot != -1) {
            simpleName = simpleName.substring(lastDot + 1);
        }

        final String origSimpleName = simpleName;
        final String[] currentClassName = {isUserExample ? origSimpleName : "CopyOf" + origSimpleName};
        final String[] existingJavaPath = {isUserExample ? ((DynamicClassBuilder) item.builder).getJavaFilePath() : null};

        // Prepare cloned code by replacing class name only if NOT user example
        String clonedCode = originalCode;
        if (!isUserExample) {
            clonedCode = clonedCode.replace("class " + origSimpleName, "class " + currentClassName[0]);
            clonedCode = clonedCode.replace("public " + origSimpleName + "(", "public " + currentClassName[0] + "(");
            clonedCode = clonedCode.replace("private " + origSimpleName + "(", "private " + currentClassName[0] + "(");
            clonedCode = clonedCode.replace("protected " + origSimpleName + "(", "protected " + currentClassName[0] + "(");
        }

        JDialog cloneDialog = new JDialog(this, (isUserExample ? "Edit Code - " : "Edit Cloned Code - ") + currentClassName[0], false);
        cloneDialog.setSize(800, 600);
        cloneDialog.setLocationRelativeTo(this);
        cloneDialog.setLayout(new BorderLayout());

        final CodePalette[] palette = { darkCodeTheme ? CodePalette.dark() : CodePalette.light() };
        JTextPane editorArea = createCodePane(clonedCode, true, palette);

        JScrollPane scrollPane = new JScrollPane(editorArea);
        scrollPane.getViewport().setBackground(palette[0].background);
        cloneDialog.add(scrollPane, BorderLayout.CENTER);

        JPanel bp = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton runBtn = new JButton("Run");
        JButton saveBtn = new JButton("Save");
        JButton saveAsBtn = isUserExample ? new JButton("Save as ...") : null;
        JButton closeBtn = new JButton("Close");

        JToggleButton themeBtn = new JToggleButton(darkCodeTheme ? "Light theme" : "Dark theme", darkCodeTheme);
        themeBtn.addActionListener(e -> {
            darkCodeTheme = !darkCodeTheme;
            palette[0] = darkCodeTheme ? CodePalette.dark() : CodePalette.light();
            applyCodeTheme(editorArea, palette[0]);
            scrollPane.getViewport().setBackground(palette[0].background);
            themeBtn.setText(darkCodeTheme ? "Light theme" : "Dark theme");
        });

        bp.add(runBtn);
        bp.add(saveBtn);
        if (saveAsBtn != null) {
            bp.add(saveAsBtn);
        }
        bp.add(closeBtn);

        JPanel south = new JPanel(new BorderLayout());
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT));
        left.add(themeBtn);
        south.add(left, BorderLayout.WEST);
        south.add(bp, BorderLayout.EAST);
        cloneDialog.add(south, BorderLayout.SOUTH);

        closeBtn.addActionListener(e -> cloneDialog.dispose());

        // Save as logic helper
        Runnable performSaveAs = () -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Cloned Java Source File");
            fileChooser.setSelectedFile(new File(currentClassName[0] + ".java"));
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Java Files (*.java)", "java"));
            int userSelection = fileChooser.showSaveDialog(cloneDialog);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                String path = fileToSave.getAbsolutePath();
                if (!path.endsWith(".java")) {
                    fileToSave = new File(path + ".java");
                }

                String fileName = fileToSave.getName();
                String newClassName = fileName.substring(0, fileName.lastIndexOf('.'));

                String editorText = editorArea.getText();
                String oldClassName = currentClassName[0];
                java.util.regex.Pattern classPattern = java.util.regex.Pattern.compile("class\\s+(\\w+)");
                java.util.regex.Matcher classMatcher = classPattern.matcher(editorText);
                if (classMatcher.find()) {
                    oldClassName = classMatcher.group(1);
                }

                editorText = editorText.replace("class " + oldClassName, "class " + newClassName);
                editorText = editorText.replace("public " + oldClassName + "(", "public " + newClassName + "(");
                editorText = editorText.replace("private " + oldClassName + "(", "private " + newClassName + "(");
                editorText = editorText.replace("protected " + oldClassName + "(", "protected " + newClassName + "(");

                editorArea.setText(editorText);
                currentClassName[0] = newClassName;
                existingJavaPath[0] = fileToSave.getAbsolutePath();
                cloneDialog.setTitle("Edit Cloned Code - " + currentClassName[0]);

                try (java.io.FileWriter fw = new java.io.FileWriter(fileToSave)) {
                    fw.write(editorText);
                    JOptionPane.showMessageDialog(cloneDialog, "File saved successfully to:\n" + fileToSave.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);

                    DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                    if (selectedNode != null) {
                        DefaultMutableTreeNode userExamplesNode = null;
                        DefaultMutableTreeNode categoryNode = null;

                        if ("User examples".equals(selectedNode.getUserObject().toString())) {
                            userExamplesNode = selectedNode;
                            categoryNode = (DefaultMutableTreeNode) userExamplesNode.getParent();
                        } else if (selectedNode.getParent() != null && "User examples".equals(selectedNode.getParent().toString())) {
                            userExamplesNode = (DefaultMutableTreeNode) selectedNode.getParent();
                            categoryNode = (DefaultMutableTreeNode) userExamplesNode.getParent();
                        } else {
                            categoryNode = (DefaultMutableTreeNode) selectedNode.getParent();
                        }

                        if (categoryNode != null) {
                            String parentName = categoryNode.getUserObject().toString();

                            if (userExamplesNode == null) {
                                for (int i = 0; i < categoryNode.getChildCount(); i++) {
                                    DefaultMutableTreeNode child = (DefaultMutableTreeNode) categoryNode.getChildAt(i);
                                    if ("User examples".equals(child.getUserObject())) {
                                        userExamplesNode = child;
                                        break;
                                    }
                                }
                            }
                            if (userExamplesNode == null) {
                                userExamplesNode = new DefaultMutableTreeNode("User examples");
                                categoryNode.add(userExamplesNode);
                            }

                            boolean alreadyAdded = false;
                            for (int i = 0; i < userExamplesNode.getChildCount(); i++) {
                                DefaultMutableTreeNode child = (DefaultMutableTreeNode) userExamplesNode.getChildAt(i);
                                if (child.getUserObject() instanceof ExampleItem) {
                                    ExampleItem existingItem = (ExampleItem) child.getUserObject();
                                    if (newClassName.equals(existingItem.name)) {
                                        alreadyAdded = true;
                                        break;
                                    }
                                }
                            }

                            if (!alreadyAdded) {
                                ExampleItem clonedItem = new ExampleItem(
                                    item.category,
                                    newClassName,
                                    newClassName,
                                    new DynamicClassBuilder(System.getProperty("user.dir") + "/target/dynamic_classes", newClassName, fileToSave.getAbsolutePath())
                                );
                                userExamplesNode.add(new DefaultMutableTreeNode(clonedItem));

                                ((javax.swing.tree.DefaultTreeModel) tree.getModel()).reload(categoryNode);
                                tree.expandPath(new TreePath(userExamplesNode.getPath()));
                            }

                            registerUserExample(parentName, newClassName, fileToSave.getAbsolutePath(), item.category);
                        }
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(cloneDialog, "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };

        saveBtn.addActionListener(e -> {
            if (isUserExample && existingJavaPath[0] != null) {
                File fileToSave = new File(existingJavaPath[0]);
                String editorText = editorArea.getText();

                String oldClassName = currentClassName[0];
                java.util.regex.Pattern classPattern = java.util.regex.Pattern.compile("class\\s+(\\w+)");
                java.util.regex.Matcher classMatcher = classPattern.matcher(editorText);
                if (classMatcher.find()) {
                    currentClassName[0] = classMatcher.group(1);
                }

                try (java.io.FileWriter fw = new java.io.FileWriter(fileToSave)) {
                    fw.write(editorText);
                    JOptionPane.showMessageDialog(cloneDialog, "File saved successfully to:\n" + fileToSave.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(cloneDialog, "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                performSaveAs.run();
            }
        });

        if (saveAsBtn != null) {
            saveAsBtn.addActionListener(e -> performSaveAs.run());
        }

        runBtn.addActionListener(e -> {
            try {
                // Find actual class name currently in the editor
                String editorText = editorArea.getText();
                String oldClassName = currentClassName[0];
                java.util.regex.Pattern classPattern = java.util.regex.Pattern.compile("class\\s+(\\w+)");
                java.util.regex.Matcher classMatcher = classPattern.matcher(editorText);
                if (classMatcher.find()) {
                    oldClassName = classMatcher.group(1);
                }
                currentClassName[0] = oldClassName;

                // Write current code to a temporary directory in target
                File tempDir = new File(System.getProperty("user.dir") + "/target/dynamic_classes");
                tempDir.mkdirs();
                File javaFile = new File(tempDir, currentClassName[0] + ".java");
                try (java.io.FileWriter fw = new java.io.FileWriter(javaFile)) {
                    fw.write(editorArea.getText());
                }

                javax.tools.JavaCompiler compiler = javax.tools.ToolProvider.getSystemJavaCompiler();
                if (compiler == null) {
                    throw new Exception("System Java Compiler not available. Make sure you are running JMatplot with a JDK (not a JRE).");
                }

                javax.tools.DiagnosticCollector<javax.tools.JavaFileObject> diagnostics = new javax.tools.DiagnosticCollector<>();
                javax.tools.StandardJavaFileManager fileManager = compiler.getStandardFileManager(diagnostics, null, null);
                Iterable<? extends javax.tools.JavaFileObject> compilationUnits = fileManager.getJavaFileObjectsFromFiles(java.util.Arrays.asList(javaFile));

                List<String> options = java.util.Arrays.asList("-classpath", System.getProperty("java.class.path"), "-d", tempDir.getAbsolutePath());
                javax.tools.JavaCompiler.CompilationTask task = compiler.getTask(null, fileManager, diagnostics, options, null, compilationUnits);
                boolean success = task.call();
                fileManager.close();

                if (!success) {
                    StringBuilder sb = new StringBuilder("Compilation Failed:\n");
                    for (javax.tools.Diagnostic<? extends javax.tools.JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
                        sb.append(String.format("Line %d: %s\n", diagnostic.getLineNumber(), diagnostic.getMessage(null)));
                    }
                    throw new Exception(sb.toString());
                }

                // Parse package if any
                String packageName = "";
                java.util.regex.Pattern pkgPattern = java.util.regex.Pattern.compile("^\\s*package\\s+([^;\\s]+)\\s*;", java.util.regex.Pattern.MULTILINE);
                java.util.regex.Matcher pkgMatcher = pkgPattern.matcher(editorArea.getText());
                if (pkgMatcher.find()) {
                    packageName = pkgMatcher.group(1);
                }
                String fullyQualifiedName = packageName.isEmpty() ? currentClassName[0] : packageName + "." + currentClassName[0];

                java.net.URL[] urls = new java.net.URL[]{tempDir.toURI().toURL()};
                // Use a URLClassLoader that delegates to the parent classloader
                try (java.net.URLClassLoader classLoader = new java.net.URLClassLoader(urls, GalleryExplorer.class.getClassLoader())) {
                    Class<?> clazz = classLoader.loadClass(fullyQualifiedName);
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    Figure fig = null;
                    if (instance instanceof FigureBuilder) {
                        fig = ((FigureBuilder) instance).build();
                    } else {
                        java.lang.reflect.Method method = null;
                        try {
                            method = clazz.getMethod("createFigure");
                        } catch (NoSuchMethodException e1) {
                            try {
                                method = clazz.getMethod("build");
                            } catch (NoSuchMethodException e2) {
                                try {
                                    method = clazz.getMethod("createPlot");
                                } catch (NoSuchMethodException e3) {
                                    // ignore
                                }
                            }
                        }
                        if (method != null) {
                            if (java.lang.reflect.Modifier.isStatic(method.getModifiers())) {
                                fig = (Figure) method.invoke(null);
                            } else {
                                fig = (Figure) method.invoke(instance);
                            }
                        }
                    }

                    if (fig != null) {

                        // Apply current settings
                        fig.setHspace(defaultSubplotsHspace);
                        fig.setWspace(defaultSubplotsWspace);

                        boolean is3D = false;
                        for (Axes ax : fig.getAxes()) {
                            if (ax instanceof Axes3D) {
                                is3D = true;
                                break;
                            }
                        }

                        for (Axes ax : fig.getAxes()) {
                            if (ax instanceof PolarAxes) {
                                PolarAxes pax = (PolarAxes) ax;
                                pax.setTitleFontName(defaultTitleFontNamePiePolar);
                                pax.setTitleFontSize(defaultTitleFontSizePiePolar);
                                pax.setTitleFontColor(defaultTitleFontColorPiePolar);
                                pax.setTitlePadding(defaultTitlePaddingPiePolar);

                                pax.setThetaFontName(defaultLabelFontNamePiePolar);
                                pax.setThetaFontSize(defaultLabelFontSizePiePolar);
                                pax.setThetaFontColor(defaultLabelFontColorPiePolar);
                                pax.setLabelPadding(defaultLabelPaddingPiePolar);

                                pax.setRTicksFontName(defaultRadialTicksFontNamePiePolar);
                                pax.setRTicksFontSize(defaultRadialTicksFontSizePiePolar);
                                pax.setRTicksFontColor(defaultRadialTicksFontColorPiePolar);
                            }

                            for (Artist a : ax.getArtists()) {
                                if (a instanceof Pie) {
                                    Pie pie = (Pie) a;
                                    pie.setLabelFontName(defaultLabelFontNamePiePolar);
                                    pie.setLabelFontSize(defaultLabelFontSizePiePolar);
                                    pie.setLabelFontColor(defaultLabelFontColorPiePolar);
                                    pie.setLabelPadding(defaultLabelPaddingPiePolar);
                                    pie.setPctFontName(defaultLabelFontNamePiePolar);
                                    pie.setPctFontSize(defaultLabelFontSizePiePolar);
                                }
                            }

                            if (is3D) {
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
                            } else if (packageName.contains("pie_and_polar_charts") || packageName.contains("Pie+PolarCharts")) {
                                ax.setTitleFontName(defaultTitleFontNamePiePolar);
                                ax.setTitleFontSize(defaultTitleFontSizePiePolar);
                                ax.setTitleFontColor(defaultTitleFontColorPiePolar);
                                ax.setTitlePadding(defaultTitlePaddingPiePolar);

                                ax.setLabelFontName(defaultLabelFontNamePiePolar);
                                ax.setLabelFontSize(defaultLabelFontSizePiePolar);
                                ax.setLabelFontColor(defaultLabelFontColorPiePolar);
                                ax.setLabelPadding(defaultLabelPaddingPiePolar);
                            } else {
                                ax.setTitleFontName(defaultTitleFontName2D);
                                ax.setTitleFontSize(defaultTitleFontSize2D);
                                ax.setTitleFontColor(defaultTitleFontColor2D);
                                ax.setTitlePadding(defaultTitlePadding2D);

                                ax.setLabelFontName(defaultLabelFontName2D);
                                ax.setLabelFontSize(defaultLabelFontSize2D);
                                ax.setLabelFontColor(defaultLabelFontColor2D);
                                ax.setLabelPadding(defaultLabelPadding2D);

                                ax.setXTicksFontName(defaultXTicksFontName2D);
                                ax.setXTicksFontSize(defaultXTicksFontSize2D);
                                ax.setXTicksFontColor(defaultXTicksFontColor2D);
                                ax.setXTicksPadding(defaultXTicksPadding2D);

                                ax.setYTicksFontName(defaultYTicksFontName2D);
                                ax.setYTicksFontSize(defaultYTicksFontSize2D);
                                ax.setYTicksFontColor(defaultYTicksFontColor2D);
                                ax.setYTicksPadding(defaultYTicksPadding2D);
                            }

                            ax.setScaleFactor(defaultScaleFactor);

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

                            if (is3D) {
                                ax.setShowGridZ(defaultShowGridZ);
                                ax.setShowMinorTicksZ(defaultShowMinorTicksZ);
                                ax.setShowMinorGridZ(defaultShowMinorGridZ);
                                ax.setMajorTickWidthZ(defaultMajorTickWidthZ);
                                ax.setMinorTickWidthZ(defaultMinorTickWidthZ);
                                ax.setMajorGridWidthZ(defaultMajorGridWidthZ);
                                ax.setMajorGridStyleZ(defaultMajorGridStyleZ);
                                ax.setMinorGridWidthZ(defaultMinorGridWidthZ);
                                ax.setMinorGridStyleZ(defaultMinorGridStyleZ);
                            } else {
                                ax.setShowGridZ(false);
                            }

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

                            // Apply Legend typography settings
                            ax.setLegendFontName(defaultLegendFontName);
                            ax.setLegendFontSize(defaultLegendFontSize);
                            ax.setLegendFontColor(defaultLegendFontColor);
                        }

                        plotPanel.setFigure(fig);
                        plotPanel.repaint();
                        JOptionPane.showMessageDialog(cloneDialog, "Compilation successful! New figure displayed.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        throw new Exception("Compiled class does not implement FigureBuilder and has no public createFigure(), build(), or createPlot() method returning a Figure.");
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(cloneDialog, "Error: " + ex.getMessage(), "Execution Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cloneDialog.setVisible(true);
    }

    private boolean isDirtySettings(
        JSpinner elevSpinner, JSpinner azimSpinner, JComboBox<String> projCombo,
        JSpinner distSpinner, JSpinner padSpinner, JSpinner zoomSpinner,
        JSpinner subplotsHspaceSpinner, JSpinner subplotsWspaceSpinner,
        JButton figBgBtn, JButton wallBgBtn, JButton gridColorBtn,
        JCheckBox shadingCheck, JSpinner ambientSpinner,
        JCheckBox gridXCheck, JCheckBox minorTicksXCheck, JCheckBox minorGridXCheck, JSpinner majorTickWidthXSpinner, JSpinner minorTickWidthXSpinner, JSpinner majorGridWidthXSpinner, JComboBox<String> majorGridStyleXCombo, JSpinner minorGridWidthXSpinner, JComboBox<String> minorGridStyleXCombo,
        JCheckBox gridYCheck, JCheckBox minorTicksYCheck, JCheckBox minorGridYCheck, JSpinner majorTickWidthYSpinner, JSpinner minorTickWidthYSpinner, JSpinner majorGridWidthYSpinner, JComboBox<String> majorGridStyleYCombo, JSpinner minorGridWidthYSpinner, JComboBox<String> minorGridStyleYCombo,
        JCheckBox gridZCheck, JCheckBox minorTicksZCheck, JCheckBox minorGridZCheck, JSpinner majorTickWidthZSpinner, JSpinner minorTickWidthZSpinner, JSpinner majorGridWidthZSpinner, JComboBox<String> majorGridStyleZCombo, JSpinner minorGridWidthZSpinner, JComboBox<String> minorGridStyleZCombo,
        JComboBox<String> titleFontCombo2D, JSpinner titleSizeSpinner2D, JButton titleColorBtn2D, JSpinner titlePadSpinner2D,
        JComboBox<String> labelFontCombo2D, JSpinner labelSizeSpinner2D, JButton labelColorBtn2D, JSpinner labelPadSpinner2D,
        JComboBox<String> xTicksFontCombo2D, JSpinner xTicksSizeSpinner2D, JButton xTicksColorBtn2D, JSpinner xTicksPadSpinner2D,
        JComboBox<String> yInheritCombo2D, JComboBox<String> yTicksFontCombo2D, JSpinner yTicksSizeSpinner2D, JButton yTicksColorBtn2D, JSpinner yTicksPadSpinner2D,
        JComboBox<String> titleFontCombo3D, JSpinner titleSizeSpinner3D, JButton titleColorBtn3D, JSpinner titlePadSpinner3D,
        JComboBox<String> labelFontCombo3D, JSpinner labelSizeSpinner3D, JButton labelColorBtn3D, JSpinner labelPadSpinner3D,
        JComboBox<String> xTicksFontCombo3D, JSpinner xTicksSizeSpinner3D, JButton xTicksColorBtn3D, JSpinner xTicksPadSpinner3D,
        JComboBox<String> yInheritCombo3D, JComboBox<String> yTicksFontCombo3D, JSpinner yTicksSizeSpinner3D, JButton yTicksColorBtn3D, JSpinner yTicksPadSpinner3D,
        JComboBox<String> zInheritCombo3D, JComboBox<String> zTicksFontCombo3D, JSpinner zTicksSizeSpinner3D, JButton zTicksColorBtn3D, JSpinner zTicksPadSpinner3D,
        JComboBox<String> titleFontComboPiePolar, JSpinner titleSizeSpinnerPiePolar, JButton titleColorBtnPiePolar, JSpinner titlePadSpinnerPiePolar,
        JComboBox<String> labelFontComboPiePolar, JSpinner labelSizeSpinnerPiePolar, JButton labelColorBtnPiePolar, JSpinner labelPadSpinnerPiePolar,
        JComboBox<String> radialTicksFontComboPiePolar, JSpinner radialTicksSizeSpinnerPiePolar, JButton radialTicksColorBtnPiePolar, JSpinner radialTicksPadSpinnerPiePolar,
        JComboBox<String> legendFontCombo, JSpinner legendFontSizeSpinner, JButton legendFontColorBtn
    ) {
        if (!Double.valueOf(defaultElevation).equals(elevSpinner.getValue())) return true;
        if (!Double.valueOf(defaultAzimuth).equals(azimSpinner.getValue())) return true;
        if (!defaultProjType.equals(projCombo.getSelectedItem())) return true;
        if (!Double.valueOf(defaultCameraDistance).equals(distSpinner.getValue())) return true;
        if (!Double.valueOf(defaultPaddingPercent).equals(padSpinner.getValue())) return true;
        if (!Double.valueOf(defaultScaleFactor).equals(zoomSpinner.getValue())) return true;
        if (!Double.valueOf(defaultSubplotsHspace).equals(subplotsHspaceSpinner.getValue())) return true;
        if (!Double.valueOf(defaultSubplotsWspace).equals(subplotsWspaceSpinner.getValue())) return true;

        if (!defaultFigureBgColor.equals(figBgBtn.getBackground())) return true;
        if (!defaultWallColor.equals(wallBgBtn.getBackground())) return true;
        if (!defaultGridColor.equals(gridColorBtn.getBackground())) return true;

        if (defaultDiffuseShading != shadingCheck.isSelected()) return true;
        if (!Double.valueOf(defaultAmbientLight).equals(ambientSpinner.getValue())) return true;

        // X Axis dirty check
        if (defaultShowGridX != gridXCheck.isSelected()) return true;
        if (gridXCheck.isSelected()) {
            if (defaultShowMinorTicksX != minorTicksXCheck.isSelected()) return true;
            if (defaultShowMinorGridX != minorGridXCheck.isSelected()) return true;
            if (!Double.valueOf(defaultMajorTickWidthX).equals(majorTickWidthXSpinner.getValue())) return true;
            if (!Double.valueOf(defaultMinorTickWidthX).equals(minorTickWidthXSpinner.getValue())) return true;
            if (!Double.valueOf(defaultMajorGridWidthX).equals(majorGridWidthXSpinner.getValue())) return true;
            if (!defaultMajorGridStyleX.equals(majorGridStyleXCombo.getSelectedItem())) return true;
            if (!Double.valueOf(defaultMinorGridWidthX).equals(minorGridWidthXSpinner.getValue())) return true;
            if (!defaultMinorGridStyleX.equals(minorGridStyleXCombo.getSelectedItem())) return true;
        }

        // Y Axis dirty check
        if (defaultShowGridY != gridYCheck.isSelected()) return true;
        if (gridYCheck.isSelected()) {
            if (defaultShowMinorTicksY != minorTicksYCheck.isSelected()) return true;
            if (defaultShowMinorGridY != minorGridYCheck.isSelected()) return true;
            if (!Double.valueOf(defaultMajorTickWidthY).equals(majorTickWidthYSpinner.getValue())) return true;
            if (!Double.valueOf(defaultMinorTickWidthY).equals(minorTickWidthYSpinner.getValue())) return true;
            if (!Double.valueOf(defaultMajorGridWidthY).equals(majorGridWidthYSpinner.getValue())) return true;
            if (!defaultMajorGridStyleY.equals(majorGridStyleYCombo.getSelectedItem())) return true;
            if (!Double.valueOf(defaultMinorGridWidthY).equals(minorGridWidthYSpinner.getValue())) return true;
            if (!defaultMinorGridStyleY.equals(minorGridStyleYCombo.getSelectedItem())) return true;
        }

        // Z Axis dirty check
        if (gridZCheck.isEnabled()) {
            if (defaultShowGridZ != gridZCheck.isSelected()) return true;
            if (gridZCheck.isSelected()) {
                if (defaultShowMinorTicksZ != minorTicksZCheck.isSelected()) return true;
                if (defaultShowMinorGridZ != minorGridZCheck.isSelected()) return true;
                if (!Double.valueOf(defaultMajorTickWidthZ).equals(majorTickWidthZSpinner.getValue())) return true;
                if (!Double.valueOf(defaultMinorTickWidthZ).equals(minorTickWidthZSpinner.getValue())) return true;
                if (!Double.valueOf(defaultMajorGridWidthZ).equals(majorGridWidthZSpinner.getValue())) return true;
                if (!defaultMajorGridStyleZ.equals(majorGridStyleZCombo.getSelectedItem())) return true;
                if (!Double.valueOf(defaultMinorGridWidthZ).equals(minorGridWidthZSpinner.getValue())) return true;
                if (!defaultZTicksInherit3D.equals(minorGridStyleZCombo.getSelectedItem())) {
                    if (!defaultMinorGridStyleZ.equals(minorGridStyleZCombo.getSelectedItem())) return true;
                }
            }
        }

        // Typography 2D Check
        if (!defaultTitleFontName2D.equals(titleFontCombo2D.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultTitleFontSize2D).equals(titleSizeSpinner2D.getValue())) return true;
        if (!defaultTitleFontColor2D.equals(titleColorBtn2D.getBackground())) return true;
        if (!Double.valueOf(defaultTitlePadding2D).equals(titlePadSpinner2D.getValue())) return true;

        if (!defaultLabelFontName2D.equals(labelFontCombo2D.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultLabelFontSize2D).equals(labelSizeSpinner2D.getValue())) return true;
        if (!defaultLabelFontColor2D.equals(labelColorBtn2D.getBackground())) return true;
        if (!Double.valueOf(defaultLabelPadding2D).equals(labelPadSpinner2D.getValue())) return true;

        if (!defaultXTicksFontName2D.equals(xTicksFontCombo2D.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultXTicksFontSize2D).equals(xTicksSizeSpinner2D.getValue())) return true;
        if (!defaultXTicksFontColor2D.equals(xTicksColorBtn2D.getBackground())) return true;
        if (!Double.valueOf(defaultXTicksPadding2D).equals(xTicksPadSpinner2D.getValue())) return true;

        if (!defaultYTicksInherit2D.equals(yInheritCombo2D.getSelectedItem())) return true;
        if ("Custom".equals(yInheritCombo2D.getSelectedItem())) {
            if (!defaultYTicksFontName2D.equals(yTicksFontCombo2D.getSelectedItem())) return true;
            if (!Integer.valueOf(defaultYTicksFontSize2D).equals(yTicksSizeSpinner2D.getValue())) return true;
            if (!defaultYTicksFontColor2D.equals(yTicksColorBtn2D.getBackground())) return true;
            if (!Double.valueOf(defaultYTicksPadding2D).equals(yTicksPadSpinner2D.getValue())) return true;
        }

        // Typography 3D Check
        if (!defaultTitleFontName3D.equals(titleFontCombo3D.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultTitleFontSize3D).equals(titleSizeSpinner3D.getValue())) return true;
        if (!defaultTitleFontColor3D.equals(titleColorBtn3D.getBackground())) return true;
        if (!Double.valueOf(defaultTitlePadding3D).equals(titlePadSpinner3D.getValue())) return true;

        if (!defaultLabelFontName3D.equals(labelFontCombo3D.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultLabelFontSize3D).equals(labelSizeSpinner3D.getValue())) return true;
        if (!defaultLabelFontColor3D.equals(labelColorBtn3D.getBackground())) return true;
        if (!Double.valueOf(defaultLabelPadding3D).equals(labelPadSpinner3D.getValue())) return true;

        if (!defaultXTicksFontName3D.equals(xTicksFontCombo3D.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultXTicksFontSize3D).equals(xTicksSizeSpinner3D.getValue())) return true;
        if (!defaultXTicksFontColor3D.equals(xTicksColorBtn3D.getBackground())) return true;
        if (!Double.valueOf(defaultXTicksPadding3D).equals(xTicksPadSpinner3D.getValue())) return true;

        if (!defaultYTicksInherit3D.equals(yInheritCombo3D.getSelectedItem())) return true;
        if ("Custom".equals(yInheritCombo3D.getSelectedItem())) {
            if (!defaultYTicksFontName3D.equals(yTicksFontCombo3D.getSelectedItem())) return true;
            if (!Integer.valueOf(defaultYTicksFontSize3D).equals(yTicksSizeSpinner3D.getValue())) return true;
            if (!defaultYTicksFontColor3D.equals(yTicksColorBtn3D.getBackground())) return true;
            if (!Double.valueOf(defaultYTicksPadding3D).equals(yTicksPadSpinner3D.getValue())) return true;
        }

        if (!defaultZTicksInherit3D.equals(zInheritCombo3D.getSelectedItem())) return true;
        if ("Custom".equals(zInheritCombo3D.getSelectedItem())) {
            if (!defaultZTicksFontName3D.equals(zTicksFontCombo3D.getSelectedItem())) return true;
            if (!Integer.valueOf(defaultZTicksFontSize3D).equals(zTicksSizeSpinner3D.getValue())) return true;
            if (!defaultZTicksFontColor3D.equals(zTicksColorBtn3D.getBackground())) return true;
            if (!Double.valueOf(defaultZTicksPadding3D).equals(zTicksPadSpinner3D.getValue())) return true;
        }

        // Typography Pie & Polar Check
        if (!defaultTitleFontNamePiePolar.equals(titleFontComboPiePolar.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultTitleFontSizePiePolar).equals(titleSizeSpinnerPiePolar.getValue())) return true;
        if (!defaultTitleFontColorPiePolar.equals(titleColorBtnPiePolar.getBackground())) return true;
        if (!Double.valueOf(defaultTitlePaddingPiePolar).equals(titlePadSpinnerPiePolar.getValue())) return true;

        if (!defaultLabelFontNamePiePolar.equals(labelFontComboPiePolar.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultLabelFontSizePiePolar).equals(labelSizeSpinnerPiePolar.getValue())) return true;
        if (!defaultLabelFontColorPiePolar.equals(labelColorBtnPiePolar.getBackground())) return true;
        if (!Double.valueOf(defaultLabelPaddingPiePolar).equals(labelPadSpinnerPiePolar.getValue())) return true;

        if (!defaultRadialTicksFontNamePiePolar.equals(radialTicksFontComboPiePolar.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultRadialTicksFontSizePiePolar).equals(radialTicksSizeSpinnerPiePolar.getValue())) return true;
        if (!defaultRadialTicksFontColorPiePolar.equals(radialTicksColorBtnPiePolar.getBackground())) return true;
        if (!Double.valueOf(defaultRadialTicksPaddingPiePolar).equals(radialTicksPadSpinnerPiePolar.getValue())) return true;

        // Typography Legend Check
        if (!defaultLegendFontName.equals(legendFontCombo.getSelectedItem())) return true;
        if (!Integer.valueOf(defaultLegendFontSize).equals(legendFontSizeSpinner.getValue())) return true;
        if (!defaultLegendFontColor.equals(legendFontColorBtn.getBackground())) return true;

        return false;
    }

    private void showSettings() {
        boolean isCurrent3D = false;
        Figure currentFig = plotPanel.getFigure();
        if (currentFig != null) {
            for (Axes ax : currentFig.getAxes()) {
                if (ax instanceof Axes3D) {
                    isCurrent3D = true;
                    break;
                }
            }
        }

        JDialog dialog = new JDialog(this, "Explorer Settings", true);
        dialog.setSize(560, 580); 
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();

        // ─── TAB 1: General ──────────────────────────────────────────────────
        JPanel generalTab = new JPanel(new GridBagLayout());
        generalTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcG = new GridBagConstraints();
        gbcG.insets = new Insets(4, 4, 4, 4);
        gbcG.fill = GridBagConstraints.HORIZONTAL;

        // Limits Padding
        gbcG.gridx = 0; gbcG.gridy = 0;
        generalTab.add(new JLabel("Data Limits Margin Padding (%):"), gbcG);
        gbcG.gridx = 1;
        JSpinner padSpinner = new JSpinner(new SpinnerNumberModel(defaultPaddingPercent, 0.0, 50.0, 1.0));
        generalTab.add(padSpinner, gbcG);

        // Default Zoom / Scale Factor
        gbcG.gridx = 0; gbcG.gridy = 1;
        generalTab.add(new JLabel("Default Zoom / Scale Factor:"), gbcG);
        gbcG.gridx = 1;
        JSpinner zoomSpinner = new JSpinner(new SpinnerNumberModel(defaultScaleFactor, 0.05, 10.0, 0.05));
        generalTab.add(zoomSpinner, gbcG);

        // Subplots Spacings
        gbcG.gridx = 0; gbcG.gridy = 2;
        generalTab.add(new JLabel("Subplots Horiz. Spacing (wspace):"), gbcG);
        gbcG.gridx = 1;
        JSpinner subplotsWspaceSpinner = new JSpinner(new SpinnerNumberModel(defaultSubplotsWspace, 0.0, 10.0, 0.05));
        generalTab.add(subplotsWspaceSpinner, gbcG);

        gbcG.gridx = 0; gbcG.gridy = 3;
        generalTab.add(new JLabel("Subplots Vert. Spacing (hspace):"), gbcG);
        gbcG.gridx = 1;
        JSpinner subplotsHspaceSpinner = new JSpinner(new SpinnerNumberModel(defaultSubplotsHspace, 0.0, 10.0, 0.05));
        generalTab.add(subplotsHspaceSpinner, gbcG);

        tabbedPane.addTab("General", generalTab);

        // ─── TAB 2: View & Projection ────────────────────────────────────────
        JPanel viewTab = new JPanel(new GridBagLayout());
        viewTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Elevation
        gbc.gridx = 0; gbc.gridy = 0;
        viewTab.add(new JLabel("Default Elevation (degrees):"), gbc);
        gbc.gridx = 1;
        JSpinner elevSpinner = new JSpinner(new SpinnerNumberModel(defaultElevation, -90.0, 90.0, 5.0));
        viewTab.add(elevSpinner, gbc);

        // Azimuth
        gbc.gridx = 0; gbc.gridy = 1;
        viewTab.add(new JLabel("Default Azimuth (degrees):"), gbc);
        gbc.gridx = 1;
        JSpinner azimSpinner = new JSpinner(new SpinnerNumberModel(defaultAzimuth, -360.0, 360.0, 5.0));
        viewTab.add(azimSpinner, gbc);

        // Capture current view angle button
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JButton curViewBtn = new JButton("Current view");
        curViewBtn.setToolTipText("Retrieve viewing angle and zoom from current plot");
        curViewBtn.setFocusable(false);
        viewTab.add(curViewBtn, gbc);

        // Reset grid width
        gbc.gridwidth = 1;

        // Projection type
        gbc.gridx = 0; gbc.gridy = 3;
        viewTab.add(new JLabel("Projection Type:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> projCombo = new JComboBox<>(new String[]{"persp", "ortho"});
        projCombo.setSelectedItem(defaultProjType);
        viewTab.add(projCombo, gbc);

        // Camera Distance
        gbc.gridx = 0; gbc.gridy = 4;
        viewTab.add(new JLabel("Perspective Camera Distance:"), gbc);
        gbc.gridx = 1;
        JSpinner distSpinner = new JSpinner(new SpinnerNumberModel(defaultCameraDistance, 1.1, 10.0, 0.1));
        viewTab.add(distSpinner, gbc);

        // Enable/Disable distance spinner based on projection type selection
        projCombo.addActionListener(e -> {
            boolean isPersp = "persp".equals(projCombo.getSelectedItem());
            distSpinner.setEnabled(isPersp);
        });
        distSpinner.setEnabled("persp".equals(defaultProjType));

        // Wire up curViewBtn action listener
        curViewBtn.addActionListener(e -> {
            Figure fig = plotPanel.getFigure();
            if (fig != null) {
                for (Axes ax : fig.getAxes()) {
                    if (ax instanceof Axes3D) {
                        Axes3D ax3d = (Axes3D) ax;
                        elevSpinner.setValue(ax3d.getElev());
                        azimSpinner.setValue(ax3d.getAzim());
                        zoomSpinner.setValue(ax3d.getScaleFactor());
                        break;
                    } else {
                        zoomSpinner.setValue(ax.getScaleFactor());
                        break;
                    }
                }
            }
        });

        tabbedPane.addTab("Projection", viewTab);

        // ─── TAB 2: Colors ───────────────────────────────────────────────────
        JPanel colorsTab = new JPanel(new GridBagLayout());
        colorsTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcC = new GridBagConstraints();
        gbcC.insets = new Insets(8, 8, 8, 8);
        gbcC.fill = GridBagConstraints.HORIZONTAL;

        // Figure Background Color
        gbcC.gridx = 0; gbcC.gridy = 0;
        colorsTab.add(new JLabel("Figure Background Color:"), gbcC);
        gbcC.gridx = 1;
        JButton figBgBtn = createColorButton(defaultFigureBgColor);
        colorsTab.add(figBgBtn, gbcC);

        // Wall Pane Color
        gbcC.gridx = 0; gbcC.gridy = 1;
        colorsTab.add(new JLabel("3D Wall Pane Background:"), gbcC);
        gbcC.gridx = 1;
        JButton wallBgBtn = createColorButton(defaultWallColor);
        colorsTab.add(wallBgBtn, gbcC);

        // Grid Color
        gbcC.gridx = 0; gbcC.gridy = 2;
        colorsTab.add(new JLabel("Grid Line Color:"), gbcC);
        gbcC.gridx = 1;
        JButton gridColorBtn = createColorButton(defaultGridColor);
        colorsTab.add(gridColorBtn, gbcC);

        tabbedPane.addTab("Colors", colorsTab);

        // ─── TAB 3: Shading & Grids ──────────────────────────────────────────
        JPanel shadingTab = new JPanel(new BorderLayout());
        shadingTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Shading settings (Top)
        JPanel shadingTopPanel = new JPanel(new GridBagLayout());
        shadingTopPanel.setBorder(BorderFactory.createTitledBorder("Surface/Voxel Shading"));
        GridBagConstraints gbcS = new GridBagConstraints();
        gbcS.insets = new Insets(4, 4, 4, 4);
        gbcS.fill = GridBagConstraints.HORIZONTAL;

        gbcS.gridx = 0; gbcS.gridy = 0; gbcS.gridwidth = 2;
        JCheckBox shadingCheck = new JCheckBox("Enable Diffuse Surface/Voxel Shading", defaultDiffuseShading);
        shadingTopPanel.add(shadingCheck, gbcS);

        gbcS.gridwidth = 1;
        gbcS.gridx = 0; gbcS.gridy = 1;
        shadingTopPanel.add(new JLabel("Ambient Shadow Brightness:"), gbcS);
        gbcS.gridx = 1;
        JSpinner ambientSpinner = new JSpinner(new SpinnerNumberModel(defaultAmbientLight, 0.0, 1.0, 0.05));
        shadingTopPanel.add(ambientSpinner, gbcS);

        shadingCheck.addActionListener(e -> ambientSpinner.setEnabled(shadingCheck.isSelected()));
        ambientSpinner.setEnabled(defaultDiffuseShading);

        shadingTab.add(shadingTopPanel, BorderLayout.NORTH);

        // Nested Tabbed Pane for Per-Axis Grid Settings (Center)
        JTabbedPane axisGridTabbedPane = new JTabbedPane();
        String[] styleOptions = {"Solid", "Dotted", "Dashed", "Dash Dot", "Dash Dot Dot", "Loosely Dashed"};

        // X AXIS TAB
        JPanel xAxisGridPanel = new JPanel(new GridBagLayout());
        xAxisGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcX = new GridBagConstraints();
        gbcX.insets = new Insets(4, 4, 4, 4);
        gbcX.fill = GridBagConstraints.HORIZONTAL;

        gbcX.gridx = 0; gbcX.gridy = 0; gbcX.gridwidth = 2;
        JCheckBox gridXCheck = new JCheckBox("Show X Axis Grid", defaultShowGridX);
        xAxisGridPanel.add(gridXCheck, gbcX);

        gbcX.gridwidth = 1;
        gbcX.gridx = 0; gbcX.gridy = 1;
        JCheckBox minorTicksXCheck = new JCheckBox("Show Minor Ticks", defaultShowMinorTicksX);
        xAxisGridPanel.add(minorTicksXCheck, gbcX);

        gbcX.gridx = 1;
        JCheckBox minorGridXCheck = new JCheckBox("Show Minor Grid Lines", defaultShowMinorGridX);
        xAxisGridPanel.add(minorGridXCheck, gbcX);

        gbcX.gridx = 0; gbcX.gridy = 2;
        xAxisGridPanel.add(new JLabel("Major Tick Thickness:"), gbcX);
        gbcX.gridx = 1;
        JSpinner majorTickWidthXSpinner = new JSpinner(new SpinnerNumberModel(defaultMajorTickWidthX, 0.1, 10.0, 0.1));
        xAxisGridPanel.add(majorTickWidthXSpinner, gbcX);

        gbcX.gridx = 0; gbcX.gridy = 3;
        xAxisGridPanel.add(new JLabel("Minor Tick Thickness:"), gbcX);
        gbcX.gridx = 1;
        JSpinner minorTickWidthXSpinner = new JSpinner(new SpinnerNumberModel(defaultMinorTickWidthX, 0.1, 10.0, 0.1));
        xAxisGridPanel.add(minorTickWidthXSpinner, gbcX);

        gbcX.gridx = 0; gbcX.gridy = 4;
        xAxisGridPanel.add(new JLabel("Major Grid Thickness:"), gbcX);
        gbcX.gridx = 1;
        JSpinner majorGridWidthXSpinner = new JSpinner(new SpinnerNumberModel(defaultMajorGridWidthX, 0.1, 10.0, 0.1));
        xAxisGridPanel.add(majorGridWidthXSpinner, gbcX);

        gbcX.gridx = 0; gbcX.gridy = 5;
        xAxisGridPanel.add(new JLabel("Major Grid Line Style:"), gbcX);
        gbcX.gridx = 1;
        JComboBox<String> majorGridStyleXCombo = new JComboBox<>(styleOptions);
        majorGridStyleXCombo.setSelectedItem(defaultMajorGridStyleX);
        xAxisGridPanel.add(majorGridStyleXCombo, gbcX);

        gbcX.gridx = 0; gbcX.gridy = 6;
        xAxisGridPanel.add(new JLabel("Minor Grid Thickness:"), gbcX);
        gbcX.gridx = 1;
        JSpinner minorGridWidthXSpinner = new JSpinner(new SpinnerNumberModel(defaultMinorGridWidthX, 0.1, 10.0, 0.1));
        xAxisGridPanel.add(minorGridWidthXSpinner, gbcX);

        gbcX.gridx = 0; gbcX.gridy = 7;
        xAxisGridPanel.add(new JLabel("Minor Grid Line Style:"), gbcX);
        gbcX.gridx = 1;
        JComboBox<String> minorGridStyleXCombo = new JComboBox<>(styleOptions);
        minorGridStyleXCombo.setSelectedItem(defaultMinorGridStyleX);
        xAxisGridPanel.add(minorGridStyleXCombo, gbcX);

        Runnable updateXAxisControls = () -> {
            boolean enabled = gridXCheck.isSelected() && gridXCheck.isEnabled();
            minorTicksXCheck.setEnabled(enabled);
            minorGridXCheck.setEnabled(enabled);
            majorTickWidthXSpinner.setEnabled(enabled);
            minorTickWidthXSpinner.setEnabled(enabled);
            majorGridWidthXSpinner.setEnabled(enabled);
            majorGridStyleXCombo.setEnabled(enabled);
            minorGridWidthXSpinner.setEnabled(enabled);
            minorGridStyleXCombo.setEnabled(enabled);
        };
        gridXCheck.addActionListener(e -> updateXAxisControls.run());
        updateXAxisControls.run();

        axisGridTabbedPane.addTab("X Axis", xAxisGridPanel);

        // Y AXIS TAB
        JPanel yAxisGridPanel = new JPanel(new GridBagLayout());
        yAxisGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcY = new GridBagConstraints();
        gbcY.insets = new Insets(4, 4, 4, 4);
        gbcY.fill = GridBagConstraints.HORIZONTAL;

        gbcY.gridx = 0; gbcY.gridy = 0; gbcY.gridwidth = 2;
        JCheckBox gridYCheck = new JCheckBox("Show Y Axis Grid", defaultShowGridY);
        yAxisGridPanel.add(gridYCheck, gbcY);

        gbcY.gridwidth = 1;
        gbcY.gridx = 0; gbcY.gridy = 1;
        JCheckBox minorTicksYCheck = new JCheckBox("Show Minor Ticks", defaultShowMinorTicksY);
        yAxisGridPanel.add(minorTicksYCheck, gbcY);

        gbcY.gridx = 1;
        JCheckBox minorGridYCheck = new JCheckBox("Show Minor Grid Lines", defaultShowMinorGridY);
        yAxisGridPanel.add(minorGridYCheck, gbcY);

        gbcY.gridx = 0; gbcY.gridy = 2;
        yAxisGridPanel.add(new JLabel("Major Tick Thickness:"), gbcY);
        gbcY.gridx = 1;
        JSpinner majorTickWidthYSpinner = new JSpinner(new SpinnerNumberModel(defaultMajorTickWidthY, 0.1, 10.0, 0.1));
        yAxisGridPanel.add(majorTickWidthYSpinner, gbcY);

        gbcY.gridx = 0; gbcY.gridy = 3;
        yAxisGridPanel.add(new JLabel("Minor Tick Thickness:"), gbcY);
        gbcY.gridx = 1;
        JSpinner minorTickWidthYSpinner = new JSpinner(new SpinnerNumberModel(defaultMinorTickWidthY, 0.1, 10.0, 0.1));
        yAxisGridPanel.add(minorTickWidthYSpinner, gbcY);

        gbcY.gridx = 0; gbcY.gridy = 4;
        yAxisGridPanel.add(new JLabel("Major Grid Thickness:"), gbcY);
        gbcY.gridx = 1;
        JSpinner majorGridWidthYSpinner = new JSpinner(new SpinnerNumberModel(defaultMajorGridWidthY, 0.1, 10.0, 0.1));
        yAxisGridPanel.add(majorGridWidthYSpinner, gbcY);

        gbcY.gridx = 0; gbcY.gridy = 5;
        yAxisGridPanel.add(new JLabel("Major Grid Line Style:"), gbcY);
        gbcY.gridx = 1;
        JComboBox<String> majorGridStyleYCombo = new JComboBox<>(styleOptions);
        majorGridStyleYCombo.setSelectedItem(defaultMajorGridStyleY);
        yAxisGridPanel.add(majorGridStyleYCombo, gbcY);

        gbcY.gridx = 0; gbcY.gridy = 6;
        yAxisGridPanel.add(new JLabel("Minor Grid Thickness:"), gbcY);
        gbcY.gridx = 1;
        JSpinner minorGridWidthYSpinner = new JSpinner(new SpinnerNumberModel(defaultMinorGridWidthY, 0.1, 10.0, 0.1));
        yAxisGridPanel.add(minorGridWidthYSpinner, gbcY);

        gbcY.gridx = 0; gbcY.gridy = 7;
        yAxisGridPanel.add(new JLabel("Minor Grid Line Style:"), gbcY);
        gbcY.gridx = 1;
        JComboBox<String> minorGridStyleYCombo = new JComboBox<>(styleOptions);
        minorGridStyleYCombo.setSelectedItem(defaultMinorGridStyleY);
        yAxisGridPanel.add(minorGridStyleYCombo, gbcY);

        Runnable updateYAxisControls = () -> {
            boolean enabled = gridYCheck.isSelected() && gridYCheck.isEnabled();
            minorTicksYCheck.setEnabled(enabled);
            minorGridYCheck.setEnabled(enabled);
            majorTickWidthYSpinner.setEnabled(enabled);
            minorTickWidthYSpinner.setEnabled(enabled);
            majorGridWidthYSpinner.setEnabled(enabled);
            majorGridStyleYCombo.setEnabled(enabled);
            minorGridWidthYSpinner.setEnabled(enabled);
            minorGridStyleYCombo.setEnabled(enabled);
        };
        gridYCheck.addActionListener(e -> updateYAxisControls.run());
        updateYAxisControls.run();

        axisGridTabbedPane.addTab("Y Axis", yAxisGridPanel);

        // Z AXIS TAB
        JPanel zAxisGridPanel = new JPanel(new GridBagLayout());
        zAxisGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcZ = new GridBagConstraints();
        gbcZ.insets = new Insets(4, 4, 4, 4);
        gbcZ.fill = GridBagConstraints.HORIZONTAL;

        gbcZ.gridx = 0; gbcZ.gridy = 0; gbcZ.gridwidth = 2;
        JCheckBox gridZCheck = new JCheckBox("Show Z Axis Grid", defaultShowGridZ);
        zAxisGridPanel.add(gridZCheck, gbcZ);

        gbcZ.gridwidth = 1;
        gbcZ.gridx = 0; gbcZ.gridy = 1;
        JCheckBox minorTicksZCheck = new JCheckBox("Show Minor Ticks", defaultShowMinorTicksZ);
        zAxisGridPanel.add(minorTicksZCheck, gbcZ);

        gbcZ.gridx = 1;
        JCheckBox minorGridZCheck = new JCheckBox("Show Minor Grid Lines", defaultShowMinorGridZ);
        zAxisGridPanel.add(minorGridZCheck, gbcZ);

        gbcZ.gridx = 0; gbcZ.gridy = 2;
        zAxisGridPanel.add(new JLabel("Major Tick Thickness:"), gbcZ);
        gbcZ.gridx = 1;
        JSpinner majorTickWidthZSpinner = new JSpinner(new SpinnerNumberModel(defaultMajorTickWidthZ, 0.1, 10.0, 0.1));
        zAxisGridPanel.add(majorTickWidthZSpinner, gbcZ);

        gbcZ.gridx = 0; gbcZ.gridy = 3;
        zAxisGridPanel.add(new JLabel("Minor Tick Thickness:"), gbcZ);
        gbcZ.gridx = 1;
        JSpinner minorTickWidthZSpinner = new JSpinner(new SpinnerNumberModel(defaultMinorTickWidthZ, 0.1, 10.0, 0.1));
        zAxisGridPanel.add(minorTickWidthZSpinner, gbcZ);

        gbcZ.gridx = 0; gbcZ.gridy = 4;
        zAxisGridPanel.add(new JLabel("Major Grid Thickness:"), gbcZ);
        gbcZ.gridx = 1;
        JSpinner majorGridWidthZSpinner = new JSpinner(new SpinnerNumberModel(defaultMajorGridWidthZ, 0.1, 10.0, 0.1));
        zAxisGridPanel.add(majorGridWidthZSpinner, gbcZ);

        gbcZ.gridx = 0; gbcZ.gridy = 5;
        zAxisGridPanel.add(new JLabel("Major Grid Line Style:"), gbcZ);
        gbcZ.gridx = 1;
        JComboBox<String> majorGridStyleZCombo = new JComboBox<>(styleOptions);
        majorGridStyleZCombo.setSelectedItem(defaultMajorGridStyleZ);
        zAxisGridPanel.add(majorGridStyleZCombo, gbcZ);

        gbcZ.gridx = 0; gbcZ.gridy = 6;
        zAxisGridPanel.add(new JLabel("Minor Grid Thickness:"), gbcZ);
        gbcZ.gridx = 1;
        JSpinner minorGridWidthZSpinner = new JSpinner(new SpinnerNumberModel(defaultMinorGridWidthZ, 0.1, 10.0, 0.1));
        zAxisGridPanel.add(minorGridWidthZSpinner, gbcZ);

        gbcZ.gridx = 0; gbcZ.gridy = 7;
        zAxisGridPanel.add(new JLabel("Minor Grid Line Style:"), gbcZ);
        gbcZ.gridx = 1;
        JComboBox<String> minorGridStyleZCombo = new JComboBox<>(styleOptions);
        minorGridStyleZCombo.setSelectedItem(defaultMinorGridStyleZ);
        zAxisGridPanel.add(minorGridStyleZCombo, gbcZ);

        Runnable updateZAxisControls = () -> {
            boolean enabled = gridZCheck.isSelected() && gridZCheck.isEnabled();
            minorTicksZCheck.setEnabled(enabled);
            minorGridZCheck.setEnabled(enabled);
            majorTickWidthZSpinner.setEnabled(enabled);
            minorTickWidthZSpinner.setEnabled(enabled);
            majorGridWidthZSpinner.setEnabled(enabled);
            majorGridStyleZCombo.setEnabled(enabled);
            minorGridWidthZSpinner.setEnabled(enabled);
            minorGridStyleZCombo.setEnabled(enabled);
        };
        gridZCheck.addActionListener(e -> updateZAxisControls.run());

        // For 2D plots the Z-Axis should be automatically unchecked and disabled
        if (!isCurrent3D) {
            gridZCheck.setSelected(false);
            gridZCheck.setEnabled(false);
        }
        updateZAxisControls.run();

        axisGridTabbedPane.addTab("Z Axis", zAxisGridPanel);

        // Disable switching to Z-Axis tab for 2D plots
        if (!isCurrent3D) {
            axisGridTabbedPane.setEnabledAt(2, false);
        }

        shadingTab.add(axisGridTabbedPane, BorderLayout.CENTER);
        tabbedPane.addTab("Shading & Grids", shadingTab);

        String[] fontList = {"SansSerif", "Serif", "Monospaced", "Dialog", "Arial", "Times New Roman", "Courier New"};

        // ─── TAB 4: Typography 2D ───────────────────────────────────────────
        JPanel fontsTab2D = new JPanel(new BorderLayout());
        JTabbedPane fontsSubTab2D = new JTabbedPane();

        // 2D Plot Title
        JPanel titlePanel2D = new JPanel(new GridBagLayout());
        titlePanel2D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcF = new GridBagConstraints();
        gbcF.insets = new Insets(5, 5, 5, 5);
        gbcF.fill = GridBagConstraints.HORIZONTAL;

        gbcF.gridx = 0; gbcF.gridy = 0;
        titlePanel2D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> titleFontCombo2D = new JComboBox<>(fontList);
        titleFontCombo2D.setSelectedItem(defaultTitleFontName2D);
        titlePanel2D.add(titleFontCombo2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        titlePanel2D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner titleSizeSpinner2D = new JSpinner(new SpinnerNumberModel(defaultTitleFontSize2D, 5, 72, 1));
        titlePanel2D.add(titleSizeSpinner2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        titlePanel2D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton titleColorBtn2D = createColorButton(defaultTitleFontColor2D);
        titlePanel2D.add(titleColorBtn2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        titlePanel2D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner titlePadSpinner2D = new JSpinner(new SpinnerNumberModel(defaultTitlePadding2D, 0.0, 200.0, 1.0));
        titlePanel2D.add(titlePadSpinner2D, gbcF);

        fontsSubTab2D.addTab("Plot Title", titlePanel2D);

        // 2D Axis Labels
        JPanel labelsPanel2D = new JPanel(new GridBagLayout());
        labelsPanel2D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        labelsPanel2D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> labelFontCombo2D = new JComboBox<>(fontList);
        labelFontCombo2D.setSelectedItem(defaultLabelFontName2D);
        labelsPanel2D.add(labelFontCombo2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        labelsPanel2D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner labelSizeSpinner2D = new JSpinner(new SpinnerNumberModel(defaultLabelFontSize2D, 5, 72, 1));
        labelsPanel2D.add(labelSizeSpinner2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        labelsPanel2D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton labelColorBtn2D = createColorButton(defaultLabelFontColor2D);
        labelsPanel2D.add(labelColorBtn2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        labelsPanel2D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner labelPadSpinner2D = new JSpinner(new SpinnerNumberModel(defaultLabelPadding2D, 0.0, 200.0, 1.0));
        labelsPanel2D.add(labelPadSpinner2D, gbcF);

        fontsSubTab2D.addTab("Axis Labels (X,Y)", labelsPanel2D);

        // 2D Axis Ticks (Numbers)
        JPanel ticksPanel2D = new JPanel(new BorderLayout());
        JTabbedPane ticksSubTab2D = new JTabbedPane();

        // X Axis Ticks 2D
        JPanel xTicksPanel2D = new JPanel(new GridBagLayout());
        xTicksPanel2D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        xTicksPanel2D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> xTicksFontCombo2D = new JComboBox<>(fontList);
        xTicksFontCombo2D.setSelectedItem(defaultXTicksFontName2D);
        xTicksPanel2D.add(xTicksFontCombo2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        xTicksPanel2D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner xTicksSizeSpinner2D = new JSpinner(new SpinnerNumberModel(defaultXTicksFontSize2D, 5, 72, 1));
        xTicksPanel2D.add(xTicksSizeSpinner2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        xTicksPanel2D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton xTicksColorBtn2D = createColorButton(defaultXTicksFontColor2D);
        xTicksPanel2D.add(xTicksColorBtn2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        xTicksPanel2D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner xTicksPadSpinner2D = new JSpinner(new SpinnerNumberModel(defaultXTicksPadding2D, 0.0, 200.0, 1.0));
        xTicksPanel2D.add(xTicksPadSpinner2D, gbcF);

        ticksSubTab2D.addTab("X Axis", xTicksPanel2D);

        // Y Axis Ticks 2D
        JPanel yTicksPanel2D = new JPanel(new GridBagLayout());
        yTicksPanel2D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        yTicksPanel2D.add(new JLabel("Ticks Settings:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> yInheritCombo2D = new JComboBox<>(new String[]{"Custom", "Same as X"});
        yInheritCombo2D.setSelectedItem(defaultYTicksInherit2D);
        yTicksPanel2D.add(yInheritCombo2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        yTicksPanel2D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> yTicksFontCombo2D = new JComboBox<>(fontList);
        yTicksFontCombo2D.setSelectedItem(defaultYTicksFontName2D);
        yTicksPanel2D.add(yTicksFontCombo2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        yTicksPanel2D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner yTicksSizeSpinner2D = new JSpinner(new SpinnerNumberModel(defaultYTicksFontSize2D, 5, 72, 1));
        yTicksPanel2D.add(yTicksSizeSpinner2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        yTicksPanel2D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton yTicksColorBtn2D = createColorButton(defaultYTicksFontColor2D);
        yTicksPanel2D.add(yTicksColorBtn2D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 4;
        yTicksPanel2D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner yTicksPadSpinner2D = new JSpinner(new SpinnerNumberModel(defaultYTicksPadding2D, 0.0, 200.0, 1.0));
        yTicksPanel2D.add(yTicksPadSpinner2D, gbcF);

        Runnable updateYControls2D = () -> {
            boolean isCustom = "Custom".equals(yInheritCombo2D.getSelectedItem());
            yTicksFontCombo2D.setEnabled(isCustom);
            yTicksSizeSpinner2D.setEnabled(isCustom);
            yTicksColorBtn2D.setEnabled(isCustom);
            yTicksPadSpinner2D.setEnabled(isCustom);
        };
        yInheritCombo2D.addActionListener(e -> updateYControls2D.run());
        updateYControls2D.run();

        ticksSubTab2D.addTab("Y Axis", yTicksPanel2D);

        ticksPanel2D.add(ticksSubTab2D, BorderLayout.CENTER);
        fontsSubTab2D.addTab("Axis Ticks (Numbers)", ticksPanel2D);

        fontsTab2D.add(fontsSubTab2D, BorderLayout.CENTER);
        tabbedPane.addTab("Typography 2D", fontsTab2D);

        // ─── TAB 5: Typography 3D ───────────────────────────────────────────
        JPanel fontsTab3D = new JPanel(new BorderLayout());
        JTabbedPane fontsSubTab3D = new JTabbedPane();

        // 3D Plot Title
        JPanel titlePanel3D = new JPanel(new GridBagLayout());
        titlePanel3D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        titlePanel3D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> titleFontCombo3D = new JComboBox<>(fontList);
        titleFontCombo3D.setSelectedItem(defaultTitleFontName3D);
        titlePanel3D.add(titleFontCombo3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        titlePanel3D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner titleSizeSpinner3D = new JSpinner(new SpinnerNumberModel(defaultTitleFontSize3D, 5, 72, 1));
        titlePanel3D.add(titleSizeSpinner3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        titlePanel3D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton titleColorBtn3D = createColorButton(defaultTitleFontColor3D);
        titlePanel3D.add(titleColorBtn3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        titlePanel3D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner titlePadSpinner3D = new JSpinner(new SpinnerNumberModel(defaultTitlePadding3D, 0.0, 200.0, 1.0));
        titlePanel3D.add(titlePadSpinner3D, gbcF);

        fontsSubTab3D.addTab("Plot Title", titlePanel3D);

        // 3D Axis Labels
        JPanel labelsPanel3D = new JPanel(new GridBagLayout());
        labelsPanel3D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        labelsPanel3D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> labelFontCombo3D = new JComboBox<>(fontList);
        labelFontCombo3D.setSelectedItem(defaultLabelFontName3D);
        labelsPanel3D.add(labelFontCombo3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        labelsPanel3D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner labelSizeSpinner3D = new JSpinner(new SpinnerNumberModel(defaultLabelFontSize3D, 5, 72, 1));
        labelsPanel3D.add(labelSizeSpinner3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        labelsPanel3D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton labelColorBtn3D = createColorButton(defaultLabelFontColor3D);
        labelsPanel3D.add(labelColorBtn3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        labelsPanel3D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner labelPadSpinner3D = new JSpinner(new SpinnerNumberModel(defaultLabelPadding3D, 0.0, 200.0, 1.0));
        labelsPanel3D.add(labelPadSpinner3D, gbcF);

        fontsSubTab3D.addTab("Axis Labels (X,Y,Z)", labelsPanel3D);

        // 3D Axis Ticks (Numbers)
        JPanel ticksPanel3D = new JPanel(new BorderLayout());
        JTabbedPane ticksSubTab3D = new JTabbedPane();

        // X Axis Ticks 3D
        JPanel xTicksPanel3D = new JPanel(new GridBagLayout());
        xTicksPanel3D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        xTicksPanel3D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> xTicksFontCombo3D = new JComboBox<>(fontList);
        xTicksFontCombo3D.setSelectedItem(defaultXTicksFontName3D);
        xTicksPanel3D.add(xTicksFontCombo3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        xTicksPanel3D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner xTicksSizeSpinner3D = new JSpinner(new SpinnerNumberModel(defaultXTicksFontSize3D, 5, 72, 1));
        xTicksPanel3D.add(xTicksSizeSpinner3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        xTicksPanel3D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton xTicksColorBtn3D = createColorButton(defaultXTicksFontColor3D);
        xTicksPanel3D.add(xTicksColorBtn3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        xTicksPanel3D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner xTicksPadSpinner3D = new JSpinner(new SpinnerNumberModel(defaultXTicksPadding3D, 0.0, 200.0, 1.0));
        xTicksPanel3D.add(xTicksPadSpinner3D, gbcF);

        ticksSubTab3D.addTab("X Axis", xTicksPanel3D);

        // Y Axis Ticks 3D
        JPanel yTicksPanel3D = new JPanel(new GridBagLayout());
        yTicksPanel3D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        yTicksPanel3D.add(new JLabel("Ticks Settings:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> yInheritCombo3D = new JComboBox<>(new String[]{"Custom", "Same as X"});
        yInheritCombo3D.setSelectedItem(defaultYTicksInherit3D);
        yTicksPanel3D.add(yInheritCombo3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        yTicksPanel3D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> yTicksFontCombo3D = new JComboBox<>(fontList);
        yTicksFontCombo3D.setSelectedItem(defaultYTicksFontName3D);
        yTicksPanel3D.add(yTicksFontCombo3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        yTicksPanel3D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner yTicksSizeSpinner3D = new JSpinner(new SpinnerNumberModel(defaultYTicksFontSize3D, 5, 72, 1));
        yTicksPanel3D.add(yTicksSizeSpinner3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        yTicksPanel3D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton yTicksColorBtn3D = createColorButton(defaultYTicksFontColor3D);
        yTicksPanel3D.add(yTicksColorBtn3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 4;
        yTicksPanel3D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner yTicksPadSpinner3D = new JSpinner(new SpinnerNumberModel(defaultYTicksPadding3D, 0.0, 200.0, 1.0));
        yTicksPanel3D.add(yTicksPadSpinner3D, gbcF);

        Runnable updateYControls3D = () -> {
            boolean isCustom = "Custom".equals(yInheritCombo3D.getSelectedItem());
            yTicksFontCombo3D.setEnabled(isCustom);
            yTicksSizeSpinner3D.setEnabled(isCustom);
            yTicksColorBtn3D.setEnabled(isCustom);
            yTicksPadSpinner3D.setEnabled(isCustom);
        };
        yInheritCombo3D.addActionListener(e -> updateYControls3D.run());
        updateYControls3D.run();

        ticksSubTab3D.addTab("Y Axis", yTicksPanel3D);

        // Z Axis Ticks 3D
        JPanel zTicksPanel3D = new JPanel(new GridBagLayout());
        zTicksPanel3D.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        zTicksPanel3D.add(new JLabel("Ticks Settings:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> zInheritCombo3D = new JComboBox<>(new String[]{"Custom", "Same as X", "Same as Y"});
        zInheritCombo3D.setSelectedItem(defaultZTicksInherit3D);
        zTicksPanel3D.add(zInheritCombo3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        zTicksPanel3D.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> zTicksFontCombo3D = new JComboBox<>(fontList);
        zTicksFontCombo3D.setSelectedItem(defaultZTicksFontName3D);
        zTicksPanel3D.add(zTicksFontCombo3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        zTicksPanel3D.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner zTicksSizeSpinner3D = new JSpinner(new SpinnerNumberModel(defaultZTicksFontSize3D, 5, 72, 1));
        zTicksPanel3D.add(zTicksSizeSpinner3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        zTicksPanel3D.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton zTicksColorBtn3D = createColorButton(defaultZTicksFontColor3D);
        zTicksPanel3D.add(zTicksColorBtn3D, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 4;
        zTicksPanel3D.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner zTicksPadSpinner3D = new JSpinner(new SpinnerNumberModel(defaultZTicksPadding3D, 0.0, 200.0, 1.0));
        zTicksPanel3D.add(zTicksPadSpinner3D, gbcF);

        Runnable updateZControls3D = () -> {
            boolean isCustom = "Custom".equals(zInheritCombo3D.getSelectedItem());
            zTicksFontCombo3D.setEnabled(isCustom);
            zTicksSizeSpinner3D.setEnabled(isCustom);
            zTicksColorBtn3D.setEnabled(isCustom);
            zTicksPadSpinner3D.setEnabled(isCustom);
        };
        zInheritCombo3D.addActionListener(e -> updateZControls3D.run());
        updateZControls3D.run();

        ticksSubTab3D.addTab("Z Axis", zTicksPanel3D);

        ticksPanel3D.add(ticksSubTab3D, BorderLayout.CENTER);
        fontsSubTab3D.addTab("Axis Ticks (Numbers)", ticksPanel3D);

        fontsTab3D.add(fontsSubTab3D, BorderLayout.CENTER);
        tabbedPane.addTab("Typography 3D", fontsTab3D);

        // ─── TAB 6: Typography Pie & Polar ─────────────────────────────────
        JPanel fontsTabPiePolar = new JPanel(new BorderLayout());
        JTabbedPane fontsSubTabPiePolar = new JTabbedPane();

        // Plot Title Pie & Polar
        JPanel titlePanelPiePolar = new JPanel(new GridBagLayout());
        titlePanelPiePolar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        titlePanelPiePolar.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> titleFontComboPiePolar = new JComboBox<>(fontList);
        titleFontComboPiePolar.setSelectedItem(defaultTitleFontNamePiePolar);
        titlePanelPiePolar.add(titleFontComboPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        titlePanelPiePolar.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner titleSizeSpinnerPiePolar = new JSpinner(new SpinnerNumberModel(defaultTitleFontSizePiePolar, 5, 72, 1));
        titlePanelPiePolar.add(titleSizeSpinnerPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        titlePanelPiePolar.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton titleColorBtnPiePolar = createColorButton(defaultTitleFontColorPiePolar);
        titlePanelPiePolar.add(titleColorBtnPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        titlePanelPiePolar.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner titlePadSpinnerPiePolar = new JSpinner(new SpinnerNumberModel(defaultTitlePaddingPiePolar, 0.0, 200.0, 1.0));
        titlePanelPiePolar.add(titlePadSpinnerPiePolar, gbcF);

        fontsSubTabPiePolar.addTab("Plot Title", titlePanelPiePolar);

        // Theta / Slice Labels Pie & Polar
        JPanel labelPanelPiePolar = new JPanel(new GridBagLayout());
        labelPanelPiePolar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        labelPanelPiePolar.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> labelFontComboPiePolar = new JComboBox<>(fontList);
        labelFontComboPiePolar.setSelectedItem(defaultLabelFontNamePiePolar);
        labelPanelPiePolar.add(labelFontComboPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        labelPanelPiePolar.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner labelSizeSpinnerPiePolar = new JSpinner(new SpinnerNumberModel(defaultLabelFontSizePiePolar, 5, 72, 1));
        labelPanelPiePolar.add(labelSizeSpinnerPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        labelPanelPiePolar.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton labelColorBtnPiePolar = createColorButton(defaultLabelFontColorPiePolar);
        labelPanelPiePolar.add(labelColorBtnPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        labelPanelPiePolar.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner labelPadSpinnerPiePolar = new JSpinner(new SpinnerNumberModel(defaultLabelPaddingPiePolar, 0.0, 200.0, 1.0));
        labelPanelPiePolar.add(labelPadSpinnerPiePolar, gbcF);

        fontsSubTabPiePolar.addTab("Theta / Slice Labels", labelPanelPiePolar);

        // Radial Ticks (Numbers) Pie & Polar
        JPanel radialTicksPanelPiePolar = new JPanel(new GridBagLayout());
        radialTicksPanelPiePolar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbcF.gridx = 0; gbcF.gridy = 0;
        radialTicksPanelPiePolar.add(new JLabel("Font:"), gbcF);
        gbcF.gridx = 1;
        JComboBox<String> radialTicksFontComboPiePolar = new JComboBox<>(fontList);
        radialTicksFontComboPiePolar.setSelectedItem(defaultRadialTicksFontNamePiePolar);
        radialTicksPanelPiePolar.add(radialTicksFontComboPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 1;
        radialTicksPanelPiePolar.add(new JLabel("Size:"), gbcF);
        gbcF.gridx = 1;
        JSpinner radialTicksSizeSpinnerPiePolar = new JSpinner(new SpinnerNumberModel(defaultRadialTicksFontSizePiePolar, 5, 72, 1));
        radialTicksPanelPiePolar.add(radialTicksSizeSpinnerPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 2;
        radialTicksPanelPiePolar.add(new JLabel("Color:"), gbcF);
        gbcF.gridx = 1;
        JButton radialTicksColorBtnPiePolar = createColorButton(defaultRadialTicksFontColorPiePolar);
        radialTicksPanelPiePolar.add(radialTicksColorBtnPiePolar, gbcF);

        gbcF.gridx = 0; gbcF.gridy = 3;
        radialTicksPanelPiePolar.add(new JLabel("Distance / Padding:"), gbcF);
        gbcF.gridx = 1;
        JSpinner radialTicksPadSpinnerPiePolar = new JSpinner(new SpinnerNumberModel(defaultRadialTicksPaddingPiePolar, 0.0, 200.0, 1.0));
        radialTicksPanelPiePolar.add(radialTicksPadSpinnerPiePolar, gbcF);

        fontsSubTabPiePolar.addTab("Radial Ticks (Numbers)", radialTicksPanelPiePolar);

        fontsTabPiePolar.add(fontsSubTabPiePolar, BorderLayout.CENTER);
        tabbedPane.addTab("Typography Pie & Polar", fontsTabPiePolar);

        // ─── TAB 7: Typography Legend ────────────────────────────────────────
        JPanel fontsTabLegend = new JPanel(new BorderLayout());
        JPanel legendPanel = new JPanel(new GridBagLayout());
        legendPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcL = new GridBagConstraints();
        gbcL.insets = new Insets(5, 5, 5, 5);
        gbcL.fill = GridBagConstraints.HORIZONTAL;

        gbcL.gridx = 0; gbcL.gridy = 0;
        legendPanel.add(new JLabel("Font:"), gbcL);
        gbcL.gridx = 1;
        JComboBox<String> legendFontCombo = new JComboBox<>(fontList);
        legendFontCombo.setSelectedItem(defaultLegendFontName);
        legendPanel.add(legendFontCombo, gbcL);

        gbcL.gridx = 0; gbcL.gridy = 1;
        legendPanel.add(new JLabel("Size:"), gbcL);
        gbcL.gridx = 1;
        JSpinner legendFontSizeSpinner = new JSpinner(new SpinnerNumberModel(defaultLegendFontSize, 5, 72, 1));
        legendPanel.add(legendFontSizeSpinner, gbcL);

        gbcL.gridx = 0; gbcL.gridy = 2;
        legendPanel.add(new JLabel("Color:"), gbcL);
        gbcL.gridx = 1;
        JButton legendFontColorBtn = createColorButton(defaultLegendFontColor);
        legendPanel.add(legendFontColorBtn, gbcL);

        JPanel legendWrapper = new JPanel(new BorderLayout());
        legendWrapper.add(legendPanel, BorderLayout.NORTH);
        fontsTabLegend.add(legendWrapper, BorderLayout.CENTER);
        tabbedPane.addTab("Typography Legend", fontsTabLegend);

        dialog.add(tabbedPane, BorderLayout.CENTER);

        // Footer buttons (Separate Apply and Save)
        JPanel bp = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton applyBtn = new JButton("Apply");
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        Runnable applySettingsAction = () -> {
            defaultElevation = (Double) elevSpinner.getValue();
            defaultAzimuth = (Double) azimSpinner.getValue();
            defaultProjType = (String) projCombo.getSelectedItem();
            defaultCameraDistance = (Double) distSpinner.getValue();
            defaultPaddingPercent = (Double) padSpinner.getValue();
            defaultScaleFactor = (Double) zoomSpinner.getValue();
            defaultSubplotsHspace = (Double) subplotsHspaceSpinner.getValue();
            defaultSubplotsWspace = (Double) subplotsWspaceSpinner.getValue();
            defaultFigureBgColor = figBgBtn.getBackground();
            defaultWallColor = wallBgBtn.getBackground();
            defaultGridColor = gridColorBtn.getBackground();
            defaultDiffuseShading = shadingCheck.isSelected();
            defaultAmbientLight = (Double) ambientSpinner.getValue();

            // X Axis settings saving
            defaultShowGridX = gridXCheck.isSelected();
            defaultShowMinorTicksX = minorTicksXCheck.isSelected();
            defaultShowMinorGridX = minorGridXCheck.isSelected();
            defaultMajorTickWidthX = (Double) majorTickWidthXSpinner.getValue();
            defaultMinorTickWidthX = (Double) minorTickWidthXSpinner.getValue();
            defaultMajorGridWidthX = (Double) majorGridWidthXSpinner.getValue();
            defaultMajorGridStyleX = (String) majorGridStyleXCombo.getSelectedItem();
            defaultMinorGridWidthX = (Double) minorGridWidthXSpinner.getValue();
            defaultMinorGridStyleX = (String) minorGridStyleXCombo.getSelectedItem();

            // Y Axis settings saving
            defaultShowGridY = gridYCheck.isSelected();
            defaultShowMinorTicksY = minorTicksYCheck.isSelected();
            defaultShowMinorGridY = minorGridYCheck.isSelected();
            defaultMajorTickWidthY = (Double) majorTickWidthYSpinner.getValue();
            defaultMinorTickWidthY = (Double) minorTickWidthYSpinner.getValue();
            defaultMajorGridWidthY = (Double) majorGridWidthYSpinner.getValue();
            defaultMajorGridStyleY = (String) majorGridStyleYCombo.getSelectedItem();
            defaultMinorGridWidthY = (Double) minorGridWidthYSpinner.getValue();
            defaultMinorGridStyleY = (String) minorGridStyleYCombo.getSelectedItem();

            // Z Axis settings saving
            if (gridZCheck.isEnabled()) {
                defaultShowGridZ = gridZCheck.isSelected();
                defaultShowMinorTicksZ = minorTicksZCheck.isSelected();
                defaultShowMinorGridZ = minorGridZCheck.isSelected();
                defaultMajorTickWidthZ = (Double) majorTickWidthZSpinner.getValue();
                defaultMinorTickWidthZ = (Double) minorTickWidthZSpinner.getValue();
                defaultMajorGridWidthZ = (Double) majorGridWidthZSpinner.getValue();
                defaultMajorGridStyleZ = (String) majorGridStyleZCombo.getSelectedItem();
                defaultMinorGridWidthZ = (Double) minorGridWidthZSpinner.getValue();
                defaultMinorGridStyleZ = (String) minorGridStyleZCombo.getSelectedItem();
            } else {
                defaultShowGridZ = false;
            }

            // Font configurations saving 2D
            defaultTitleFontName2D = (String) titleFontCombo2D.getSelectedItem();
            defaultTitleFontSize2D = (Integer) titleSizeSpinner2D.getValue();
            defaultTitleFontColor2D = titleColorBtn2D.getBackground();
            defaultTitlePadding2D = (Double) titlePadSpinner2D.getValue();

            defaultLabelFontName2D = (String) labelFontCombo2D.getSelectedItem();
            defaultLabelFontSize2D = (Integer) labelSizeSpinner2D.getValue();
            defaultLabelFontColor2D = labelColorBtn2D.getBackground();
            defaultLabelPadding2D = (Double) labelPadSpinner2D.getValue();

            defaultXTicksFontName2D = (String) xTicksFontCombo2D.getSelectedItem();
            defaultXTicksFontSize2D = (Integer) xTicksSizeSpinner2D.getValue();
            defaultXTicksFontColor2D = xTicksColorBtn2D.getBackground();
            defaultXTicksPadding2D = (Double) xTicksPadSpinner2D.getValue();

            defaultYTicksInherit2D = (String) yInheritCombo2D.getSelectedItem();
            if ("Custom".equals(defaultYTicksInherit2D)) {
                defaultYTicksFontName2D = (String) yTicksFontCombo2D.getSelectedItem();
                defaultYTicksFontSize2D = (Integer) yTicksSizeSpinner2D.getValue();
                defaultYTicksFontColor2D = yTicksColorBtn2D.getBackground();
                defaultYTicksPadding2D = (Double) yTicksPadSpinner2D.getValue();
            }

            // Font configurations saving 3D
            defaultTitleFontName3D = (String) titleFontCombo3D.getSelectedItem();
            defaultTitleFontSize3D = (Integer) titleSizeSpinner3D.getValue();
            defaultTitleFontColor3D = titleColorBtn3D.getBackground();
            defaultTitlePadding3D = (Double) titlePadSpinner3D.getValue();

            defaultLabelFontName3D = (String) labelFontCombo3D.getSelectedItem();
            defaultLabelFontSize3D = (Integer) labelSizeSpinner3D.getValue();
            defaultLabelFontColor3D = labelColorBtn3D.getBackground();
            defaultLabelPadding3D = (Double) labelPadSpinner3D.getValue();

            defaultXTicksFontName3D = (String) xTicksFontCombo3D.getSelectedItem();
            defaultXTicksFontSize3D = (Integer) xTicksSizeSpinner3D.getValue();
            defaultXTicksFontColor3D = xTicksColorBtn3D.getBackground();
            defaultXTicksPadding3D = (Double) xTicksPadSpinner3D.getValue();

            defaultYTicksInherit3D = (String) yInheritCombo3D.getSelectedItem();
            if ("Custom".equals(defaultYTicksInherit3D)) {
                defaultYTicksFontName3D = (String) yTicksFontCombo3D.getSelectedItem();
                defaultYTicksFontSize3D = (Integer) yTicksSizeSpinner3D.getValue();
                defaultYTicksFontColor3D = yTicksColorBtn3D.getBackground();
                defaultYTicksPadding3D = (Double) yTicksPadSpinner3D.getValue();
            }

            defaultZTicksInherit3D = (String) zInheritCombo3D.getSelectedItem();
            if ("Custom".equals(defaultZTicksInherit3D)) {
                defaultZTicksFontName3D = (String) zTicksFontCombo3D.getSelectedItem();
                defaultZTicksFontSize3D = (Integer) zTicksSizeSpinner3D.getValue();
                defaultZTicksFontColor3D = zTicksColorBtn3D.getBackground();
                defaultZTicksPadding3D = (Double) zTicksPadSpinner3D.getValue();
            }

            // Font configurations saving Pie & Polar
            defaultTitleFontNamePiePolar = (String) titleFontComboPiePolar.getSelectedItem();
            defaultTitleFontSizePiePolar = (Integer) titleSizeSpinnerPiePolar.getValue();
            defaultTitleFontColorPiePolar = titleColorBtnPiePolar.getBackground();
            defaultTitlePaddingPiePolar = (Double) titlePadSpinnerPiePolar.getValue();

            defaultLabelFontNamePiePolar = (String) labelFontComboPiePolar.getSelectedItem();
            defaultLabelFontSizePiePolar = (Integer) labelSizeSpinnerPiePolar.getValue();
            defaultLabelFontColorPiePolar = labelColorBtnPiePolar.getBackground();
            defaultLabelPaddingPiePolar = (Double) labelPadSpinnerPiePolar.getValue();

            defaultRadialTicksFontNamePiePolar = (String) radialTicksFontComboPiePolar.getSelectedItem();
            defaultRadialTicksFontSizePiePolar = (Integer) radialTicksSizeSpinnerPiePolar.getValue();
            defaultRadialTicksFontColorPiePolar = radialTicksColorBtnPiePolar.getBackground();
            defaultRadialTicksPaddingPiePolar = (Double) radialTicksPadSpinnerPiePolar.getValue();

            // Font configurations saving Legend
            defaultLegendFontName = (String) legendFontCombo.getSelectedItem();
            defaultLegendFontSize = (Integer) legendFontSizeSpinner.getValue();
            defaultLegendFontColor = legendFontColorBtn.getBackground();

            // Resolve inheritance
            resolveTicksSettings();

            String currentCategory = "";
            DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
            if (selectedNode != null && selectedNode.getUserObject() instanceof ExampleItem) {
                currentCategory = ((ExampleItem) selectedNode.getUserObject()).category;
            }

            // Apply immediately to current plot
            plotPanel.setBackground(defaultFigureBgColor);
            Figure fig = plotPanel.getFigure();
            if (fig != null) {
                fig.setHspace(defaultSubplotsHspace);
                fig.setWspace(defaultSubplotsWspace);
                boolean is3D = false;
                for (Axes ax : fig.getAxes()) {
                    if (ax instanceof Axes3D) {
                        is3D = true;
                        break;
                    }
                }
                for (Axes ax : fig.getAxes()) {
                    if (ax instanceof PolarAxes) {
                        PolarAxes pax = (PolarAxes) ax;
                        pax.setTitleFontName(defaultTitleFontNamePiePolar);
                        pax.setTitleFontSize(defaultTitleFontSizePiePolar);
                        pax.setTitleFontColor(defaultTitleFontColorPiePolar);
                        pax.setTitlePadding(defaultTitlePaddingPiePolar);

                        pax.setThetaFontName(defaultLabelFontNamePiePolar);
                        pax.setThetaFontSize(defaultLabelFontSizePiePolar);
                        pax.setThetaFontColor(defaultLabelFontColorPiePolar);
                        pax.setLabelPadding(defaultLabelPaddingPiePolar);

                        pax.setRTicksFontName(defaultRadialTicksFontNamePiePolar);
                        pax.setRTicksFontSize(defaultRadialTicksFontSizePiePolar);
                        pax.setRTicksFontColor(defaultRadialTicksFontColorPiePolar);
                    }

                    for (Artist a : ax.getArtists()) {
                        if (a instanceof Pie) {
                            Pie pie = (Pie) a;
                            pie.setLabelFontName(defaultLabelFontNamePiePolar);
                            pie.setLabelFontSize(defaultLabelFontSizePiePolar);
                            pie.setLabelFontColor(defaultLabelFontColorPiePolar);
                            pie.setLabelPadding(defaultLabelPaddingPiePolar);
                            pie.setPctFontName(defaultLabelFontNamePiePolar);
                            pie.setPctFontSize(defaultLabelFontSizePiePolar);
                        }
                    }

                    if (is3D) {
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
                    } else if ("Pie and Polar Charts".equals(currentCategory)) {
                        ax.setTitleFontName(defaultTitleFontNamePiePolar);
                        ax.setTitleFontSize(defaultTitleFontSizePiePolar);
                        ax.setTitleFontColor(defaultTitleFontColorPiePolar);
                        ax.setTitlePadding(defaultTitlePaddingPiePolar);

                        ax.setLabelFontName(defaultLabelFontNamePiePolar);
                        ax.setLabelFontSize(defaultLabelFontSizePiePolar);
                        ax.setLabelFontColor(defaultLabelFontColorPiePolar);
                        ax.setLabelPadding(defaultLabelPaddingPiePolar);
                    } else {
                        ax.setTitleFontName(defaultTitleFontName2D);
                        ax.setTitleFontSize(defaultTitleFontSize2D);
                        ax.setTitleFontColor(defaultTitleFontColor2D);
                        ax.setTitlePadding(defaultTitlePadding2D);

                        ax.setLabelFontName(defaultLabelFontName2D);
                        ax.setLabelFontSize(defaultLabelFontSize2D);
                        ax.setLabelFontColor(defaultLabelFontColor2D);
                        ax.setLabelPadding(defaultLabelPadding2D);

                        ax.setXTicksFontName(defaultXTicksFontName2D);
                        ax.setXTicksFontSize(defaultXTicksFontSize2D);
                        ax.setXTicksFontColor(defaultXTicksFontColor2D);
                        ax.setXTicksPadding(defaultXTicksPadding2D);

                        ax.setYTicksFontName(defaultYTicksFontName2D);
                        ax.setYTicksFontSize(defaultYTicksFontSize2D);
                        ax.setYTicksFontColor(defaultYTicksFontColor2D);
                        ax.setYTicksPadding(defaultYTicksPadding2D);
                    }

                    // Apply Legend typography settings
                    ax.setLegendFontName(defaultLegendFontName);
                    ax.setLegendFontSize(defaultLegendFontSize);
                    ax.setLegendFontColor(defaultLegendFontColor);

                    ax.setScaleFactor(defaultScaleFactor);

                    // Apply per-axis configs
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

                    if (is3D) {
                        ax.setShowGridZ(defaultShowGridZ);
                        ax.setShowMinorTicksZ(defaultShowMinorTicksZ);
                        ax.setShowMinorGridZ(defaultShowMinorGridZ);
                        ax.setMajorTickWidthZ(defaultMajorTickWidthZ);
                        ax.setMinorTickWidthZ(defaultMinorTickWidthZ);
                        ax.setMajorGridWidthZ(defaultMajorGridWidthZ);
                        ax.setMajorGridStyleZ(defaultMajorGridStyleZ);
                        ax.setMinorGridWidthZ(defaultMinorGridWidthZ);
                        ax.setMinorGridStyleZ(defaultMinorGridStyleZ);
                    } else {
                        ax.setShowGridZ(false);
                    }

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
                plotPanel.repaint();
            }
        };

        applyBtn.addActionListener(e -> applySettingsAction.run());

        saveBtn.addActionListener(e -> {
            applySettingsAction.run();
            saveSettings();
            dialog.dispose();
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        bp.add(applyBtn);
        bp.add(saveBtn);
        bp.add(cancelBtn);
        dialog.add(bp, BorderLayout.SOUTH);

        // Track tab switches and trigger warning dialog if dirty
        final int[] lastMainIdx = {0};
        final int[] lastFontsIdx2D = {0};
        final int[] lastTicksIdx2D = {0};
        final int[] lastFontsIdx3D = {0};
        final int[] lastTicksIdx3D = {0};

        class TabSwitchListener implements javax.swing.event.ChangeListener {
            private final JTabbedPane pane;
            private final int[] lastIdx;
            private boolean selfTriggered = false;

            TabSwitchListener(JTabbedPane pane, int[] lastIdx) {
                this.pane = pane;
                this.lastIdx = lastIdx;
            }

            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                if (selfTriggered) return;
                int currentIdx = pane.getSelectedIndex();
                if (currentIdx == lastIdx[0]) return;

                boolean dirty = isDirtySettings(
                    elevSpinner, azimSpinner, projCombo, distSpinner, padSpinner, zoomSpinner,
                    subplotsHspaceSpinner, subplotsWspaceSpinner,
                    figBgBtn, wallBgBtn, gridColorBtn, shadingCheck, ambientSpinner,
                    gridXCheck, minorTicksXCheck, minorGridXCheck, majorTickWidthXSpinner, minorTickWidthXSpinner, majorGridWidthXSpinner, majorGridStyleXCombo, minorGridWidthXSpinner, minorGridStyleXCombo,
                    gridYCheck, minorTicksYCheck, minorGridYCheck, majorTickWidthYSpinner, minorTickWidthYSpinner, majorGridWidthYSpinner, majorGridStyleYCombo, minorGridWidthYSpinner, minorGridStyleYCombo,
                    gridZCheck, minorTicksZCheck, minorGridZCheck, majorTickWidthZSpinner, minorTickWidthZSpinner, majorGridWidthZSpinner, majorGridStyleZCombo, minorGridWidthZSpinner, minorGridStyleZCombo,
                    titleFontCombo2D, titleSizeSpinner2D, titleColorBtn2D, titlePadSpinner2D,
                    labelFontCombo2D, labelSizeSpinner2D, labelColorBtn2D, labelPadSpinner2D,
                    xTicksFontCombo2D, xTicksSizeSpinner2D, xTicksColorBtn2D, xTicksPadSpinner2D,
                    yInheritCombo2D, yTicksFontCombo2D, yTicksSizeSpinner2D, yTicksColorBtn2D, yTicksPadSpinner2D,
                    titleFontCombo3D, titleSizeSpinner3D, titleColorBtn3D, titlePadSpinner3D,
                    labelFontCombo3D, labelSizeSpinner3D, labelColorBtn3D, labelPadSpinner3D,
                    xTicksFontCombo3D, xTicksSizeSpinner3D, xTicksColorBtn3D, xTicksPadSpinner3D,
                    yInheritCombo3D, yTicksFontCombo3D, yTicksSizeSpinner3D, yTicksColorBtn3D, yTicksPadSpinner3D,
                    zInheritCombo3D, zTicksFontCombo3D, zTicksSizeSpinner3D, zTicksColorBtn3D, zTicksPadSpinner3D,
                    titleFontComboPiePolar, titleSizeSpinnerPiePolar, titleColorBtnPiePolar, titlePadSpinnerPiePolar,
                    labelFontComboPiePolar, labelSizeSpinnerPiePolar, labelColorBtnPiePolar, labelPadSpinnerPiePolar,
                    radialTicksFontComboPiePolar, radialTicksSizeSpinnerPiePolar, radialTicksColorBtnPiePolar, radialTicksPadSpinnerPiePolar,
                    legendFontCombo, legendFontSizeSpinner, legendFontColorBtn
                );

                if (dirty) {
                    Object[] options = {"Apply", "Save", "Cancel"};
                    int choice = JOptionPane.showOptionDialog(dialog,
                            "You have unsaved changes. What would you like to do?",
                            "Unsaved Changes",
                            JOptionPane.YES_NO_CANCEL_OPTION,
                            JOptionPane.WARNING_MESSAGE,
                            null,
                            options,
                            options[0]);

                    if (choice == 0) { // Apply
                        applySettingsAction.run();
                        lastIdx[0] = currentIdx;
                    } else if (choice == 1) { // Save
                        applySettingsAction.run();
                        saveSettings();
                        lastIdx[0] = currentIdx;
                    } else { // Cancel / Revert
                        selfTriggered = true;
                        pane.setSelectedIndex(lastIdx[0]);
                        selfTriggered = false;
                    }
                } else {
                    lastIdx[0] = currentIdx;
                }
            }
        }

        final int[] lastFontsIdxPiePolar = {0};

        tabbedPane.addChangeListener(new TabSwitchListener(tabbedPane, lastMainIdx));
        fontsSubTab2D.addChangeListener(new TabSwitchListener(fontsSubTab2D, lastFontsIdx2D));
        ticksSubTab2D.addChangeListener(new TabSwitchListener(ticksSubTab2D, lastTicksIdx2D));
        fontsSubTab3D.addChangeListener(new TabSwitchListener(fontsSubTab3D, lastFontsIdx3D));
        ticksSubTab3D.addChangeListener(new TabSwitchListener(ticksSubTab3D, lastTicksIdx3D));
        fontsSubTabPiePolar.addChangeListener(new TabSwitchListener(fontsSubTabPiePolar, lastFontsIdxPiePolar));

        dialog.setVisible(true);
    }

    private JButton createColorButton(Color initialColor) {
        JButton btn = new JButton(" ") {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(getBackground());
                g.fillRect(4, 4, getWidth() - 8, getHeight() - 8);
                g.setColor(Color.DARK_GRAY);
                g.drawRect(4, 4, getWidth() - 8, getHeight() - 8);
            }
        };
        btn.setBackground(initialColor);
        btn.setPreferredSize(new Dimension(80, 25));
        btn.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Select Color", btn.getBackground());
            if (chosen != null) {
                btn.setBackground(chosen);
            }
        });
        return btn;
    }

    private void savePlotAsJpeg(ExampleItem item) {
        Figure currentFig = plotPanel.getFigure();
        if (currentFig == null) return;

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(item.name.toLowerCase().replace(" ", "_") + ".jpg"));
        int ret = chooser.showSaveDialog(this);
        if (ret == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".jpg")) {
                file = new File(file.getAbsolutePath() + ".jpg");
            }

            int w = plotPanel.getWidth();
            int h = plotPanel.getHeight();
            if (w <= 0) w = 800;
            if (h <= 0) h = 600;

            java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = img.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setBackground(defaultFigureBgColor);
            g2d.setColor(defaultFigureBgColor);
            g2d.fillRect(0, 0, w, h);

            SwingBackend sb = new SwingBackend(g2d, w, h);
            currentFig.draw(sb);
            g2d.dispose();

            try {
                boolean written = javax.imageio.ImageIO.write(img, "jpg", file);
                if (written) {
                    JOptionPane.showMessageDialog(this, "Successfully saved plot to:\n" + file.getAbsolutePath(),
                            "Save Successful", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to write image as JPG.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }

    // --- Inner helper classes ---

    public interface FigureBuilder {
        Figure build();
    }

    public static class ExampleItem {
        public final String category;
        public final String name;
        public final String className;
        public final FigureBuilder builder;

        public ExampleItem(String category, String name, String className, FigureBuilder builder) {
            this.category = category;
            this.name = name;
            this.className = className;
            this.builder = builder;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    private static class ExampleTreeCellRenderer extends DefaultTreeCellRenderer {
        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected,
                                                      boolean expanded, boolean leaf, int row, boolean hasFocus) {
            JLabel label = (JLabel) super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
            Object userObject = node.getUserObject();
            if (userObject instanceof ExampleItem) {
                ExampleItem item = (ExampleItem) userObject;
                label.setText(item.name);
            }
            return label;
        }
    }

    public static class DynamicClassBuilder implements FigureBuilder {
        private final String classPath;
        private final String className;
        private final String javaFilePath;

        public DynamicClassBuilder(String classPath, String className, String javaFilePath) {
            this.classPath = classPath;
            this.className = className;
            this.javaFilePath = javaFilePath;
        }

        public String getJavaFilePath() {
            return javaFilePath;
        }

        @Override
        public Figure build() {
            try {
                File tempDir = new File(classPath);
                tempDir.mkdirs();

                File javaFile = new File(javaFilePath);
                String packageName = "";
                if (javaFile.exists()) {
                    String code = new String(java.nio.file.Files.readAllBytes(javaFile.toPath()), java.nio.charset.StandardCharsets.UTF_8);
                    java.util.regex.Pattern pkgPattern = java.util.regex.Pattern.compile("^\\s*package\\s+([^;\\s]+)\\s*;", java.util.regex.Pattern.MULTILINE);
                    java.util.regex.Matcher pkgMatcher = pkgPattern.matcher(code);
                    if (pkgMatcher.find()) {
                        packageName = pkgMatcher.group(1);
                    }
                }

                String pkgPath = packageName.replace('.', '/');
                File classFile = new File(tempDir, (pkgPath.isEmpty() ? "" : pkgPath + "/") + className + ".class");

                if (javaFile.exists() && (!classFile.exists() || javaFile.lastModified() > classFile.lastModified())) {
                    javax.tools.JavaCompiler compiler = javax.tools.ToolProvider.getSystemJavaCompiler();
                    if (compiler != null) {
                        javax.tools.DiagnosticCollector<javax.tools.JavaFileObject> diagnostics = new javax.tools.DiagnosticCollector<>();
                        javax.tools.StandardJavaFileManager fileManager = compiler.getStandardFileManager(diagnostics, null, null);
                        Iterable<? extends javax.tools.JavaFileObject> compilationUnits = fileManager.getJavaFileObjectsFromFiles(java.util.Arrays.asList(javaFile));
                        List<String> options = java.util.Arrays.asList("-classpath", System.getProperty("java.class.path"), "-d", tempDir.getAbsolutePath());
                        javax.tools.JavaCompiler.CompilationTask task = compiler.getTask(null, fileManager, diagnostics, options, null, compilationUnits);
                        boolean success = task.call();
                        fileManager.close();
                        if (!success) {
                            StringBuilder sb = new StringBuilder("Auto-Compilation Failed:\n");
                            for (javax.tools.Diagnostic<? extends javax.tools.JavaFileObject> d : diagnostics.getDiagnostics()) {
                                sb.append(String.format("Line %d: %s\n", d.getLineNumber(), d.getMessage(null)));
                            }
                            throw new Exception(sb.toString());
                        }
                    }
                }

                String fullyQualifiedName = packageName.isEmpty() ? className : packageName + "." + className;
                java.net.URL[] urls = new java.net.URL[]{tempDir.toURI().toURL()};
                try (java.net.URLClassLoader classLoader = new java.net.URLClassLoader(urls, GalleryExplorer.class.getClassLoader())) {
                    Class<?> clazz = classLoader.loadClass(fullyQualifiedName);
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    if (instance instanceof FigureBuilder) {
                        return ((FigureBuilder) instance).build();
                    } else {
                        java.lang.reflect.Method method = null;
                        try {
                            method = clazz.getMethod("createFigure");
                        } catch (NoSuchMethodException e1) {
                            try {
                                method = clazz.getMethod("build");
                            } catch (NoSuchMethodException e2) {
                                try {
                                    method = clazz.getMethod("createPlot");
                                } catch (NoSuchMethodException e3) {
                                    // ignore
                                }
                            }
                        }
                        if (method != null) {
                            if (java.lang.reflect.Modifier.isStatic(method.getModifiers())) {
                                return (Figure) method.invoke(null);
                            } else {
                                return (Figure) method.invoke(instance);
                            }
                        }
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error loading cloned example: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            return new Figure();
        }
    }

    private DefaultMutableTreeNode findNodeByName(DefaultMutableTreeNode node, String name) {
        if (node.getUserObject().toString().equals(name)) {
            return node;
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            DefaultMutableTreeNode found = findNodeByName((DefaultMutableTreeNode) node.getChildAt(i), name);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private void registerUserExample(String parentName, String className, String javaFilePath, String category) {
        Properties props = new Properties();
        File registryFile = new File("user_examples.properties");
        if (registryFile.exists()) {
            try (FileInputStream fis = new FileInputStream(registryFile)) {
                props.load(fis);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        int count = Integer.parseInt(props.getProperty("user_examples.count", "0"));

        int index = -1;
        for (int i = 0; i < count; i++) {
            if (className.equals(props.getProperty("user_example." + i + ".className"))) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            index = count;
            props.setProperty("user_examples.count", String.valueOf(count + 1));
        }

        props.setProperty("user_example." + index + ".parentName", parentName);
        props.setProperty("user_example." + index + ".className", className);
        props.setProperty("user_example." + index + ".javaFilePath", javaFilePath);
        props.setProperty("user_example." + index + ".category", category);

        try (FileOutputStream fos = new FileOutputStream(registryFile)) {
            props.store(fos, "Registered Cloned User Examples");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadUserExamples(DefaultMutableTreeNode rootNode) {
        File registryFile = new File("user_examples.properties");
        if (!registryFile.exists()) return;
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(registryFile)) {
            props.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        int count = Integer.parseInt(props.getProperty("user_examples.count", "0"));
        for (int i = 0; i < count; i++) {
            String parentName = props.getProperty("user_example." + i + ".parentName");
            String className = props.getProperty("user_example." + i + ".className");
            String javaFilePath = props.getProperty("user_example." + i + ".javaFilePath");
            String category = props.getProperty("user_example." + i + ".category");

            if (parentName != null && className != null && javaFilePath != null) {
                DefaultMutableTreeNode parentNode = findNodeByName(rootNode, parentName);
                if (parentNode != null) {
                    DefaultMutableTreeNode userExamplesNode = null;
                    for (int j = 0; j < parentNode.getChildCount(); j++) {
                        DefaultMutableTreeNode child = (DefaultMutableTreeNode) parentNode.getChildAt(j);
                        if ("User examples".equals(child.getUserObject())) {
                            userExamplesNode = child;
                            break;
                        }
                    }
                    if (userExamplesNode == null) {
                        userExamplesNode = new DefaultMutableTreeNode("User examples");
                        parentNode.add(userExamplesNode);
                    }

                    ExampleItem clonedItem = new ExampleItem(
                        category != null ? category : "",
                        className,
                        className,
                        new DynamicClassBuilder(System.getProperty("user.dir") + "/target/dynamic_classes", className, javaFilePath)
                    );
                    userExamplesNode.add(new DefaultMutableTreeNode(clonedItem));
                }
            }
        }
    }

    private void deleteUserExample(DefaultMutableTreeNode node, ExampleItem item) {
        File registryFile = new File("user_examples.properties");
        if (!registryFile.exists()) return;
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(registryFile)) {
            props.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        int count = Integer.parseInt(props.getProperty("user_examples.count", "0"));
        int deleteIndex = -1;
        String javaFilePath = null;

        for (int i = 0; i < count; i++) {
            String className = props.getProperty("user_example." + i + ".className");
            if (item.className.equals(className)) {
                deleteIndex = i;
                javaFilePath = props.getProperty("user_example." + i + ".javaFilePath");
                break;
            }
        }

        if (deleteIndex == -1) {
            JOptionPane.showMessageDialog(this, "Could not find example in registry.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 1. Delete java file
        if (javaFilePath != null) {
            File javaFile = new File(javaFilePath);
            if (javaFile.exists()) {
                if (!javaFile.delete()) {
                    System.err.println("Warning: could not delete java file " + javaFile.getAbsolutePath());
                }
            }
        }

        // 2. Remove from registry and shift remaining items
        for (int i = deleteIndex; i < count - 1; i++) {
            props.setProperty("user_example." + i + ".parentName", props.getProperty("user_example." + (i + 1) + ".parentName"));
            props.setProperty("user_example." + i + ".className", props.getProperty("user_example." + (i + 1) + ".className"));
            props.setProperty("user_example." + i + ".javaFilePath", props.getProperty("user_example." + (i + 1) + ".javaFilePath"));
            props.setProperty("user_example." + i + ".category", props.getProperty("user_example." + (i + 1) + ".category"));
        }

        // Remove last item keys
        int lastIndex = count - 1;
        props.remove("user_example." + lastIndex + ".parentName");
        props.remove("user_example." + lastIndex + ".className");
        props.remove("user_example." + lastIndex + ".javaFilePath");
        props.remove("user_example." + lastIndex + ".category");

        props.setProperty("user_examples.count", String.valueOf(lastIndex));

        try (FileOutputStream fos = new FileOutputStream(registryFile)) {
            props.store(fos, "Registered Cloned User Examples");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Remove node from originalRoot
        removeNodeFromOriginalRoot(item);

        // 4. Remove node from the JTree
        DefaultMutableTreeNode parent = (DefaultMutableTreeNode) node.getParent();
        if (parent != null) {
            javax.swing.tree.DefaultTreeModel model = (javax.swing.tree.DefaultTreeModel) tree.getModel();
            model.removeNodeFromParent(node);
            
            // If "User examples" node becomes empty, remove it as well!
            if (parent.getChildCount() == 0 && "User examples".equals(parent.getUserObject().toString())) {
                model.removeNodeFromParent(parent);
            }
        }

        JOptionPane.showMessageDialog(this, "User example deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
    }

    private JPanel createAnimationControlPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 242, 245));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 1, 0, new Color(218, 220, 224)),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));

        JPanel row1 = new JPanel(new BorderLayout(15, 0));
        row1.setOpaque(false);

        animPlayButton = new JButton("Play");
        animPlayButton.setPreferredSize(new Dimension(90, 26));
        animPlayButton.setFont(new Font("SansSerif", Font.BOLD, 11));
        animPlayButton.setBackground(new Color(230, 230, 230));
        animPlayButton.setForeground(Color.BLACK);
        animPlayButton.setIcon(new PlayIcon());
        animPlayButton.setFocusPainted(false);
        animPlayButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        animFrameSlider = new JSlider(0, 100, 0);
        animFrameSlider.setOpaque(false);

        animFrameLabel = new JLabel("Frame: 0 / 100");
        animFrameLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        animFrameLabel.setPreferredSize(new Dimension(100, 26));

        row1.add(animPlayButton, BorderLayout.WEST);
        row1.add(animFrameSlider, BorderLayout.CENTER);
        row1.add(animFrameLabel, BorderLayout.EAST);

        JPanel row2 = new JPanel(new BorderLayout());
        row2.setOpaque(false);
        row2.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        JPanel speedPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        speedPanel.setOpaque(false);
        JLabel speedLabel = new JLabel("Delay (ms):");
        speedLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        animSpeedSlider = new JSlider(10, 1000, 40);
        animSpeedSlider.setOpaque(false);
        animSpeedSlider.setPreferredSize(new Dimension(150, 18));
        speedPanel.add(speedLabel);
        speedPanel.add(animSpeedSlider);

        row2.add(speedPanel, BorderLayout.WEST);

        panel.add(row1, BorderLayout.NORTH);
        panel.add(row2, BorderLayout.SOUTH);

        // Actions
        animPlayButton.addActionListener(e -> {
            if (animTimer != null && animTimer.isRunning()) {
                pauseAnimation();
            } else {
                playAnimation();
            }
        });

        animFrameSlider.addChangeListener(e -> {
            if (animFrameSlider.getValueIsAdjusting() && currentAnimatable != null) {
                setAnimationFrame(animFrameSlider.getValue());
            }
        });

        animSpeedSlider.addChangeListener(e -> {
            if (animTimer != null) {
                animTimer.setDelay(animSpeedSlider.getValue());
            }
        });

        return panel;
    }

    private void playAnimation() {
        if (animTimer != null) {
            animPlayButton.setText("Stop");
            animPlayButton.setIcon(new StopIcon());
            animPlayButton.setForeground(new Color(220, 53, 69));
            animTimer.start();
        }
    }

    private void pauseAnimation() {
        if (animTimer != null) {
            animPlayButton.setText("Play");
            animPlayButton.setIcon(new PlayIcon());
            animPlayButton.setForeground(Color.BLACK);
            animTimer.stop();
        }
    }

    private void setAnimationFrame(int index) {
        if (currentAnimatable != null && currentAnimFigure != null) {
            animCurrentFrame = index;
            currentAnimatable.updateFrame(animCurrentFrame, currentAnimFigure);
            animFrameLabel.setText("Frame: " + animCurrentFrame + " / " + animTotalFrames);
            if (animFrameSlider.getValue() != animCurrentFrame) {
                animFrameSlider.setValue(animCurrentFrame);
            }
            plotPanel.repaint();
        }
    }

    private void advanceAnimationFrame() {
        if (currentAnimatable != null) {
            int next = animCurrentFrame + 1;
            if (next >= animTotalFrames) {
                setAnimationFrame(0);
                pauseAnimation();
            } else {
                setAnimationFrame(next);
            }
        }
    }

    public static void main(String[] args) {
        String settingsFileName = "explorer_settings.properties";
        if (args.length > 0 && !args[0].isEmpty()) {
            settingsFileName = args[0];
        }
        final String finalSettingsFile = settingsFileName;

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new GalleryExplorer(finalSettingsFile).setVisible(true);
        });
    }

    private void filterTree(String query) {
        if (query.isEmpty()) {
            tree.setModel(new javax.swing.tree.DefaultTreeModel(originalRoot));
            for (int i = 0; i < tree.getRowCount(); i++) {
                tree.expandRow(i);
            }
            return;
        }
        
        DefaultMutableTreeNode filteredRoot = copyFilteredNode(originalRoot, query.toLowerCase());
        tree.setModel(new javax.swing.tree.DefaultTreeModel(filteredRoot != null ? filteredRoot : new DefaultMutableTreeNode("No results")));
        
        for (int i = 0; i < tree.getRowCount(); i++) {
            tree.expandRow(i);
        }
    }

    private DefaultMutableTreeNode copyFilteredNode(DefaultMutableTreeNode node, String query) {
        Object userObj = node.getUserObject();
        boolean matches = false;
        
        if (userObj instanceof ExampleItem) {
            ExampleItem item = (ExampleItem) userObj;
            if (item.name.toLowerCase().contains(query) || item.className.toLowerCase().contains(query)) {
                matches = true;
            }
        } else if (userObj instanceof String) {
            String str = (String) userObj;
            if (str.toLowerCase().contains(query)) {
                matches = true;
            }
        }
        
        if (node.isLeaf()) {
            return matches ? new DefaultMutableTreeNode(userObj) : null;
        }
        
        DefaultMutableTreeNode copy = new DefaultMutableTreeNode(userObj);
        boolean hasMatchingChild = false;
        
        for (int i = 0; i < node.getChildCount(); i++) {
            DefaultMutableTreeNode child = (DefaultMutableTreeNode) node.getChildAt(i);
            DefaultMutableTreeNode filteredChild = copyFilteredNode(child, query);
            if (filteredChild != null) {
                copy.add(filteredChild);
                hasMatchingChild = true;
            }
        }
        
        if (matches || hasMatchingChild) {
            return copy;
        }
        
        return null;
    }

    private void removeNodeFromOriginalRoot(ExampleItem item) {
        removeNodeFromNode(originalRoot, item);
    }
    
    private boolean removeNodeFromNode(DefaultMutableTreeNode parent, ExampleItem item) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            DefaultMutableTreeNode child = (DefaultMutableTreeNode) parent.getChildAt(i);
            if (child.getUserObject() instanceof ExampleItem) {
                ExampleItem childItem = (ExampleItem) child.getUserObject();
                if (childItem.className.equals(item.className)) {
                    parent.remove(child);
                    return true;
                }
            }
            if (removeNodeFromNode(child, item)) {
                if (child.getChildCount() == 0 && "User examples".equals(child.getUserObject().toString())) {
                    parent.remove(child);
                }
                return true;
            }
        }
        return false;
    }

    private static class PlayIcon implements javax.swing.Icon {
        @Override
        public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(40, 167, 69));
            int[] xPoints = {x + 4, x + 4, x + 16};
            int[] yPoints = {y + 2, y + 14, y + 8};
            g2.fillPolygon(xPoints, yPoints, 3);
            g2.dispose();
        }
        @Override
        public int getIconWidth() { return 18; }
        @Override
        public int getIconHeight() { return 16; }
    }

    private static class StopIcon implements javax.swing.Icon {
        @Override
        public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(220, 53, 69));
            g2.fillRect(x + 3, y + 3, 10, 10);
            g2.dispose();
        }
        @Override
        public int getIconWidth() { return 16; }
        @Override
        public int getIconHeight() { return 16; }
    }
}
