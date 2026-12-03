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
        padHeight = 1000;

    }

    @Override
    public void setPadHeight() {
        // sets the canvas height
        padWidth = 900;

    }

    /* JavaFx useful methods:
            setGridLinesVisible()

         */

    Canvas Gcnv;

    //GraphicsContext g = Gcnv.getGraphicsContext2D();

    @Override
    public void createCanvas() {
        super.createCanvas();

        GraphicsContext g = Gcnv.getGraphicsContext2D();
        // add grid overlay for the canvas
        double x = 0;
        double y = 0;

        g.strokeLine(0,1, padWidth, 2);
        g.strokeLine(0,1, 2, padHeight);


        gc.setFill(Color.AQUA);
        root.getChildren().add(Gcnv);

    }

}
