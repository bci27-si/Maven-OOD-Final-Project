package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import java.util.List;

public class Marking {

    private GraphicsContext gc;
    private UtensilFactory mUtensil;

    public Marking(GraphicsContext gc){
        this.gc = gc;
    }

    public void setCurrentUtensil(UtensilFactory u){

        mUtensil = u;
    }

    public void operationDraw(List<double[]> pts, UtensilFactory tool){

        tool.makeUtensil();

        gc.beginPath();
        gc.moveTo(pts.get(0)[0],pts.get(0)[1]);

        for (double[] p : pts){
            gc.lineTo(p[0],p[1]);
        }
        gc.stroke();

        //System.out.println("operation Draw ");
    }

    // redo method but redrawing everything after being removed.
    public void operationRedraw(List<CommandInterface> stroke){
        gc.clearRect(0,0,gc.getCanvas().getWidth(),gc.getCanvas().getHeight());
        for (CommandInterface c: stroke){
            c.execute();
        }
    }

    public void operationErase(List<double[]> pts,UtensilFactory tool){

        tool.makeUtensil();

        gc.beginPath();
        gc.moveTo(pts.get(0)[0],pts.get(0)[1]);

        for (double[] p : pts){
            gc.lineTo(p[0],p[1]);
        }
        gc.stroke();
            //System.out.println("operation Erase ");
        }

    }

    /**
     * Marking receiver class
     * methods;
     * operationDraw
     * operationErase
     *
     */

