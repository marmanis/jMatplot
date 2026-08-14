package org.marmanis.jMatplot.galleries.gallery.images_contours_and_fields;

import org.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import org.marmanis.jMatplot.core.Triangulation;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.images_contours_and_fields gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class ImagesContoursFieldsGalleryTest {

    /** Verify ImageDemo creates a valid Figure. */
    @Test
    public void testImageDemo() {
        Figure fig = new ImageDemo().create();
        assertNotNull(fig, "ImageDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ImageDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ImageMasked creates a valid Figure. */
    @Test
    public void testImageMasked() {
        Figure fig = new ImageMasked().create();
        assertNotNull(fig, "ImageMasked.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ImageMasked should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify MultiImage creates a valid Figure. */
    @Test
    public void testMultiImage() {
        Figure fig = new MultiImage().create();
        assertNotNull(fig, "MultiImage.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "MultiImage should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ImageAntialiasing creates a valid Figure. */
    @Test
    public void testImageAntialiasing() {
        Figure fig = new ImageAntialiasing().create();
        assertNotNull(fig, "ImageAntialiasing.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ImageAntialiasing should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify InterpolationMethods creates a valid Figure. */
    @Test
    public void testInterpolationMethods() {
        Figure fig = new InterpolationMethods().create();
        assertNotNull(fig, "InterpolationMethods.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "InterpolationMethods should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify LayerImages creates a valid Figure. */
    @Test
    public void testLayerImages() {
        Figure fig = new LayerImages().create();
        assertNotNull(fig, "LayerImages.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "LayerImages should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ImageTransparency creates a valid Figure. */
    @Test
    public void testImageTransparency() {
        Figure fig = new ImageTransparency().create();
        assertNotNull(fig, "ImageTransparency.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ImageTransparency should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ShadingExample creates a valid Figure. */
    @Test
    public void testShadingExample() {
        Figure fig = new ShadingExample().create();
        assertNotNull(fig, "ShadingExample.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ShadingExample should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ImageClipPath creates a valid Figure. */
    @Test
    public void testImageClipPath() {
        Figure fig = new ImageClipPath().create();
        assertNotNull(fig, "ImageClipPath.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ImageClipPath should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PcolorDemo creates a valid Figure. */
    @Test
    public void testPcolorDemo() {
        Figure fig = new PcolorDemo().create();
        assertNotNull(fig, "PcolorDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PcolorDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PcolormeshLevels creates a valid Figure. */
    @Test
    public void testPcolormeshLevels() {
        Figure fig = new PcolormeshLevels().create();
        assertNotNull(fig, "PcolormeshLevels.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PcolormeshLevels should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify PcolormeshGrids creates a valid Figure. */
    @Test
    public void testPcolormeshGrids() {
        Figure fig = new PcolormeshGrids().create();
        assertNotNull(fig, "PcolormeshGrids.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "PcolormeshGrids should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify QuadMeshDemo creates a valid Figure. */
    @Test
    public void testQuadMeshDemo() {
        Figure fig = new QuadMeshDemo().create();
        assertNotNull(fig, "QuadMeshDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "QuadMeshDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TriplotDemo creates a valid Figure. */
    @Test
    public void testTriplotDemo() {
        Figure fig = new TriplotDemo().create();
        assertNotNull(fig, "TriplotDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TriplotDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TripcolorDemo creates a valid Figure. */
    @Test
    public void testTripcolorDemo() {
        Figure fig = new TripcolorDemo().create();
        assertNotNull(fig, "TripcolorDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TripcolorDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify TricontourDemo creates a valid Figure. */
    @Test
    public void testTricontourDemo() {
        Figure fig = new TricontourDemo().create();
        assertNotNull(fig, "TricontourDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "TricontourDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourDemo creates a valid Figure. */
    @Test
    public void testContourDemo() {
        Figure fig = new ContourDemo().create();
        assertNotNull(fig, "ContourDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourLabelDemo creates a valid Figure. */
    @Test
    public void testContourLabelDemo() {
        Figure fig = new ContourLabelDemo().create();
        assertNotNull(fig, "ContourLabelDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourLabelDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourfDemo creates a valid Figure. */
    @Test
    public void testContourfDemo() {
        Figure fig = new ContourfDemo().create();
        assertNotNull(fig, "ContourfDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourfDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourImage creates a valid Figure. */
    @Test
    public void testContourImage() {
        Figure fig = new ContourImage().create();
        assertNotNull(fig, "ContourImage.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourImage should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourfLog creates a valid Figure. */
    @Test
    public void testContourfLog() {
        Figure fig = new ContourfLog().create();
        assertNotNull(fig, "ContourfLog.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourfLog should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify ContourfHatching creates a valid Figure. */
    @Test
    public void testContourfHatching() {
        Figure fig = new ContourfHatching().create();
        assertNotNull(fig, "ContourfHatching.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "ContourfHatching should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify QuiverSimpleDemo creates a valid Figure. */
    @Test
    public void testQuiverSimpleDemo() {
        Figure fig = new QuiverSimpleDemo().create();
        assertNotNull(fig, "QuiverSimpleDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "QuiverSimpleDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify QuiverDemo creates a valid Figure. */
    @Test
    public void testQuiverDemo() {
        Figure fig = new QuiverDemo().create();
        assertNotNull(fig, "QuiverDemo.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "QuiverDemo should have at least one Axes");
        assertNotNull(fig.getTitle());
    }

    /** Verify IrregularDataGrid creates a valid Figure. */
    @Test
    public void testIrregularDataGrid() {
        Figure fig = new IrregularDataGrid().create();
        assertNotNull(fig, "IrregularDataGrid.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "IrregularDataGrid should have at least one Axes");
    }

    /** Verify Triangulation Delaunay computation. */
    @Test
    public void testDelaunayTriangulation() {
        double[] x = new double[]{0, 2, 0, 2, 1};
        double[] y = new double[]{0, 0, 2, 2, 1};
        Triangulation tri = new Triangulation(x, y);
        assertNotNull(tri.getTriangles());
        assertTrue(tri.getTriangles().length > 0, "Should generate triangles for 5 points");
    }

    /** Verify Streamplots creates a valid Figure. */
    @Test
    public void testStreamplots() {
        Figure fig = new Streamplots().create();
        assertNotNull(fig, "Streamplots.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "Streamplots should have at least one Axes");
    }

    /** Verify StreamlineComputation creates a valid Figure. */
    @Test
    public void testStreamlineComputation() {
        Figure fig = new StreamlineComputation().create();
        assertNotNull(fig, "StreamlineComputation.create() should not return null");
        assertFalse(fig.getAxes().isEmpty(), "StreamlineComputation should have at least one Axes");
    }
}
