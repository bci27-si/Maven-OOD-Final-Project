package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Pen extends UtensilFactory {


    public Pen(GraphicsContext gc) {
        super(gc);
        // set starting width
        this.width = defaultWidth();
        this.utensilCreated();
    }

    // The method that creates the finished product [Pen]
    @Override
    public void makeUtensil() {
        useColor();
        utensilWidth();
        utensilTransparency();
        gradient();
        applySettings(gc);

    }

    // starting width of the Pen
    @Override
    public double defaultWidth() {
        return 5;
    }

    // color of the Pen
    @Override
    public Color color() {
        return Color.BLUE;
    }

    // boolean for gradient , on or off
    @Override
    public boolean getGrad(){
        return false;
    }

    // active width of the Pen
    @Override
    public double utensilWidth() {
        // in px, scale of 100
        //gc.setLineWidth(this.width); // ideally about 1-5 width

        return this.getWidth();
    }

    // static Transparency of the Pen
    @Override
    public double utensilTransparency() {
        this.transparency = 1;
        // scale of 10

        return this.transparency;//"Default Utensil Transparency: ";
    }

    // printout of all the Pen settings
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


