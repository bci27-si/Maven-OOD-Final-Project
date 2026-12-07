package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Eraser extends UtensilFactory {


    public Eraser(GraphicsContext gc, Marking erase) {
        super(gc);

    }

    PadTemplate pad;

    private Color Color;

    public Color setColor(Color c) {
        c = pad.getPadColor();
        return c;
    }

    @Override
    public boolean getGrad() {
        return false;
    }

    @Override
    public double defaultWidth() {
        return 0;
    }

    @Override
    public Color color() {
        return null;
    }

    @Override
    public double utensilWidth() {
        return 0;
    }

    @Override
    public double utensilTransparency() {
        return 0;
    }

    @Override
    public void makeUtensil() {
        useColor();
        utensilWidth();
        utensilTransparency();
        gradient();
        applySettings(gc);

        System.out.println(
                " Utensil: Width: " + utensilWidth() +
                        " Transparency: " + utensilTransparency() +
                        " Utensil Gradient " + gradient() +
                        " Utensil Color " + color()
        );
    }


}


