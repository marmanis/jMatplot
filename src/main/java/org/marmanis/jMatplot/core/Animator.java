package org.marmanis.jMatplot.core;

import org.marmanis.jMatplot.backend.SwingBackend;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.FileImageOutputStream;
import javax.imageio.stream.ImageOutputStream;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * Enables producing animations by displaying a series of plots.
 */
public class Animator {

    @FunctionalInterface
    public interface FrameUpdateListener {
        /**
         * Invoked to update the figure for the given frame index.
         *
         * @param frameIndex the current frame index (0-based)
         * @param fig the figure to update
         */
        void update(int frameIndex, Figure fig);
    }

    private final Figure fig;
    private final FrameUpdateListener listener;
    private final int totalFrames;
    private int intervalMs;

    // Playback state
    private int currentFrame = 0;
    private boolean playing = false;
    private Timer timer;

    // GUI components
    private JFrame frame;
    private JPanel playerPanel;
    private PlotPanel plotPanel;
    private JButton playButton;
    private JSlider frameSlider;
    private JLabel frameLabel;
    private JSlider speedSlider;

    public Animator(Figure fig, FrameUpdateListener listener, int totalFrames, int intervalMs) {
        this.fig = fig;
        this.listener = listener;
        this.totalFrames = totalFrames;
        this.intervalMs = intervalMs;
    }

    /**
     * Build (once) and return the embeddable player: the plot together with the
     * Play/Pause, frame-scrubber, delay and Save-as-GIF controls, as a single
     * component suitable for docking into another Swing container (e.g. a tab).
     * Call {@link #stop()} before discarding it to release the playback timer.
     *
     * @return the player component
     */
    public JComponent getComponent() {
        if (playerPanel == null) {
            playerPanel = buildUI();
            setFrame(0);
        }
        return playerPanel;
    }

    /** @return the plot panel showing the current frame (for host actions). */
    public PlotPanel getPlotPanel() {
        getComponent();
        return plotPanel;
    }

    /** @return the figure being animated. */
    public Figure getFigure() {
        return fig;
    }

    /** Stop playback and release the timer (call when discarding an embedded player). */
    public void stop() {
        playing = false;
        if (timer != null) {
            timer.stop();
        }
    }

    /**
     * Launch the interactive player in its own window.
     */
    public void show() {
        if (frame != null) {
            frame.toFront();
            return;
        }

        JComponent panel = getComponent();
        plotPanel.setPreferredSize(new Dimension(800, 600));

        frame = new JFrame("jMatplot Animator");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(panel, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel buildUI() {
        JPanel root = new JPanel(new BorderLayout());

        plotPanel = new PlotPanel(fig);
        plotPanel.setPreferredSize(new Dimension(400, 360));
        root.add(plotPanel, BorderLayout.CENTER);

        // Control Panel
        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.setBackground(new Color(240, 242, 245));
        controlPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(218, 220, 224)),
                new EmptyBorder(10, 15, 10, 15)
        ));

        // Row 1: Play/Pause, Frame Scrubber, Label
        JPanel row1 = new JPanel(new BorderLayout(15, 0));
        row1.setOpaque(false);

        playButton = new JButton("Play");
        playButton.setPreferredSize(new Dimension(90, 30));
        playButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        playButton.setBackground(new Color(230, 230, 230));
        playButton.setForeground(Color.BLACK);
        playButton.setIcon(new PlayIcon());
        playButton.setFocusPainted(false);
        playButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        frameSlider = new JSlider(0, totalFrames - 1, 0);
        frameSlider.setOpaque(false);

        frameLabel = new JLabel("Frame: 0 / " + totalFrames);
        frameLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        frameLabel.setPreferredSize(new Dimension(120, 30));

        row1.add(playButton, BorderLayout.WEST);
        row1.add(frameSlider, BorderLayout.CENTER);
        row1.add(frameLabel, BorderLayout.EAST);

        // Row 2: Speed/Interval Slider, Save to GIF
        JPanel row2 = new JPanel(new BorderLayout());
        row2.setOpaque(false);
        row2.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        JPanel speedPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        speedPanel.setOpaque(false);
        JLabel speedLabel = new JLabel("Delay (ms):");
        speedLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        speedSlider = new JSlider(10, 1000, intervalMs);
        speedSlider.setOpaque(false);
        speedSlider.setPreferredSize(new Dimension(200, 20));
        speedPanel.add(speedLabel);
        speedPanel.add(speedSlider);

        JButton saveButton = new JButton("Save as GIF...");
        saveButton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        saveButton.setPreferredSize(new Dimension(120, 30));
        saveButton.setFocusPainted(false);

        row2.add(speedPanel, BorderLayout.WEST);
        row2.add(saveButton, BorderLayout.EAST);

        controlPanel.add(row1, BorderLayout.NORTH);
        controlPanel.add(row2, BorderLayout.SOUTH);
        root.add(controlPanel, BorderLayout.SOUTH);

        // Timer initialization
        timer = new Timer(intervalMs, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                advanceFrame();
            }
        });

        // Event Listeners
        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playing) {
                    pause();
                } else {
                    play();
                }
            }
        });

        frameSlider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                if (frameSlider.getValueIsAdjusting()) {
                    setFrame(frameSlider.getValue());
                }
            }
        });

        speedSlider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                intervalMs = speedSlider.getValue();
                timer.setDelay(intervalMs);
            }
        });

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pause();
                java.awt.Component parent = SwingUtilities.getWindowAncestor(root);
                JFileChooser chooser = new JFileChooser();
                chooser.setSelectedFile(new File("animation.gif"));
                if (chooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    try {
                        saveAsGif(file, 800, 600, intervalMs);
                        JOptionPane.showMessageDialog(parent, "GIF saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(parent, "Failed to save GIF: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        return root;
    }

    private void play() {
        playing = true;
        playButton.setText("Stop");
        playButton.setIcon(new StopIcon());
        playButton.setForeground(new Color(220, 53, 69));
        timer.start();
    }

    private void pause() {
        playing = false;
        playButton.setText("Play");
        playButton.setIcon(new PlayIcon());
        playButton.setForeground(Color.BLACK);
        timer.stop();
    }

    private void setFrame(int index) {
        currentFrame = index;
        listener.update(currentFrame, fig);
        if (frameLabel != null) {
            frameLabel.setText("Frame: " + currentFrame + " / " + totalFrames);
        }
        if (frameSlider != null && frameSlider.getValue() != currentFrame) {
            frameSlider.setValue(currentFrame);
        }
        if (plotPanel != null) {
            plotPanel.repaint();
        }
    }

    private void advanceFrame() {
        int next = currentFrame + 1;
        if (next >= totalFrames) {
            setFrame(0);
            pause();
        } else {
            setFrame(next);
        }
    }

    /**
     * Save the entire animation sequence as a looping animated GIF.
     *
     * @param file the destination GIF file
     * @param width width in pixels
     * @param height height in pixels
     * @param delayMs frame delay in milliseconds
     */
    public void saveAsGif(File file, int width, int height, int delayMs) throws Exception {
        try (ImageOutputStream ios = new FileImageOutputStream(file)) {
            GifSequenceWriter writer = new GifSequenceWriter(ios, BufferedImage.TYPE_INT_RGB, delayMs, true);

            // Render each frame off-screen and write to the sequence
            for (int f = 0; f < totalFrames; f++) {
                listener.update(f, fig);

                BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
                Graphics2D g2 = img.createGraphics();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(fig.getBgColor() != null ? fig.getBgColor() : Color.WHITE);
                g2.fillRect(0, 0, width, height);

                SwingBackend backend = new SwingBackend(g2, width, height);
                fig.draw(backend);
                g2.dispose();

                writer.writeToSequence(img);
            }

            writer.close();
        }
    }

    /**
     * Helper to write animated GIF sequence using native javax.imageio library.
     */
    private static class GifSequenceWriter {
        private final ImageWriter gifWriter;
        private final ImageWriteParam imageWriteParam;
        private final IIOMetadata imageMetaData;

        public GifSequenceWriter(ImageOutputStream outputStream, int imageType, int timeBetweenFramesMS, boolean loopContinuously) throws IOException {
            gifWriter = ImageIO.getImageWritersBySuffix("gif").next();
            imageWriteParam = gifWriter.getDefaultWriteParam();
            ImageTypeSpecifier imageTypeSpecifier = ImageTypeSpecifier.createFromBufferedImageType(imageType);

            imageMetaData = gifWriter.getDefaultImageMetadata(imageTypeSpecifier, imageWriteParam);

            String metaFormatName = imageMetaData.getNativeMetadataFormatName();
            IIOMetadataNode root = (IIOMetadataNode) imageMetaData.getAsTree(metaFormatName);

            IIOMetadataNode graphicsControlExtensionNode = getNode(root, "GraphicControlExtension");
            graphicsControlExtensionNode.setAttribute("disposalMethod", "none");
            graphicsControlExtensionNode.setAttribute("userInputFlag", "FALSE");
            graphicsControlExtensionNode.setAttribute("transparentColorFlag", "FALSE");
            graphicsControlExtensionNode.setAttribute("delayTime", Integer.toString(timeBetweenFramesMS / 10));
            graphicsControlExtensionNode.setAttribute("transparentColorIndex", "0");

            IIOMetadataNode commentsNode = getNode(root, "CommentExtensions");
            commentsNode.setAttribute("CommentExtension", "Created by jMatplot");

            IIOMetadataNode appExtensionsNode = getNode(root, "ApplicationExtensions");
            IIOMetadataNode child = new IIOMetadataNode("ApplicationExtension");

            child.setAttribute("applicationID", "NETSCAPE");
            child.setAttribute("authenticationCode", "2.0");

            int loop = loopContinuously ? 0 : 1;
            child.setUserObject(new byte[]{0x1, (byte) (loop & 0xFF), (byte) ((loop >> 8) & 0xFF)});
            appExtensionsNode.appendChild(child);

            imageMetaData.setFromTree(metaFormatName, root);

            gifWriter.setOutput(outputStream);
            gifWriter.prepareWriteSequence(null);
        }

        public void writeToSequence(BufferedImage img) throws IOException {
            gifWriter.writeToSequence(new IIOImage(img, null, imageMetaData), imageWriteParam);
        }

        public void close() throws IOException {
            gifWriter.endWriteSequence();
        }

        private static IIOMetadataNode getNode(IIOMetadataNode rootNode, String nodeName) {
            int nNodes = rootNode.getLength();
            for (int i = 0; i < nNodes; i++) {
                if (rootNode.item(i).getNodeName().compareToIgnoreCase(nodeName) == 0) {
                    return ((IIOMetadataNode) rootNode.item(i));
                }
            }
            IIOMetadataNode node = new IIOMetadataNode(nodeName);
            rootNode.appendChild(node);
            return node;
        }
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
