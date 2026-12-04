package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class Pen extends UtensilFactory {


    public Pen(GraphicsContext gc) {
        super(gc);

    }

    @Override
    public String utensilWidth() {
        // in px, scale of 100
        //this.width = 300.0;
        gc.setLineWidth(this.width); // ideally about 1-5 width

        return "Pen class wdt";//"DEFAULT Utensil Width: ";
    }

    @Override
    public String utensilTransparency() {
        this.transparency = 10.0;
        // scale of 10

        return "Pen class trs";//"Default Utensil Transparency: ";
    }

}


