package UiTempProject;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SketchPad extends PadTemplate{

    public SketchPad() {
        this.setPadColor();
        this.setPadWidth();
        this.setPadHeight();

    }

    //=====================

    @Override
    public void setPadColor() {
        this.padColor = Color.GRAY;
    }

    @Override
    public void setPadWidth() {
        padWidth = 1100 ;
        System.out.println("SketchPad Width: " + padWidth);
    }

    @Override
    public void setPadHeight() {
        padHeight = 800;
        System.out.println("SketchPad Height: " + padHeight);
    }

    //=====================

    Canvas Scnv =  new Canvas();
    GraphicsContext g = Scnv.getGraphicsContext2D();

    // creates the sketch canvas version - make with [Parent objName = new child();]
    public void createCanvas(){
        super.createCanvas();

        Scnv.setWidth(padWidth);
        Scnv.setHeight(padHeight);

        g.setFill(getPadColor());
        g.fillRect(0, 0,padWidth, padHeight);

        // adds this version of the canvas to the root pane
        root.getChildren().add(0,Scnv);

        // leave for testing purposes... just in case
        System.out.println("grid size: " + Scnv.getWidth()+ " x " + Scnv.getHeight());
        System.out.println("root children: " + root.getChildren());
    }
}
