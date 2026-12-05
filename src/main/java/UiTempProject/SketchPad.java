package UiTempProject;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SketchPad extends PadTemplate{
    @Override
    public void setPadWidth() {

        padWidth = 1100 ;
        System.out.println(padWidth);
    }

    @Override
    public void setPadHeight() {
        padHeight = 800;
        System.out.println(padHeight);
    }

    Canvas Scnv =  new Canvas();
    GraphicsContext g = Scnv.getGraphicsContext2D();

    //FIXME Does not show up in pad like grid does...
    public void createCanvas(){
        super.createCanvas();

        Scnv.setWidth(padWidth);
        Scnv.setHeight(padHeight);

        g.setFill(Color.GRAY);
        g.fillRect(0, 0,padWidth, padHeight);

        root.getChildren().add(0,Scnv);

        // leave for testing purposes... just in case
        System.out.println("grid size: " + Scnv.getWidth()+ " x " + Scnv.getHeight());
        System.out.println("root children: " + root.getChildren());

    }

}
