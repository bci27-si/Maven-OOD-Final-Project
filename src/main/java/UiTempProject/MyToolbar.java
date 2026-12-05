package UiTempProject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

public class MyToolbar {

    //PadInvoker coms = new PadInvoker();
    //private GraphicsContext gc;

    Pane tool = new HBox(2);
    //HBox toolbar = new HBox();

    //FIXME leave for now, test later move to use proper data per tool
    public Pane getTool() {
        //if ()
        return tool;
    }
    //all buttons here

    // toggle button for changing between pad types
    ToggleButton Change_Pad =  new ToggleButton(" Change Pad ");

    // Pen, PenX, Highlighter, HighlighterX
    Button Pen_1 = new Button(" Pen 1 ");
    Button Pen_2 = new Button(" Pen 2 ");

    Button Highlighter_1 = new Button(" Highlighter 1 ");
    Button Highlighter_2 = new Button(" Highlighter 2 ");

    Button Erase = new Button(" Erase ");

    Button Undo = new Button(" Undo ");
    Button Redo = new Button(" Redo ");

    //slider
    Slider slider = new Slider();

    public void MyBar(Pane root, GraphicsContext gc) {
// leave this0
        // Possible future updates-- Button(String text, Node icon);

        // add the tools to toolbar
        tool.getChildren().addAll(Pen_1, Pen_2, Highlighter_1, Highlighter_2, Erase, Undo, Redo);

        //toggle / toggles
        tool.getChildren().add(Change_Pad);

        //slider/ sliders
        tool.getChildren().addAll(slider);

    }

    // for now ill setup getters for the buttons then
    //  move everything around later to fit the coerrect way once it works / starts to work out

    public ToggleButton getChange_Pad() {

        return Change_Pad;
    }

    public Button getPen_1() {
        return Pen_1;
    }

    public Button getPen_2() {
        return Pen_2;
    }

    public Button getHighlighter_1() {
        return Highlighter_1;
    }

    public Button getHighlighter_2() {
        return Highlighter_2;
    }

    public Button getErase() {
        return Erase;
    }

    public Button getUndo() {
        return Undo;
    }

    public Button getRedo() {
        return Redo;
    }

    public Slider getSlider() {
        // not sure how this will work with all three vals
        // either create multiple gets for overloading or two with 1 and logic ladder ( if's )

        return slider;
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
