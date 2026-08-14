package org.marmanis.jMatplot.galleries.gallery.animation;

import com.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.core.*;
import org.marmanis.jMatplot.data.DataGenerator;
import org.marmanis.jMatplot.galleries.GalleryExample;
import org.marmanis.jMatplot.style.StyleSheet;
import java.awt.Color;

/**
 * Animated Wave Propagation
 * <p>Simulates and animates a wave packet propagating through space.</p>
 */
public class WavePropagation implements GalleryExample, Animatable {

    private Line2D waveLine;

    @Override
    public Figure create() {
        StyleSheet.use(StyleSheet.MPL_GALLERY);

        double[] x = DataGenerator.linspace(0, 10, 200);
        double[] y = computeWave(x, 0); // initial frame

        Figure fig = new Figure();
        Axes ax = fig.addAxes();
        waveLine = ax.plot(x, y);
        waveLine.setColor(new Color(0, 114, 189));
        waveLine.setLineWidth(2.5f);

        ax.setXLim(0, 10);
        ax.setYLim(-1.2, 1.2);
        ax.setTitle("Wave Packet Propagation");
        ax.setXLabel("Space (x)");
        ax.setYLabel("Amplitude (y)");

        return fig;
    }

    /**
     * Compute wave amplitude for a given spatial grid and time frame.
     */
    public double[] computeWave(double[] x, int frame) {
        double t = frame * 0.08;
        double k = 3.0; // wave number
        double omega = 4.0; // angular frequency
        double v = 0.8; // wave envelope speed
        double x0 = 1.5; // starting center
        double beta = 0.5; // envelope width factor

        double[] y = new double[x.length];
        for (int i = 0; i < x.length; i++) {
            double xi = x[i];
            // Gaussian envelope centered at x0 + v * t
            double envelope = Math.exp(-beta * Math.pow(xi - x0 - v * t, 2));
            // Sinusoidal carrier
            double carrier = Math.sin(k * xi - omega * t);
            y[i] = envelope * carrier;
        }
        return y;
    }

    public Line2D getWaveLine() {
        return waveLine;
    }

    public static void main(String[] args) {
        WavePropagation wp = new WavePropagation();
        Figure fig = wp.create();

        Animator animator = new Animator(fig, (frameIndex, figure) -> {
            double[] x = wp.getWaveLine().getXData();
            double[] y = wp.computeWave(x, frameIndex);
            wp.getWaveLine().setYData(y);
        }, 100, 40); // 100 frames, 40ms delay per frame

        animator.show();
    }

    @Override
    public int getFramesCount() {
        return 100;
    }

    @Override
    public int getFrameDelayMs() {
        return 40;
    }

    @Override
    public void updateFrame(int frameIndex, Figure fig) {
        if (waveLine != null) {
            double[] x = waveLine.getXData();
            double[] y = computeWave(x, frameIndex);
            waveLine.setYData(y);
        }
    }
}
