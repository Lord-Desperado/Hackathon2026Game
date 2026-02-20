package devclubfightinggame2026;

import classes.Scene;
import javax.swing.*;
import java.awt.*;

/**
 * The Scene that player
 * @author Norman Smith
 */
public class DevclubFightingGame2026 {

    public static void main(String[] args) {
        startUp();       
    }
    /*
    *startUp():Basically our "main" function
    */
    private static void startUp() {
         SwingUtilities.invokeLater(() -> {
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
                      
//                JLabel charLabelOne = new JLabel("PLAYER ONE'S FIGHTER");
//                charLabelOne.setBounds(50, 100, width, height);
//                JLabel charLabelTwo = new JLabel("PLAYER TWO'S FIGHTER");
//                charLabelTwo.setBounds(50, 100, 150, 30);
        });
    }

}
