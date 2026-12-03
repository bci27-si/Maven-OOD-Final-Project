package UiTempProject;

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
    @Override
    public void createCanvas() {
        super.createCanvas();
        // add grid overlay for the canvas
        gc.setFill(Color.AQUA);


    }





}
