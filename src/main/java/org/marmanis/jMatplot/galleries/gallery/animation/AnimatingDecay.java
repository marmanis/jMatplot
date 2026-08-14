package org.marmanis.jMatplot.galleries.gallery.animation;

import org.marmanis.jMatplot.core.Animatable;
import org.marmanis.jMatplot.core.Axes;
import org.marmanis.jMatplot.core.Figure;
import org.marmanis.jMatplot.core.Line2D;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;

/**
 * Decay animation
 * <p>Animate a decaying oscillation.</p>
 * <p>Java equivalent of {@code galleries/gallery/animation/animate_decay.py}</p>
 *
 * @see Axes
 * @see <a href="https://matplotlib.org/stable/gallery/animation/animate_decay.html">matplotlib: Decay animation</a>
 */
public class AnimatingDecay implements GalleryExample, Animatable {

    private Line2D line;

    /**
     * Create and return the Figure for this example.
     * @return the configured Figure ready to render
     */
    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        // Make data
        double[] x = DataGenerator.linspace(0, 10, 50);
        double[] y = DataGenerator.apply(x, v -> Math.sin(v));

        // Plot
        Figure fig = new Figure();
        fig.setAnimator(this);
        Axes ax = fig.addAxes();
        line = ax.plot(x, y);
        ax.setTitle("Decay animation");
        ax.setXLabel("x");
        ax.setYLabel("y");

        return fig;
    }

    /**
     * Stand-alone entry point.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Figure fig = new AnimatingDecay().create();
        System.out.println("Figure: " + fig.getTitle() + " (" + fig.getAxes().size() + " axes)");
    }

    @Override
    public int getFramesCount() {
        return 100;
    }

    @Override
    public int getFrameDelayMs() {
        return 50;
    }

    @Override
    public void updateFrame(int frameIndex, Figure fig) {
        if (line != null) {
            double[] x = line.getXData();
            double[] y = DataGenerator.apply(x, v -> Math.exp(-0.15 * v) * Math.sin(v + frameIndex * 0.1));
            line.setYData(y);
        }
    }
}
