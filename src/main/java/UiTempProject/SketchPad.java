package UiTempProject;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SketchPad extends PadTemplate{
    @Override
    public void setPadWidth() {

        padWidth = 1100 ;
    }

    @Override
    public void setPadHeight() {
        padHeight = 700;
    }

    Canvas Scnv =  new Canvas();
    GraphicsContext g = Scnv.getGraphicsContext2D();

    //FIXME Does not show up in pad like grid does...
    public void createCanvas(){
        super.createCanvas();

        Scnv.setWidth(padWidth);
        Scnv.setHeight(padHeight);

        g.setFill(Color.BEIGE);
        g.fillRect(0, 0,padWidth, padHeight);

        root.getChildren().add(1,Scnv);

        // leave for testing purposes... just in case
        System.out.println("grid size: " + Scnv.getWidth()+ " x " + Scnv.getHeight());
        System.out.println("root children: " + root.getChildren());

    }

}
