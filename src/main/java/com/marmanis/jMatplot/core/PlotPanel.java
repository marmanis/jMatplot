package com.marmanis.jMatplot.core;

import com.marmanis.jMatplot.backend.SwingBackend;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

/**
 * A JPanel that renders a jMatplot Figure.
 */
public class PlotPanel extends JPanel {
    private Figure figure;
    private Point lastMousePoint = null;
    private double entirePlotScale = 1.0;
    private Axes activeAxes = null;

    public PlotPanel(Figure figure) {
        this.figure = figure;
        setBackground(Color.WHITE);
        setupInteraction();
        setupKeyboardZoom();
    }

    public void setFigure(Figure figure) {
        this.figure = figure;
        this.entirePlotScale = 1.0;
        repaint();
    }

    public Figure getFigure() {
        return figure;
    }

    private void setupInteraction() {
        MouseAdapter adapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                lastMousePoint = e.getPoint();
                activeAxes = null;
                if (figure != null) {
                    double mx = e.getX();
                    double my = e.getY();
                    double w = getWidth();
                    double h = getHeight();

                    for (Axes ax : figure.getAxes()) {
                        java.awt.geom.Rectangle2D pos = ax.getPosition();
                        double vx = pos.getX() * w;
                        double vy = (1.0 - pos.getY() - pos.getHeight()) * h;
                        double vw = pos.getWidth() * w;
                        double vh = pos.getHeight() * h;

                        if (!(ax instanceof Axes3D) && mx >= vx && mx <= vx + vw && my >= vy && my <= vy + vh) {
                            activeAxes = ax;
                            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                            break;
                        }
                    }
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                activeAxes = null;
                lastMousePoint = null;
                setCursor(Cursor.getDefaultCursor());
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (lastMousePoint == null) return;
                int dx = e.getX() - lastMousePoint.x;
                int dy = e.getY() - lastMousePoint.y;
                lastMousePoint = e.getPoint();

                if (activeAxes != null) {
                    double w = getWidth();
                    double h = getHeight();
                    java.awt.geom.Rectangle2D pos = activeAxes.getPosition();
                    double vw = pos.getWidth() * w;
                    double vh = pos.getHeight() * h;

                    activeAxes.pan(dx, dy, vw, vh);
                    repaint();
                } else {
                    boolean updated = false;
                    if (figure != null) {
                        for (Axes ax : figure.getAxes()) {
                            if (ax instanceof Axes3D) {
                                Axes3D ax3d = (Axes3D) ax;
                                // Azimuth change (horizontal drag)
                                ax3d.setAzimuth(ax3d.getAzim() - dx * 0.5);
                                // Elevation change (vertical drag)
                                ax3d.setElevation(ax3d.getElev() + dy * 0.5);
                                updated = true;
                            }
                        }
                    }
                    if (updated) {
                        repaint();
                    }
                }
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                double amount = e.getPreciseWheelRotation();
                boolean has3D = false;
                if (figure != null) {
                    for (Axes ax : figure.getAxes()) {
                        if (ax instanceof Axes3D) {
                            has3D = true;
                            break;
                        }
                    }
                }
                if (e.isControlDown()) {
                    // Holding Ctrl zooms the viewport itself (amount of screen space)
                    zoomViewport(-amount * 0.05);
                } else if (!has3D && e.isShiftDown()) {
                    zoomEntirePlot(-amount * 0.05);
                } else {
                    // Scroll up (negative amount) zooms in, scroll down zooms out the plot inside
                    zoom(-amount * 0.05);
                }
            }
        };
        addMouseListener(adapter);
        addMouseMotionListener(adapter);
        addMouseWheelListener(adapter);
    }

    private void setupKeyboardZoom() {
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        // Bind Ctrl + Plus keys (equals key, shifted equals, and numpad add)
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_EQUALS, InputEvent.CTRL_DOWN_MASK), "zoomIn");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_EQUALS, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK), "zoomIn");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ADD, InputEvent.CTRL_DOWN_MASK), "zoomIn");

        // Bind Ctrl + Minus keys (minus key, and numpad subtract)
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_MINUS, InputEvent.CTRL_DOWN_MASK), "zoomOut");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_SUBTRACT, InputEvent.CTRL_DOWN_MASK), "zoomOut");

        actionMap.put("zoomIn", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                zoom(0.05);
            }
        });

        actionMap.put("zoomOut", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                zoom(-0.05);
            }
        });
    }

    private void zoom(double amount) {
        if (figure == null) return;
        boolean updated = false;
        for (Axes ax : figure.getAxes()) {
            double sf = ax.getScaleFactor();
            ax.setScaleFactor(sf + amount);
            updated = true;
        }
        if (updated) {
            repaint();
        }
    }

    private void zoomViewport(double amount) {
        if (figure == null) return;
        boolean updated = false;
        for (Axes ax : figure.getAxes()) {
            double vs = ax.getViewportScale();
            ax.setViewportScale(vs + amount);
            updated = true;
        }
        if (updated) {
            repaint();
        }
    }

    private void zoomEntirePlot(double amount) {
        entirePlotScale += amount;
        entirePlotScale = Math.max(0.1, Math.min(10.0, entirePlotScale));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (figure != null) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setBackground(getBackground());
            
            SwingBackend backend = new SwingBackend(g2d, getWidth(), getHeight());
            backend.clear();
            
            java.awt.geom.AffineTransform oldXform = g2d.getTransform();
            if (entirePlotScale != 1.0) {
                double cx = getWidth() / 2.0;
                double cy = getHeight() / 2.0;
                g2d.translate(cx, cy);
                g2d.scale(entirePlotScale, entirePlotScale);
                g2d.translate(-cx, -cy);
            }
            
            figure.draw(backend);
            
            g2d.setTransform(oldXform);
        }
    }
}
