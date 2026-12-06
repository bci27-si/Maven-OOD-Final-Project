package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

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

//FIXME this is not supposed to be a template method. FACTORY IMPLEMENTATION

    public String makeUtensil(){
        useColor();
        utensilWidth();
        utensilTransparency();
        applySettings(gc);

        return "Utensil: Width: " + width + " Transparency: " + transparency;
    }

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

    public abstract boolean getGrad();
    public abstract double defaultWidth();

    public abstract double utensilWidth();
    public abstract double utensilTransparency();

    //=========================

    // set a default color for the utensil then override
    public Color color(){
        return Color.BLACK;
    }

    //=========================

    public LinearGradient gradient(){
        //LinearGradient col1 = new LinearGradient(0.0,Color.TRANSPARENT.getOpacity(), Color.RED)
        Stop col1 = new Stop(0, Color.TRANSPARENT);
        Stop col2 = new Stop(1, color());

        // setup specific vars for each utensil to individually override
        double startx = 0;
        double starty = 0;
        double endx = 5;
        double endy = 5;
        LinearGradient grad = new LinearGradient(startx,starty,endx,endy,
                true, CycleMethod.NO_CYCLE, col1,col2);

        return grad;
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

        //gc.setFill(Color.TRANSPARENT);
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
