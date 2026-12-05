// file to create image editor

import javax.swing.event.ChangeEvent;
import java.awt.*;


public class Main {

    public static int[][] AvgChangeInSaturation(int columns, int rows, int[][] pixels, double x) {

        // loop for every pixel in the array of pixels
        for (int i=0; i<columns; i++){
            for (int j=0; j<rows; j++) {
                int p = pixels[i][j];

                // get alpha
                int a = (p >> 24) & 0xff;

                // get red
                int r = (p >> 16) & 0xff;

                // get green
                int g = (p >> 8) & 0xff;

                // get blue
                int b = p & 0xff;


                double avg = (double) (r + g + b) /3;
                if (x!=0) {
                    r = (int) ((avg - r) / (x * -1) + r);
                    g = (int) ((avg - g) / (x * -1) + g);
                    b = (int) ((avg - b) / (x * -1) + b);
                }

                p = (a << 24) | (r << 16) | (g << 8) | b;
                pixels[i][j] = p;

            }

        }
        return pixels;
    }
    public static int[][] MultiplicativeHueShifter(int columns, int rows, int[][] pixels, double x) {

        System.out.print("Changing hue by a value of ");
        System.out.println(x);

        int[][] newPixels = new int[columns][rows];

        for (int i=0; i<columns; i++) {
            for (int j = 0; j < rows; j++) {
                int p = pixels[i][j];


                // get alpha
                int a = (p >> 24) & 0xff;

                // get red
                int r = (p >> 16) & 0xff;

                // get green
                int g = (p >> 8) & 0xff;

                // get blue
                int b = p & 0xff;

                // ratio that should be maintained between the rgb values


                r = (int) (r*x);
                g = (int) (g*x);
                b = (int) (b*x);

                p = (a << 24) | (r << 16) | (g << 8) | b;
                newPixels[i][j] = p;
            }
        }
        return newPixels;

    }
    public static int[][] AdditiveHueShifter(int columns, int rows, int[][] pixels, double x) {

        System.out.print("Changing hue by a value of ");
        System.out.println(x);

        int[][] newPixels = new int[columns][rows];

        for (int i=0; i<columns; i++) {
            for (int j = 0; j < rows; j++) {
                int p = pixels[i][j];


                // get alpha
                int a = (p >> 24) & 0xff;

                // get red
                int r = (p >> 16) & 0xff;

                // get green
                int g = (p >> 8) & 0xff;

                // get blue
                int b = p & 0xff;

                // ratio that should be maintained between the rgb values


                r = (int) (r + x*255/200);
                g = (int) (g + x*255/200);
                b = (int) (b + x*255/200);

                p = (a << 24) | (r << 16) | (g << 8) | b;
                newPixels[i][j] = p;
            }
        }
        return newPixels;

    }
    public static int[][] MultiplicativeHue(int columns, int rows, int[][] pixels, double x) {
        //x has a value range of -1 to 1

        int[][] newPixels = new int[columns][rows];

        for (int i=0; i<columns; i++){
            for (int j=0; j<rows; j++){
                int p = pixels[i][j];

                // get alpha
                int a = (p >> 24) & 0xff;

                // get red
                int r = (p >> 16) & 0xff;

                // get green
                int g = (p >> 8) & 0xff;

                // get blue
                int b = p & 0xff;

                // guarantees a shift in the value
                if (r==0){
                    r+=1;
                }
                if (g==0){
                    g+=1;
                }
                if (b==0){
                    b+=1;
                }

                r = (int) (r + (r)*x);
                g = (int) (g + (g)*x);
                b = (int) (b + (b)*x);

                p = (a << 24) | (r << 16) | (g << 8) | b;
                newPixels[i][j] = p;
            }
        }
        return newPixels;

    }
    public static int[][] MultiplicativeBrighten(int columns, int rows, int[][] pixels, double x) {
        //x has a value range of -1 to 1

        int[][] newPixels = new int[columns][rows];

        for (int i=0; i<columns; i++){
            for (int j=0; j<rows; j++){
                int p = pixels[i][j];

                // get alpha
                int a = (p >> 24) & 0xff;

                // get red
                int r = (p >> 16) & 0xff;

                // get green
                int g = (p >> 8) & 0xff;

                // get blue
                int b = p & 0xff;

                // ratio that should be maintained between the rgb value

                if (r==0){
                    r+=1;
                }
                if (g==0){
                    g+=1;
                }
                if (b==0){
                    b+=1;
                }
                if (x>0){
                    r = (int) Math.min(255, r + (r)*x);
                    g = (int) Math.min(255, g + (g)*x);
                    b = (int) Math.min(255, b + (b)*x);
                }
                if (x<0){
                    r = (int) Math.max(0, r + (r)*x);
                    g = (int) Math.max(0, g + (g)*x);
                    b = (int) Math.max(0, b + (b)*x);
                }



                p = (a << 24) | (r << 16) | (g << 8) | b;
                newPixels[i][j] = p;
            }
        }
        return newPixels;

    }

    public static void main(String[] args) {

        //initializes an image frame
        PhotoPanel myImage = new PhotoPanel();
        myImage.createPanel();

        // initializes a slider frame
        solve slideeee = new solve();
        slideeee.setFrame();
        ChangeEvent e = new ChangeEvent(slideeee);
        slideeee.stateChanged(e);

        // initializes the pixel array
        myImage.returnPixels();


        int oldSat = 10000;
        int oldBright = 10000;
        int oldHue = 10000;

        while (true) {

            // initialize variables holding slider values
            int newSat = slideeee.getSaturation();
            int newBright = slideeee.getBrightness();
            int newHue = slideeee.getHue();

            // continue if there is no change
            if (oldSat == newSat & oldBright == newBright & oldHue == newHue) {
                System.out.print("");
                myImage.isPressed(); // check if the user is complete
                continue;
                }

            // otherwise, execute the changes based on the slider values
            else {
                System.out.print("");
                try {
                    int[][] colored = MultiplicativeHue(myImage.getColumns(), myImage.getRows(), myImage.getOGPixels(), newHue);
                    myImage.updatePixels(colored);
                    int[][] coloredgray = AvgChangeInSaturation(myImage.getColumns(), myImage.getRows(), myImage.returnPixels(), (double) newSat / 100);
                    myImage.updatePixels(coloredgray);
                    int[][] coloredgrayhue = MultiplicativeBrighten(myImage.getColumns(), myImage.getRows(), myImage.returnPixels(), (double) newBright / 100);
                    myImage.updatePixels(coloredgrayhue);
                }
                catch (Exception except) { // error handling
                    System.out.print("Exception caught from main loop. Exception: ");
                    System.out.println(except);
                }
            }

            // update the old values to redo the comparison when the loop restarts
            oldSat = slideeee.getSaturation();
            oldBright = slideeee.getBrightness();
            oldHue = slideeee.getHue();

            myImage.isPressed(); // check again if the user is complete
        }

    }
}