package UiTempProject;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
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

    Canvas Scnv =  new Canvas();
    public void createCanvas(){
        super.createCanvas();

        Scnv.setWidth(padWidth);
        Scnv.setHeight(padHeight);

        GraphicsContext g = Scnv.getGraphicsContext2D();

        g.setFill(Color.BEIGE);
        root.getChildren().add(Scnv);


        System.out.println("grid size: " + Scnv.getWidth()+ " x " + Scnv.getHeight());
        System.out.println("root children: " + root.getChildren());

    }

}
