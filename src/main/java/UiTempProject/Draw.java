package UiTempProject;

import java.util.ArrayList;
import java.util.List;

public class Draw implements CommandInterface {

    private Marking draw;

    // the tool to get activity points from
    UtensilFactory tool;


    // WritableImage first, WritableImage last
    public Draw(Marking draw) {
        this.draw = draw;

    }


    List<double[]> points = new ArrayList<double[]>();

    public void addPoint(double x, double y) {

        // list of tuples / list of lists for x and y points respectively
        points.add(new double[]{x, y});
        //points.add(points[]{x,y});
    }
    // setter for active tool
    public void setTool(UtensilFactory tool) {
        this.tool = tool;
    }


    // command for calling execute on draw

    @Override
    public void execute() {
        // uses the oints from the list, and the utensil that is active
        draw.operationDraw(points, tool);
    }

}


/**
 * Constructor
 * execute command from interface
 */