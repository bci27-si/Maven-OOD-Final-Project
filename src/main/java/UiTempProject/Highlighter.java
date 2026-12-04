package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class Highlighter extends UtensilFactory {


    public Highlighter(GraphicsContext gc) {
        super(gc);
    }

    @Override
    public String utensilWidth() {
        //this.width = 10.0;
        // in px, scale of 100
        gc.setLineWidth(this.width); // ideally about 15 width

        return "DEFAULT Utensil Width: " ;
    }

    @Override
    public String utensilTransparency() {
        // scale of 10
        this.transparency = 5.0;
        // transparency gradient ? not sure how to do transparency without using multiple point approach

        return "Default Utensil Transparency: ";
    }


}
