package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class Marking {

    GraphicsContext gc;
    UtensilFactory mUtensil;

    public Marking(GraphicsContext gc){
        this.gc = gc;
    }

    public void setCurrentUtensil(UtensilFactory u){

        mUtensil = u;
    }

    public void operationDraw(){

        mUtensil.makeUtensil();
        gc.stroke();

        //System.out.println("operation Draw ");
    }

    public void operationErase(){

        mUtensil.makeUtensil();
        gc.stroke();
        //System.out.println("operation Erase ");

    }

    /**
     * Marking receiver class
     * methods;
     * operationDraw
     * operationErase
     *
     */
}
