package UiTempProject;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public abstract class PadTemplate {

    // Shared variables in parent class
    protected int padWidth;
    protected int padHeight;
    protected Color padColor;

    // objects for the ui layers
    Pane root = new Pane();
    Scene scene = new Scene(root);
    Canvas canvas = new Canvas();
    GraphicsContext gc = canvas.getGraphicsContext2D();

    // create a toolbar object, and uses personal pane (on Hbox in MyToolbar)
    MyToolbar bar = new MyToolbar();

    // for changing canvas
    Pane ToggleLayer = new Pane();

    //
    PadInvoker invoker = new PadInvoker();

    public abstract void setPadColor();
    public abstract void setPadWidth();
    public abstract void setPadHeight();

    MyToolbar getToolbar(){
        return bar;
    }

    public Color getPadColor(){
        return padColor;
    }


    public PadTemplate() {

        // if a child forgets to implement this is will be its' attribute. [for security]
        this.padWidth = 10;
        this.padHeight = 10;
        this.padColor = Color.RED;

    }

    // template method
    public void displayBackground() {

        setPadWidth();
        setPadHeight();
        setPadColor();

        createCanvas();
        applyToolbar();
        switchCanvas();
        useInput();
    }

    public void createCanvas(){

        // extra, sets the window size to match the canvi
        root.setPrefSize(padWidth, padHeight);

        canvas.setWidth(padWidth);
        canvas.setHeight(padHeight);

        // sets the width and height properties of the canvi to the window respectively
        canvas.widthProperty().bind(root.widthProperty());
        canvas.heightProperty().bind(root.heightProperty());

        ToggleLayer.getChildren().add(canvas);
        root.getChildren().add(ToggleLayer);
    }

    Eraser eraser;
    public void applyToolbar(){

        bar.myBar();
        root.getChildren().add(bar.getTool());
        //eraser.setUtensilColor();

        invoker.connectListener(bar,gc);
    }

    public void switchCanvas(){

        //canvas then toolbar
        ToggleLayer.toFront();
        bar.getTool().toFront();
    }

    public void useInput(){

        // utensils handled here, start drawing
        root.setOnMousePressed(e -> {
            //gc.beginPath();
            //gc.moveTo(e.getX(), e.getY());
            invoker.beginStroke(e.getX(), e.getY());
            //invoker.executeCommand(invoker.drawCmd);
            //gc.stroke();
        });

        root.setOnMouseDragged(e -> {
            //gc.lineTo(e.getX(), e.getY());
            invoker.drawCmd.addPoint(e.getX(), e.getY());
            invoker.executeCommand(invoker.drawCmd);
            //gc.stroke();
        });
    }

// prepping for other buttons, moving objects out of methods
/*
    Pane getLayer(){
        return ToggleLayer;
    }

    GraphicsContext getGc(){
        return gc;
    }
 */
    /*
    // when enabled draws gridlines on the child canvas ** future
    public void drawGridLines(){

    }
*/
}
