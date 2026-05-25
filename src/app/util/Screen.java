/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package app.util;
/**
 *
 * @author casper
 */

public class Screen {

    //add this block of code outside the main method but within the class.
    public void clearScreen(){
        //System.out.print("\033[H\033[2J"); //\033[H: It moves the cursor at the 	                                                          //top left corner of the screen or console.                                                                                                      //\033[2J: It clears the screen from the
                    //cursor to the end of the screen.
        //System.out.flush();  //The flush() function resets the cursor position at the top of the screen.
        try {
            // Get the name of the operating system
            String operatingSystem = System.getProperty("os.name");

            if (operatingSystem.contains("Windows")) {
                // For Windows: Execute the 'cls' command via ProcessBuilder
                // "/c" tells cmd to run the command then terminate
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // For Linux/Unix/macOS: Use the ANSI escape codes
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Fallback: If system commands fail, print empty lines
            for (int i = 0; i < 50; i++) System.out.println();
        }

    }

}
