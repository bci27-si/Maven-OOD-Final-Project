package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

public class MyToolbar {

    PadInvoker coms = new PadInvoker();

    private GraphicsContext gc;
    Pane tool = new HBox(7);
    //HBox toolbar = new HBox();

    //FIXME leave for now, test later move to use proper data per tool
    public Pane getTool() {
        //if ()
        return tool;
    }



    public void MyBar(Pane p, GraphicsContext gc) {

        //all buttons here
        // Pen, PenX, Highlighter, HighlighterX
        Button Pen_1 = new Button("Pen 1");
        Button Pen_2 = new Button("Pen 2");
        Button Highlighter_1 = new Button("Highlighter 1");
        Button Highlighter_2 = new Button("Highlighter 4");
        Button Undo = new Button("Undo");
        Button Redo = new Button("Redo");
        Button Erase = new Button("Erase");

        // toggle button for changing between pad types
        ToggleButton Change_Pad =  new ToggleButton("Change Pad");

        // add the tools to toolbar
        tool.getChildren().addAll(Pen_1, Pen_2, Highlighter_1, Highlighter_2, Undo, Redo, Erase, Change_Pad);

        // Possible future updates-- Button(String text, Node icon);


        //slider
        Slider slider = new Slider();
        tool.getChildren().addAll(slider);

    }

}
/*

for toolbar
- pane for drag and drop
- mouse event handler for drag and drop
- orientation horiz or vertical for collapsing toolbar
- add node for seperators between buttons
- add buttons
-


- add slider
- OPTIONS
 set a static boolean for each of the four tools, and when the event handler


 */

/*
    public void newTool(UtensilTemplate utensil) {
        utensil.makeUtensil();
        gc.setGlobalAlpha(utensil.getTransparency());

    }

*/
