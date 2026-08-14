package org.marmanis.jMatplot.core;

/**
 * Interface for gallery examples that support dynamic animation.
 */
public interface Animatable {
    /**
     * @return the total number of frames in the animation.
     */
    int getFramesCount();

    /**
     * @return the default delay between frames in milliseconds.
     */
    int getFrameDelayMs();

    /**
     * Updates the figure contents for the specified frame.
     *
     * @param frameIndex the current frame index (0-based)
     * @param fig the figure to update
     */
    void updateFrame(int frameIndex, Figure fig);
}
