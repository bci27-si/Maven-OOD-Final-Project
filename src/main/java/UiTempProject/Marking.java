package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class Marking {

    public Marking(GraphicsContext gc){
        this.gc = gc;
    }


    GraphicsContext gc;

    UtensilFactory mUtensil;

    public void setCurrentUtensil(UtensilFactory u){

        mUtensil = u;
    }

    public void operationDraw(){

        mUtensil.makeUtensil();
        gc.stroke();

        System.out.println("operation Draw ");

    }



    public void operationErase(){

        System.out.println("operation Erase *** NOT complete");

    }

}
