package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Pen extends UtensilFactory {


    public Pen(GraphicsContext gc) {
        super(gc);
        // set starting width
        this.width = defeultWidth();
    }

    public boolean getGrad(){
        return false;
    }

    @Override
    public double defeultWidth() {
        return 5;
    }

    @Override
    public Color color() {
        return Color.BLUE;
    }

    //double lastWidth = 0;
    //double sliderVal = 1;

    @Override
    public double utensilWidth() {
        // in px, scale of 100
        //gc.setLineWidth(this.width); // ideally about 1-5 width

        return this.getWidth();
    }

    @Override
    public double utensilTransparency() {
        this.transparency = 10.0;
        // scale of 10

        return this.transparency;//"Default Utensil Transparency: ";
    }

}


