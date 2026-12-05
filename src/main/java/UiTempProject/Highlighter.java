package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Highlighter extends UtensilFactory {


    public Highlighter(GraphicsContext gc) {
        super(gc);
        this.width = 15;

    }

    @Override
    public Color color() {
        return Color.YELLOWGREEN;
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
        // transparency gradient

        return "Default Utensil Transparency: ";
    }


}
