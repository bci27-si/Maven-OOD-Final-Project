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

    @Override
    public void makeUtensil() {
        useColor();
        utensilWidth();
        utensilTransparency();
        gradient();
        applySettings(gc);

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
    public boolean getGrad() {
        return false;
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
    public void utensilCreated() {
        System.out.println(

                        " Utensil Color " + color() +
                        " Utensil: Width: " + utensilWidth() +
                        " Transparency: " + utensilTransparency() +
                        " Utensil Gradient " + gradient()
        );
    }
}


