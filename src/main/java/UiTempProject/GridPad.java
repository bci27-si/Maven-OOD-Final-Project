package UiTempProject;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GridPad extends PadTemplate {

    // Uses the Template classes to create the ui elements
    // from Ui Template (Name not final)

    @Override
    public void setPadWidth() {
        // sets the canvas width
        padHeight = 800;

    }

    @Override
    public void setPadHeight() {
        // sets the canvas height
        padWidth = 900;

    }

    /* JavaFx useful methods:
            setGridLinesVisible()

         */

    Canvas Gcnv =  new Canvas();

    //GraphicsContext g = Gcnv.getGraphicsContext2D();

    GraphicsContext g = Gcnv.getGraphicsContext2D();
    @Override
    public void createCanvas() {
        super.createCanvas();

        // add grid overlay for the canvas

        Gcnv.setHeight(padHeight);
        Gcnv.setWidth(padWidth);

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
        // x is left to right
        // y is top to bottom
        //g.strokeLine(x,y , x, padHeight);
        //g.strokeLine(x,y, padWidth, y);
        g.setFill(Color.AQUA);
        root.getChildren().add(0, Gcnv);

        System.out.println("grid size: " + Gcnv.getWidth()+ " x " +Gcnv.getHeight());
        System.out.println("root children: " + root.getChildren());

    }

}
