package TestingPolygons;  // Package declaration; groups related classes together

import java.awt.Graphics;
import java.awt.Color;
import java.awt.Polygon;
import javax.swing.JPanel;


public class PolygonsJPanel extends JPanel {  // Custom panel class that extends JPanel
    // This method is automatically called whenever the panel needs to be drawn or refreshed
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);  // Call JPanel's paintComponent to clear background

        // --- Draw a polygon using arrays of x and y coordinates ---
        int[] xValues = {20, 40, 50, 30, 20, 15}; // x-coordinates of polygon vertices
        int[] yValues = {60, 50, 60, 80, 80, 60}; // y-coordinates of polygon vertices
        Polygon polygon1 = new Polygon(xValuesp, yValues, 6); // Create polygon object with 6 points
        g.drawPolygon(polygon1); // Draw the outline of the polygon in default color (black)

        // --- Draw a polyline ---
        int[] xValues2 = {70, 90, 100, 80, 70, 65, 60, 70}; // x-coordinates
        int[] yValues2 = {100, 100, 110, 110, 130, 110, 90, 100}; // y-coordinates
        g.drawPolyline(xValues2, yValues2, 8); // Draw connected lines (open shape, not filled)

        // --- Draw a filled polygon ---
        g.setColor(Color.RED); // Change drawing color to red
        int[] xValues3 = {120, 140, 150, 190}; // x-coordinates
        int[] yValues3 = {40, 70, 80, 60};     // y-coordinates
        g.fillPolygon(xValues3, yValues3, 4);  // Draw a filled polygon with 4 points

        // --- Draw another filled polygon using Polygon object ---
        g.setColor(Color.YELLOW); // Change drawing color to yellow
        Polygon polygon2 = new Polygon();       // Create empty polygon
        polygon2.addPoint(165, 135);            // Add points one by one
        polygon2.addPoint(175, 150);
        polygon2.addPoint(270, 200);
        polygon2.addPoint(200, 220);
        polygon2.addPoint(130, 180);
        g.fillPolygon(polygon2); // Draw the filled yellow polygon
    }
}

/*
 * What will happen at the end:
 * When this panel is added to a JFrame and displayed, 
 * it will show:
 * - A black polygon outline with 6 points near the top-left
 * - A black open polyline with 8 points below it
 * - A small red filled polygon
 * - A larger yellow filled polygon
 * The drawing colors change as we set them, and shapes are drawn in the order written.
 */
