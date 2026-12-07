package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

import java.security.PublicKey;

// ... Factory? changed back
public abstract class UtensilFactory {

    GraphicsContext gc;

    // standard width of the utensil
    double width = defaultWidth();
    double transparency;

    public UtensilFactory(GraphicsContext gc) {
        this.gc = gc;
    }

    //uses open closed principle. open to having new tools added without needing a redesign of one or more classes.
    /*
    line width - stroke attribute graphics context javafx
     */

    public abstract boolean getGrad();
    public abstract double defaultWidth();
    public abstract Color color();

    public abstract double utensilWidth();
    public abstract double utensilTransparency();

    // FACTORY IMPLEMENTATION
// probably need to be this but in the child class
    public abstract void makeUtensil();

    // method for specific utensil settings
    // used switch bc if doesn't work
    public static UtensilFactory perTool(String type, GraphicsContext g) {

        if(type.equalsIgnoreCase("Pen1")){
             return new Pen(g);
        }

        else if(type.equalsIgnoreCase("Pen2")){
            return new Pen(g);
        }

        else if(type.equalsIgnoreCase("Highlighter1")){
            return new Highlighter(g);
        }

        else if(type.equalsIgnoreCase("Highlighter2")){
            return new Highlighter(g);
        }
        // default utensil
        return new Pen(g);
    }

    //=========================

    public LinearGradient gradient(){
        //LinearGradient col1 = new LinearGradient(0.0,Color.TRANSPARENT.getOpacity(), Color.RED)
        Stop col1 = new Stop(0, Color.TRANSPARENT);
        Stop col2 = new Stop(1, color());

        // setup specific vars for each utensil to individually override
        double startX = 0;
        double startY = 0;
        double endX = 5;
        double endY = 5;

        return new LinearGradient(startX,startY,endX,endY,
                true, CycleMethod.NO_CYCLE, col1,col2);
    }

    public void applySettings(GraphicsContext gc){
        gc.setLineWidth(width);

        if(getGrad()){
            LinearGradient grad = gradient();
            gc.setStroke(grad);
            gc.setFill(grad);
        }
        else{
            gc.setStroke(color());
            gc.setFill(color());
        }

        gc.setGlobalAlpha(transparency);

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


