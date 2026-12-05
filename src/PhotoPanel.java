// Imports for the photo panel
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.imageio.ImageIO;
import javax.swing.*;

// Code for the image panel and associated data (i.e. pixels)
class PhotoPanel {

    // image storage variables
    static JFrame f;
    public static BufferedImage Image;
    public static String file_name;
    public static File file;
    public static File ogfile;
    public static BufferedImage ogImage;
    public static JLabel picLabel;

    // Image information: width, height, pixel array
    public static int columns;
    public static int rows;
    int[][] pixels;
    int[][] ogPixels;

    // Buttons
    public static JButton save;
    public static JButton cancel;


    // show the panel
    public static void createPanel() {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Enter image path: ");
        file_name = myScanner.nextLine();

        // create a new frame
        f = new JFrame("frame");

        try {
            file = new File(file_name);
            ogfile = new File(file_name);
            Image = ImageIO.read(file);
            ogImage = ImageIO.read(file);
        } catch (IOException e) {
            System.out.println("There was an exception" + e);
        }

        save = new JButton("Save");
        cancel = new JButton("Cancel");

        // update column and row variables based on image dimensions
        columns = Image.getWidth();
        System.out.printf("Width of image is %d", columns);
        System.out.println();
        rows = Image.getHeight();
        System.out.printf("Height of image is %d", rows);
        System.out.println();

        // set the size of frame
        f.setSize(columns, rows + 60);

        picLabel = new JLabel(new ImageIcon(Image));
        f.add(picLabel, BorderLayout.PAGE_START);
        f.add(save, BorderLayout.LINE_START);
        f.add(cancel, BorderLayout.LINE_END);
        f.show();
    }

    // return image dimensions
    public int getColumns() {
        return columns;
    }
    public int getRows() {
        return rows;
    }

    // send back pixel information for editing
    public int[][] returnPixels(){

        int columns = Image.getWidth();
        int rows = Image.getHeight();

        pixels = new int[columns][rows];
        for (int i = 0; i < columns; i++){
            for (int j = 0; j < rows; j++){
                pixels[i][j] = Image.getRGB(i,j);
            }
        }
        return pixels;
    }

    // Sends back the values of the original pixels
    public int[][] getOGPixels(){
        int columns = Image.getWidth();
        int rows = Image.getHeight();

        ogPixels = new int[columns][rows];
        for (int i = 0; i < columns; i++){
            for (int j = 0; j < rows; j++){
                ogPixels[i][j] = ogImage.getRGB(i, j);
            }
        }

        return ogPixels;
    }

    // Overwrites the value of pixels to givenPixels, then updates the frame
    public void updatePixels(int[][] givenPixels){

        // write image
        try {
            for (int i=0; i<columns; i++){
                for (int j=0; j<rows; j++){
                    pixels[i][j] = givenPixels[i][j];
                    Image.setRGB(i,j,givenPixels[i][j]);
                }
            }
            ImageIO.write(Image, "png", file);
        }
        catch (IOException e) {
            System.out.println(e);
        }
        f.remove(picLabel);
        picLabel = new JLabel(new ImageIcon(Image));
        f.add(picLabel, BorderLayout.PAGE_START);
        f.revalidate();
        f.repaint();


        if (save.getModel().isPressed()){
            System.exit(0);
        }
        if (cancel.getModel().isPressed()){
            try {
                ImageIO.write(ogImage, "png", ogfile);
                System.out.println("Completed. Changes canceled.");
                System.exit(0);
            }
            catch (Exception e) {
                System.out.print("Exception caught from cancel button. Exception: ");
                System.out.println(e);
            }
        }
    }

    // Checks if the save or cancel buttons have been pressed and execute the function
    public void isPressed(){
        if (save.getModel().isPressed()){
            System.exit(0);
        }
        if (cancel.getModel().isPressed()){
            try {
                ImageIO.write(ogImage, "png", ogfile);
                System.out.println("Completed. Changes canceled.");
                System.exit(0);
            }
            catch (Exception e) {
                System.out.print("Exception caught from cancel button. Exception: ");
                System.out.println(e);
            }
        }
    }

}