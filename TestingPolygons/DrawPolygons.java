package TestingPolygons;  // Package declaration

import javax.swing.JFrame; // Import JFrame for creating a window

public class DrawPolygons { // Main class with entry point
    public static void main(String[] args) {
        JFrame frame = new JFrame(); // Create a new JFrame window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close program when window is closed

        PolygonsJPanel polygonsJPanel = new PolygonsJPanel(); // Create instance of custom panel
        frame.add(polygonsJPanel); // Add the custom panel to the JFrame

        frame.setSize(400, 300);  // Set window size (width=400, height=300)
        frame.setVisible(true);   // Make the window visible
    }
}

/*
 * What will happen at the end:
 * Running this class will open a 400x300 window with the title "Untitled" (default),
 * displaying all the polygons drawn in the PolygonsJPanel:
 * - The black polygon outline
 * - The black polyline
 * - The red filled polygon
 * - The yellow filled polygon
 */
