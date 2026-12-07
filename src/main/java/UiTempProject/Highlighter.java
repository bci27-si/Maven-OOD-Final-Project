package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Highlighter extends UtensilFactory {


    public Highlighter(GraphicsContext gc) {
        super(gc);
        // start width
        this.width = defaultWidth();
        this.utensilCreated();
    }

    // The method that creates the finished product [Highlighter]
    @Override
    public void makeUtensil() {
        useColor();
        utensilWidth();
        utensilTransparency();
        gradient();
        applySettings(gc);

    }

    // starting width of the Highlighter
    @Override
    public double defaultWidth() {
        return 15;
    }

    // color of Highlighter
    @Override
    public Color color() {
        return Color.YELLOWGREEN;
    }

    // boolean for gradient , on or off
    @Override
    public boolean getGrad(){
        return true;
    }

    // active width of the Highlighter
    @Override
    public double utensilWidth() {
        // in px, scale of 100
        gc.setLineWidth(this.width);
        return this.getWidth();
    }

    // static Transparency of the Highlighter
    @Override
    public double utensilTransparency() {
        // scale of 1
        this.transparency = 0.5;

        return this.transparency;
    }

    // printout of all the Highlighter settings
    @Override
    public void utensilCreated() {
        System.out.println(

                " Utensil Color " + color() +
                        " Utensil: Width: " + utensilWidth() +
                        " Transparency: " + utensilTransparency() +
                        " Utensil Gradient " + gradient()
        );
    }
}
