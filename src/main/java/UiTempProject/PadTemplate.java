package UiTempProject;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;

public abstract class PadTemplate {

    private int padWidth;
    private int padHeight;

    // type of canvas

    // template method
    public void displayBackground() {

        setPadWidth();
        setPadHeight();
        createCanvas();
        applyToolbar();
        useInput();

    }

    public abstract void setPadWidth();
    public abstract void setPadHeight();

    Pane root = new Pane();
    Scene scene = new Scene(root);
    Canvas canvas = new Canvas();
    GraphicsContext gc = canvas.getGraphicsContext2D();

    public void createCanvas(){
        root.getChildren().add(canvas);

/*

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
    public void applyToolbar(){
        // create a toolbar object
        //MyToolbar bar = new MyToolbar();
        //tool.MyBar(Scene UiTemp.get, GraphicsContext gc);

    }

    public void useInput(){
        // utensils handled here
        //bar.

        canvas.setOnMousePressed(e -> {
            gc.beginPath();
            gc.moveTo(e.getX(), e.getY());
            gc.stroke();
        });

        canvas.setOnMouseDragged(e -> {
            gc.lineTo(e.getX(), e.getY());
            gc.stroke();
        });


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