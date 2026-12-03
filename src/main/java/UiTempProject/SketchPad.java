package UiTempProject;

import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;

public class SketchPad extends PadTemplate{
    @Override
    public void setPadWidth() {

        padWidth = 700 ;
    }

    @Override
    public void setPadHeight() {
        padHeight = 700;
    }

    Canvas Scnv;

    @Override
    public void createCanvas(){
        super.createCanvas();
        gc.setFill(Color.BEIGE);
        root.getChildren().add(Scnv);

    }

}
