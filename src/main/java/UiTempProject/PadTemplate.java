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

    public void createCanvas(){

        canvas.setWidth(padWidth);
        canvas.setHeight(padHeight);
        root.getChildren().add(canvas);

    }

    public void applyToolbar(){

        // create a toolbar object
        MyToolbar bar = new MyToolbar();
        bar.MyBar(root, gc);
        root.getChildren().add(bar.getTool());

    }

    public void useInput(){

        // utensils handled here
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
}
