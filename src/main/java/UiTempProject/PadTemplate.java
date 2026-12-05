package UiTempProject;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;

public abstract class PadTemplate {

    // greate place to pracatice- changed to protected from private
    protected int padWidth;
    protected int padHeight;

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

    // create a toolbar object, and personal pane
    MyToolbar bar = new MyToolbar();
    Pane tb =  new Pane();

    // for changing canvas
    Pane ToggleLayer = new Pane();

    public void createCanvas(){

        canvas.setWidth(padWidth);
        canvas.setHeight(padHeight);
        ToggleLayer.getChildren().add(canvas);
        // tb added last
        tb.getChildren().add(bar.getTool());
        root.getChildren().add(ToggleLayer);

        invoker.connectListener(bar,gc);
    }

    public void applyToolbar(){

        //FIXME modify to make sure toolbar is always over active canvas
        bar.MyBar(root, gc);
        root.getChildren().add(tb);

    }

    public void SwitchCanvas(){
        //canvas then toolbar
        ToggleLayer.toFront();
        tb.toFront();
    }


    PadInvoker invoker = new PadInvoker();

    public void useInput(){

        // utensils handled here
        root.setOnMousePressed(e -> {
            gc.beginPath();
            gc.moveTo(e.getX(), e.getY());
            invoker.executeCommand(invoker.drawCmd);
            //gc.stroke();
        });

        root.setOnMouseDragged(e -> {
            gc.lineTo(e.getX(), e.getY());
            invoker.executeCommand(invoker.drawCmd);
            //gc.stroke();
        });

    }

// prepping for other buttons, moving objects out of methods

    Pane getLayer(){
        return ToggleLayer;
    }

    GraphicsContext getGc(){
        return gc;
    }

    MyToolbar getToolbar(){
        return bar;
    }

}
