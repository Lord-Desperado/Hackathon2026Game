package devclubfightinggame2026;

import classes.Scene;
import javax.swing.*;
import java.awt.*;
/**
 * 
 * @author Norman Smith
 */
public class DevclubFightingGame2026 {
 public static void main(String[] args) {
        // Ensure GUI creation happens on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Get the screen size using Toolkit
                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                int width = screenSize.width;
                int height = screenSize.height;

                // Print the resolution to console
                System.out.println("Screen Resolution: " + width + " x " + height + " pixels");

                // Create a JFrame that matches the screen size
                JFrame frame = new JFrame("Titled Fighting Game");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(width, height); // Set to full resolution
                frame.setLocation(0, 0); 
                frame.setResizable(false); //Just prevent the user from resizing this


                frame.setVisible(true);
            } catch (HeadlessException e) {
                System.err.println("Error: Unable to detect screen resolution.");
            }
        });
    }
    
}
