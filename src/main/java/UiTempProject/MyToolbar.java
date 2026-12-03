package UiTempProject;

import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

public class MyToolbar extends UiTemp {

    private GraphicsContext gc;
    Pane tool = new HBox(7);
    //HBox toolbar = new HBox();


    public Pane getTool() {

        return tool;
    }

    public void MyBar(Scene scene, GraphicsContext gc) {

        //all buttons here
        // Pen, PenX, Highlighter, HighlighterX
        Button LB1 = new Button("Tool 1");
        Button LB2 = new Button("Tool 2");
        Button LB3 = new Button("Tool 3");
        Button LB4 = new Button("Tool 4");
        Button LB5 = new Button("Undo");
        Button LB6 = new Button("Redo");
        Button LB7 = new Button("Erase");

// add the tools for
        tool.getChildren().addAll(LB1, LB2, LB3, LB4, LB5);

        // Possible future updates-- Button(String text, Node icon);

        //slider
        Slider slider = new Slider();

        slider.valueProperty().addListener((obs, oldVal, newVal) -> {

            System.out.println("Val: " + newVal);
        });

        UtensilTemplate pen = new Pen(gc);
        UtensilTemplate h = new Highlighter(gc);


        //listner for button 1
        LB1.setOnAction(e ->{

            // just setup the pen here
            pen.makeUtensil();

            System.out.println("LB1 pressed");
        });

        //listner for button 2
        LB2.setOnAction(e ->{

            h.makeUtensil();

            System.out.println("LB2 pressed");
        });

        //listner for button 3

        LB3.setOnAction(e ->{
            System.out.println("LB3 pressed");
        });

        //listner for button 4
        LB4.setOnAction(e ->{

        });

        //listner for button 5
        LB5.setOnAction(e ->{
            System.out.println("LB5 pressed");
        });


    }

    public void newTool(UtensilTemplate utensil) {
        utensil.makeUtensil();
        gc.setGlobalAlpha(utensil.getTransparency());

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