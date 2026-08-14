package org.marmanis.jMatplot.galleries.gallery.lines_bars_and_markers;

import org.marmanis.jMatplot.core.Figure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all gallery.lines_bars_and_markers gallery examples.
 * Verifies that each example creates a valid Figure with at least one Axes.
 */
public class LinesBarsMarkersGalleryTest {

    @Test
    public void testLinePlot() {
        Figure fig = SimplePlotExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testLineStyles() {
        Figure fig = LinestylesExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testDashedLineStyle() {
        Figure fig = LineDemoDashControlExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testMarkeveryDemo() {
        Figure fig = MarkeveryLinearExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testJoinStyle() {
        Figure fig = JoinstyleExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testCapStyle() {
        Figure fig = CapstyleExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testMarkerReference() {
        Figure fig = MarkerReferenceExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testInfiniteLines() {
        Figure fig = AxlineExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testMulticoloredLines() {
        Figure fig = MulticoloredLineExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testTickedStrokeDemo() {
        Figure fig = LinesWithTicksDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testGroupedBarChart() {
        Figure fig = BarchartExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testBarLabelDemo() {
        Figure fig = BarLabelDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testStackedBarChart() {
        Figure fig = BarStackedExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testBarColors() {
        Figure fig = BarColorsExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testHatGraph() {
        Figure fig = HatGraphExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testGradientBar() {
        Figure fig = GradientBarExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testHorizontalBarChart() {
        Figure fig = BarhExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testHorizontalBarchartDist() {
        Figure fig = HorizontalBarchartDistributionExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testBrokenBars() {
        Figure fig = BrokenBarhExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testScatterDemo2() {
        Figure fig = ScatterDemo2Example.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testMultivariateMarkerPlot() {
        Figure fig = MultivariateMarkerPlotExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testMarkerExamples() {
        Figure fig = MarkerExamplesExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testScatterWithLegend() {
        Figure fig = ScatterWithLegendExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testScatterMasked() {
        Figure fig = ScatterMaskedExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testScatterHist() {
        Figure fig = ScatterHistExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testStairsDemo() {
        Figure fig = StairsDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testStepDemo() {
        Figure fig = StepDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testFilledPolygon() {
        Figure fig = FillExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testFillBetweenAlpha() {
        Figure fig = FillBetweenAlphaExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testFillBetweenDemo() {
        Figure fig = FillBetweenDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testFillAreaBetweenCurves() {
        Figure fig = FillAreaBetweenCurvesExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testStackplotDemo() {
        Figure fig = StackplotDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testEventCollectionDemo() {
        Figure fig = EventcollectionDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testEventplotDemo() {
        Figure fig = EventplotDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testTimeline() {
        Figure fig = TimelineExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testHlinesVlinesDemo() {
        Figure fig = VlineHlineDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testSpanRegions() {
        Figure fig = SpanRegionsExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testStemPlotGallery() {
        Figure fig = StemPlotExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testCategoricalVariables() {
        Figure fig = CategoricalVariablesExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testMaskedDemo() {
        Figure fig = MaskedDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testSpectrumDemo() {
        Figure fig = SpectrumDemoExample.createFigure();
        assertNotNull(fig);
        assertFalse(fig.getAxes().isEmpty());
    }

    @Test
    public void testLogDemoConvenience() {
        Figure fig = LogDemoConvenienceExample.createFigure();
        assertNotNull(fig);
        assertEquals(3, fig.getAxes().size());
    }

    @Test
    public void testLogDemoBases() {
        Figure fig = LogDemoBasesExample.createFigure();
        assertNotNull(fig);
        assertEquals(1, fig.getAxes().size());
    }

    @Test
    public void testLogDemoNegative() {
        Figure fig = LogDemoNegativeExample.createFigure();
        assertNotNull(fig);
        assertEquals(2, fig.getAxes().size());
    }
}
