package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

// change to template with the most basic things inthe template
public abstract class UtensilFactory {

    // standard width of the utensil
    double width;
    double transparency;


    public UtensilFactory(GraphicsContext gc) {
        this.gc = gc;
    }

    //uses open closed principle. open to having new tools added without needing a redesign of one or more classes.

    /*
    line width - stroke attribute graphics context javafx
     */

//FIXME this is not supposed to be a template method. FACTORY IMPLEMENTATION

    public String makeUtensil(){
        useColor();
        utensilWidth();
        utensilTransparency();

        return "Utensil: Width: " + width + " Transparency: " + transparency;
    }


    public abstract String utensilWidth();
    public abstract String utensilTransparency();


    //=========================
    GraphicsContext gc;


    public void useColor(){
        //gc.setFill(Color.BLACK);
        gc.setStroke(Color.BLACK);

    }

    public double getWidth(){
        return width;
    }

    public double getTransparency() {
        return transparency;
    }
}

/**
 * Utensil Template parent class, contains methods:
 * String makeUtensil()
 * String utensilWidth()
 * String utensilTransparency()
 *
 */
