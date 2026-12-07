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
        return 15;
    }

    public boolean getGrad(){
        return true;
    }

    @Override
    public Color color() {
        return Color.YELLOWGREEN;
    }

    @Override
    public double utensilWidth() {
        gc.setLineWidth(this.width);
        // in px, scale of 100

        return this.getWidth();
    }

    @Override
    public double utensilTransparency() {
        // scale of 10
        this.transparency = 0.5;

        return this.transparency;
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
