package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Eraser extends UtensilFactory {

    PadTemplate pad;
    private Color Color;

    public Eraser(GraphicsContext gc) {
        super(gc);
        this.Color = pad.getPadColor();
    }

/*
    public void setUtensilColor() {
        Color = pad.getPadColor();
    }

 */

    // The method that creates the finished product [Pen]
    @Override
    public void makeUtensil() {
        useColor();
        utensilWidth();
        utensilTransparency();
        gradient();
        applySettings(gc);

    }

    // starting width of the Eraser
    @Override
    public double defaultWidth() {
        return 0;
    }

    // always the color of the pad
    @Override
    public Color color() {
        //color = getColor;
        return Color;
    }

    // boolean for gradient , on or off [only for something that maybe would be a smudge tool]
    @Override
    public boolean getGrad() {
        return false;
    }

    // active width of the Eraser
    @Override
    public double utensilWidth() {
        return 0;
    }

    // static Transparency of the Eraser
    @Override
    public double utensilTransparency() {
        return 0;
    }

    // printout of all the Eraser settings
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


