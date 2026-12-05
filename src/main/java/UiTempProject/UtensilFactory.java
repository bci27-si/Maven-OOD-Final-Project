package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

// change to template with the most basic things inthe template
public abstract class UtensilFactory {

    // standard width of the utensil
    double width;
    double transparency;


    public UtensilFactory(GraphicsContext gc) {
        this.gc = gc;
        // add color also


    }

    //uses open closed principle. open to having new tools added without needing a redesign of one or more classes.

    /*
    line width - stroke attribute graphics context javafx
     */

//FIXME this is not supposed to be a template method. FACTORY IMPLEMENTATION

    public String makeUtensil(){
        useColor();
        utensilWidth();
        //addGradient();
        utensilTransparency();
        applySettings(gc);

        return "Utensil: Width: " + width + " Transparency: " + transparency;
    }


    public abstract String utensilWidth();
    public abstract String utensilTransparency();


    //=========================
    //LinearGradient col1 = new LinearGradient(0.0,Color.TRANSPARENT.getOpacity(), Color.RED)
    Stop col1 = new Stop(0, Color.TRANSPARENT);
    Stop col2 = new Stop(1, color());


    // setup specific vars for each utensil to individually override
    GraphicsContext gc;
    double startx = 0;
    double starty = 0;
    double endx = 1;
    double endy = 1;
    LinearGradient grad = new LinearGradient(startx,starty,endx,endy,
            true, CycleMethod.NO_CYCLE, col1,col2);


    public void applySettings(GraphicsContext gc){
        gc.setLineWidth(width);

        gc.setStroke(grad);
        gc.setFill(grad);
        gc.setGlobalAlpha(transparency);

        //gc.setFill(Color.TRANSPARENT);
    }

    // set a default color for the utensil then override
    public Color color(){
        return Color.BLACK;
    }

    public void useColor(){

        gc.setStroke(color());
        //return color();
    }

    public double getWidth(){
        return width;
    }

    public double getTransparency() {
        return transparency;
    }

    // for slider to keep vals as toolbar selections differ
    public void setWidth(double newWidth) {
        this.width = newWidth;
        gc.setLineWidth(newWidth);
    }


}

/**
 * Utensil Template parent class, contains methods:
 * String makeUtensil()
 * String utensilWidth()
 * String utensilTransparency()
 *
 */
