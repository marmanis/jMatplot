package org.marmanis.jMatplot.core;

import org.marmanis.jMatplot.backend.Backend;
import java.awt.Color;
import java.awt.geom.Path2D;

/**
 * A polar coordinate axes supporting angular (theta) and radial (r) grids and plots.
 */
public class PolarAxes extends Axes {
    private double rMax = 2.0;
    private double[] rTicks = {0.5, 1.0, 1.5, 2.0};
    private double rLabelPosition = -22.5; // in degrees
    private boolean grid = true;

    private String thetaFontName = "SansSerif";
    private int thetaFontSize = 9;
    private Color thetaFontColor = Color.BLACK;

    private String rTicksFontName = "SansSerif";
    private int rTicksFontSize = 8;
    private Color rTicksFontColor = new Color(80, 80, 80);

    private static final Color GRID_COLOR = new Color(0xCC, 0xCC, 0xCC);
    private static final Color SPINE_COLOR = new Color(0x20, 0x20, 0x20);
    private static final Color BACKGROUND_COLOR = Color.WHITE;

    public PolarAxes(Figure figure) {
        super(figure);
        setAspectEqual(true);
        axis("off"); // turn off default Cartesian spines/ticks
        updateLimits();
    }

    public String getThetaFontName() { return thetaFontName; }
    public void setThetaFontName(String thetaFontName) { this.thetaFontName = thetaFontName; }

    public int getThetaFontSize() { return thetaFontSize; }
    public void setThetaFontSize(int thetaFontSize) { this.thetaFontSize = thetaFontSize; }

    public Color getThetaFontColor() { return thetaFontColor; }
    public void setThetaFontColor(Color thetaFontColor) { this.thetaFontColor = thetaFontColor; }

    public String getRTicksFontName() { return rTicksFontName; }
    public void setRTicksFontName(String rTicksFontName) { this.rTicksFontName = rTicksFontName; }

    public int getRTicksFontSize() { return rTicksFontSize; }
    public void setRTicksFontSize(int rTicksFontSize) { this.rTicksFontSize = rTicksFontSize; }

    public Color getRTicksFontColor() { return rTicksFontColor; }
    public void setRTicksFontColor(Color rTicksFontColor) { this.rTicksFontColor = rTicksFontColor; }

    private void updateLimits() {
        setXLim(-rMax * 1.35, rMax * 1.35);
        setYLim(-rMax * 1.35, rMax * 1.35);
    }

    public void setRMax(double rMax) {
        this.rMax = rMax;
        updateLimits();
    }

    public double getRMax() {
        return rMax;
    }

    public void setRTicks(double[] rTicks) {
        this.rTicks = rTicks;
    }

    public double[] getRTicks() {
        return rTicks;
    }

    public void setRLabelPosition(double rLabelPosition) {
        this.rLabelPosition = rLabelPosition;
    }

    public double getRLabelPosition() {
        return rLabelPosition;
    }

    public void setGrid(boolean grid) {
        this.grid = grid;
    }

    @Override
    public Line2D plot(double[] theta, double[] r) {
        final double[] origTheta = theta.clone();
        final double[] origR = r.clone();

        Line2D line = new Line2D(new double[theta.length], new double[theta.length]) {
            @Override
            public void draw(Backend backend) {
                double sf = Math.max(0.01, getScaleFactor());
                double[] x = getXData();
                double[] y = getYData();
                for (int i = 0; i < origTheta.length; i++) {
                    x[i] = origR[i] * sf * Math.cos(origTheta[i]);
                    y[i] = origR[i] * sf * Math.sin(origTheta[i]);
                }
                super.draw(backend);
            }
        };
        addArtist(line);
        return line;
    }

    public Line2D plot(double[] theta, double[] r, String fmt) {
        Line2D line = plot(theta, r);
        if (fmt != null) {
            if (fmt.contains("r")) line.setColor(Color.RED);
            else if (fmt.contains("g")) line.setColor(Color.GREEN);
            else if (fmt.contains("b")) line.setColor(Color.BLUE);
            else if (fmt.contains("k")) line.setColor(Color.BLACK);
        }
        return line;
    }

    @Override
    public Scatter scatter(double[] theta, double[] r) {
        return scatter(theta, r, null, null, 1.0f);
    }

    @Override
    public Scatter scatter(double[] theta, double[] r, float[] sizes, Color[] colors, float alpha) {
        final double[] origTheta = theta.clone();
        final double[] origR = r.clone();

        Scatter sc = new Scatter(new double[theta.length], new double[theta.length]) {
            @Override
            public void draw(Backend backend) {
                double sf = Math.max(0.01, getScaleFactor());
                double[] x = getXData();
                double[] y = getYData();
                for (int i = 0; i < origTheta.length; i++) {
                    x[i] = origR[i] * sf * Math.cos(origTheta[i]);
                    y[i] = origR[i] * sf * Math.sin(origTheta[i]);
                }
                super.draw(backend);
            }
        };
        if (sizes != null) sc.setPerSizes(sizes);
        if (colors != null) sc.setPerColors(colors);
        sc.setGlobalAlpha(alpha);
        addArtist(sc);
        return sc;
    }

    /**
     * Draw pie wedges as polar bars.
     */
    public void bar(double[] theta, double[] r, double width, double bottom, Color[] colors, float alpha) {
        for (int i = 0; i < theta.length; i++) {
            final int idx = i;
            final double th = theta[i];
            final double origVal = r[i];
            final double btm = bottom;
            final double w = width;

            Artist wedge = new Artist() {
                @Override
                public void draw(Backend backend) {
                    double sf = Math.max(0.01, getScaleFactor());
                    double start = Math.toDegrees(th - w / 2.0);
                    double extent = Math.toDegrees(w);
                    double r_out = (btm + origVal) * sf;
                    double r_in = btm * sf;
                    double w_width = (r_out > 0) ? (r_out - r_in) : 1.0;

                    Path2D.Double path = createWedgePath(0, 0, r_out, w_width, start, extent);
                    Color c = (colors != null) ? colors[idx % colors.length] : Color.BLUE;
                    if (alpha < 1f) {
                        c = new Color(c.getRed(), c.getGreen(), c.getBlue(), (int)(alpha * 255));
                    }
                    backend.drawPath(path, Color.WHITE, c, 1.5f);
                }
            };
            addArtist(wedge);
        }
        double maxR = 0;
        for (double val : r) {
            maxR = Math.max(maxR, bottom + val);
        }
        setRMax(maxR);
    }

    private Path2D.Double createCirclePath(double cx, double cy, double r) {
        Path2D.Double path = new Path2D.Double();
        int steps = 100;
        for (int i = 0; i <= steps; i++) {
            double a = (2.0 * Math.PI * i) / steps;
            double x = cx + r * Math.cos(a);
            double y = cy + r * Math.sin(a);
            if (i == 0) path.moveTo(x, y);
            else path.lineTo(x, y);
        }
        path.closePath();
        return path;
    }

    private Path2D.Double createWedgePath(double cx, double cy, double r_out, double w_width, double start, double extent) {
        Path2D.Double path = new Path2D.Double();
        double r_in = Math.max(0.0, r_out - w_width);

        int steps = Math.max(16, (int) (Math.abs(extent) / 2.0));

        for (int i = 0; i <= steps; i++) {
            double a = Math.toRadians(start + (extent * i) / steps);
            double x = cx + r_out * Math.cos(a);
            double y = cy + r_out * Math.sin(a);
            if (i == 0) path.moveTo(x, y);
            else path.lineTo(x, y);
        }

        if (r_in <= 0.001) {
            path.lineTo(cx, cy);
        } else {
            for (int i = steps; i >= 0; i--) {
                double a = Math.toRadians(start + (extent * i) / steps);
                double x = cx + r_in * Math.cos(a);
                double y = cy + r_in * Math.sin(a);
                path.lineTo(x, y);
            }
        }

        path.closePath();
        return path;
    }

    @Override
    public void draw(Backend backend) {
        if (!isVisible()) return;

        // Stationary Polar Frame Limit
        double limitVal = rMax * 1.35;
        double exMin = -limitVal, exMax = limitVal;
        double eyMin = -limitVal, eyMax = limitVal;

        java.awt.geom.Rectangle2D position = getPosition();
        backend.setViewport(position.getX(), position.getY(), position.getWidth(), position.getHeight());

        double vw = backend.getVw();
        double vh = backend.getVh();
        if (vw > 0 && vh > 0) {
            double dx = exMax - exMin;
            double dy = eyMax - eyMin;
            double targetRatio = vw / vh;
            double currentRatio = dx / dy;
            if (currentRatio < targetRatio) {
                double newDx = dy * targetRatio;
                double cx = (exMin + exMax) / 2.0;
                exMin = cx - newDx / 2.0;
                exMax = cx + newDx / 2.0;
            } else if (currentRatio > targetRatio) {
                double newDy = dx / targetRatio;
                double cy = (eyMin + eyMax) / 2.0;
                eyMin = cy - newDy / 2.0;
                eyMax = cy + newDy / 2.0;
            }
        }

        backend.setLimits(exMin, exMax, eyMin, eyMax);
        backend.setLogScales(false, false);

        // 1. Circular white background (stationary frame of radius rMax)
        Path2D.Double bgCircle = createCirclePath(0, 0, rMax);
        backend.drawPath(bgCircle, SPINE_COLOR, BACKGROUND_COLOR, 1.2f);

        // 2. Stationary Grid lines (radial 45-degree rays and theta labels)
        if (grid) {
            double[] angles = {0, 45, 90, 135, 180, 225, 270, 315};
            float[] dash = {2f, 2f};
            for (double ang : angles) {
                double rad = Math.toRadians(ang);
                backend.drawLine(0, 0, rMax * Math.cos(rad), rMax * Math.sin(rad), GRID_COLOR, 0.8f, dash,
                                 java.awt.BasicStroke.JOIN_MITER, java.awt.BasicStroke.CAP_BUTT);
            }

            // Concentric circular grid lines (scaled dynamically by scaleFactor inside white circle)
            double sf = Math.max(0.01, getScaleFactor());
            for (double rt : rTicks) {
                double scaledRt = rt * sf;
                if (scaledRt > rMax) continue;
                Path2D.Double circ = createCirclePath(0, 0, scaledRt);
                backend.drawPath(circ, GRID_COLOR, null, 0.8f);
            }

            // Theta angular labels (stationary around outer circle)
            for (double ang : angles) {
                double rad = Math.toRadians(ang);
                double labelR = rMax * (1.0 + getLabelPadding() * 0.008);
                double lx = labelR * Math.cos(rad);
                double ly = labelR * Math.sin(rad);
                double sx = backend.transformX(lx);
                double sy = backend.transformY(ly);
                String text = String.format("%.0f°", ang);
                double tw = backend.measureTextWidth(text, thetaFontName, thetaFontSize);

                double offX = -tw / 2.0;
                double offY = 4;
                if (Math.abs(Math.cos(rad)) > 0.3) {
                    offX = (Math.cos(rad) > 0) ? 4 : -tw - 4;
                }
                if (Math.abs(Math.sin(rad)) > 0.3) {
                    offY = (Math.sin(rad) > 0) ? -4 : 12;
                }
                backend.drawScreenText(text, sx + offX, sy + offY, thetaFontColor, thetaFontName, thetaFontSize);
            }

            // Radial value labels along rLabelPosition (scaled dynamically by scaleFactor)
            double radLabel = Math.toRadians(rLabelPosition);
            for (double rt : rTicks) {
                double scaledRt = rt * sf;
                if (scaledRt > rMax || scaledRt == 0.0) continue;
                double lx = scaledRt * Math.cos(radLabel);
                double ly = scaledRt * Math.sin(radLabel);
                double sx = backend.transformX(lx);
                double sy = backend.transformY(ly);
                String text = String.format("%.1f", rt);
                double tw = backend.measureTextWidth(text, rTicksFontName, rTicksFontSize);
                backend.drawScreenText(text, sx - tw / 2.0, sy + 3, rTicksFontColor, rTicksFontName, rTicksFontSize);
            }
        }

        // 3. Draw polar data artists (dynamically scaled inside white circle)
        backend.setDataClip(true);
        for (Artist a : getArtists()) {
            a.draw(backend);
        }
        backend.setDataClip(false);
    }
}
