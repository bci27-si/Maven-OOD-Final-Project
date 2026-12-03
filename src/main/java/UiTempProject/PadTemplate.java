package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public abstract class PadTemplate {

    private int padWidth;
    private int padHeight;

    // type of canvas

    // template method
    public void displayBackground() {
        createCanvas();
        setPadWidth();
        setPadHeight();

    }

    public abstract void setPadWidth();
    public abstract void setPadHeight();



    /*

    template class for types of drawing pads
    will contain defaults, such as width, height, color, lines / grid for available pads.

     */
/*
    public void displayBackground(){
        // maybe swap this out for start method

    }

 */

    public void createCanvas(){
        // sets size (width, length)
        // bg color, or img

/*
        GraphicsContext gc = canvas.getGraphicsContext2D();

        canvas.setOnMousePressed(e -> {
            gc.beginPath();
            gc.moveTo(e.getX(), e.getY());
            gc.stroke();
        });

        canvas.setOnMouseDragged(e -> {
            gc.lineTo(e.getX(), e.getY());
            gc.stroke();
        });


 */

    }

    // create a toolbar object
    MyToolbar bar = new MyToolbar();

    public void useInput(){
        // utensils handled here
        //bar.

    }
    // Below setup the boolean getters and setters

    //=========================

}
/*

    //private static String pad;

    private int bg;
    //private int fg;


    private boolean hasGrid;
    private boolean hasLines;


    boolean hasGridSnap;
    // invisible snap points if the visual grid is not visible



    public void gridSnap(int snap){



        if(!hasGridSnap){
            // sets snapping logic for invisible grid

            System.out.println("NOt sure why you called this method");
            //return 0;
        }

        // probably default of 100 *100 grid
        // can update later based on screensize
        //return 100;
    }


 */