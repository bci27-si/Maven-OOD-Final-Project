package UiTempProject;

import java.util.ArrayList;
import java.util.List;

public class Erase implements CommandInterface {

    // command for calling execute on erase

    private Marking erase;
    //private param input;
    UtensilFactory tool;

    public Erase(Marking erase) {
        this.erase = erase;
    }
    List<double[]> points = new ArrayList<>();

    //contain locations of eraser and erase those specific parts.
    // note, may cause some kind of error with redo and undo once certain strokes get  erased..

    public void addPoint(double x, double y) {

        // list of tuples / list of lists for x and y points respectively
        points.add(new double[]{x, y});
        //points.add(points[]{x,y});
    }

    // setter for active tool
    public void setTool(UtensilFactory tool) {
        this.tool = tool;
    }

    @Override
    public void execute() {
        erase.operationErase(points, tool);
    }

}

