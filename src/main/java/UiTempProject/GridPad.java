package UiTempProject;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GridPad extends PadTemplate {

    public GridPad() {
        this.setPadHeight();
        this.setPadWidth();
        this.setPadColor();
        //this.setGridLines();

    }

    // Uses the Template classes to create the ui elements

    Canvas Gcnv =  new Canvas();
    GraphicsContext g = Gcnv.getGraphicsContext2D();

    //private boolean gridLines;

    //=====================

    @Override
    public void setPadColor() {
        padColor = Color.LIGHTCYAN;
    }

    @Override
    public void setPadWidth() {
        // sets the canvas width
        padWidth = 1200;
    }

    @Override
    public void setPadHeight() {
        // sets the canvas height
        padHeight = 700;
    }

    /*
    // Turns gridlines on or off ** future
    public void setGridLines() {
        gridLines = grid;
    }

    // adds lines to a pad
    public void setNoteLines() {
        noteLines = lines;
    }

    JavaFx useful methods:
            setGridLinesVisible()

     */

    //=====================

    @Override
    public void createCanvas() {
        super.createCanvas();

        // add grid overlay for the canvas

        Gcnv.setHeight(padHeight);
        Gcnv.setWidth(padWidth);

        // bg MUST be ordered after size, before lines
        g.setFill(getPadColor());
        g.fillRect(0, 0, padWidth, padHeight);

        //g.setStroke(Color.BLACK);
        double LineWidth = 2;

        // BIGGER STEPS IS BIGGER GRID SQUARES
        int step = 100;

        for (double x = 0; x<=padWidth; x+=step){
            g.setLineWidth(LineWidth);
            g.strokeLine(x, 0, x, padHeight);
        }
        // .9 makes it about square... 1.7 for a 1920 *1080 screen though...
        for (double y = 0;y <= padWidth; y+=(step*0.9)){
            g.setLineWidth(LineWidth);
            g.strokeLine(0,y,padWidth,y);
        }

        root.getChildren().add(0, Gcnv);

        System.out.println("grid size: " + Gcnv.getWidth()+ " x " + Gcnv.getHeight());
        System.out.println("root children: " + root.getChildren());
    }
}
