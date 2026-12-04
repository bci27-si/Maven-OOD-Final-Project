package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Pen extends UtensilFactory {


    public Pen(GraphicsContext gc) {
        super(gc);

    }

    @Override
    public Color color() {
        return Color.BLUE;
    }

    double lastWidth = 0;
    double sliderVal = 1; //FIXME temp value until i connect this properly

    @Override
    public String utensilWidth() {

        // need to change this to update it
        if(sliderVal == 1){
            this.width = sliderVal;
        }

        else {
            this.width = lastWidth;
        }
        // in px, scale of 100
        //this.width = 5.0;
        gc.setLineWidth(this.width); // ideally about 1-5 width

        return "Pen width";//"DEFAULT Utensil Width: ";
    }

    @Override
    public String utensilTransparency() {
        this.transparency = 10.0;
        // scale of 10

        return "Pen transparancy Value";//"Default Utensil Transparency: ";
    }

}


