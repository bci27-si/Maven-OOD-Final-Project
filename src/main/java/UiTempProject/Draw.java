package UiTempProject;


import javafx.scene.image.WritableImage;

import java.util.ArrayList;
import java.util.List;

public class Draw implements CommandInterface {

    private Marking draw;
    //private param input;

    // cnv snapshot for saving / reverting a large amount of changes
    //WritableImage first;
    //WritableImage last;

    // the tool to get activity points from
    UtensilFactory tool;


    // WritableImage first, WritableImage last
    public Draw(Marking draw) {
        this.draw = draw;
        //this.first = first;
        //this.last = last;
    }


    List<double[]> points = new ArrayList<double[]>();

    public void addPoint(double x, double y) {

        // list of tuples / list of lists for x and y points respectively
        points.add(new double[]{x, y});
        //points.add(points[]{x,y});
    }

    public void setTool(UtensilFactory tool) {
        this.tool = tool;
    }


    // command for calling execute on draw

    @Override
    public void execute() {

        draw.operationDraw();
    }

}


/**
 * Constructor
 * execute command from interface
 */