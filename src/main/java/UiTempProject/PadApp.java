package UiTempProject;

import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

public class PadApp extends Application {

    PadTemplate SPad = new SketchPad();
    PadTemplate GPad = new GridPad();


    @Override
    public void start(Stage stage) {
        //stage is the window
        stage.setTitle("PAD APP");
        stage.setResizable(true);

        changePad(stage);

        stage.setScene(SPad.scene);

        // switch pad
        //stage.setScene(GPad.scene);

        stage.setOnCloseRequest(e ->
                System.out.println("missing logic for closing the window" + e.getEventType()));

        stage.show();
    }

    MyToolbar t =  new MyToolbar();
    //ToggleButton c = t.getChange_Pad();

    Button Pen1 = t.getPen_1();
    Button Pen2 = t.getPen_2();

    Button Highlighter1 = t.getHighlighter_1();
    Button Highlighter2 = t.getHighlighter_2();

    Button Erase =  t.getErase();

    Button Undo = t.getUndo();
    Button Redo = t.getRedo();

// methods for switching between pads on button click of the change_pad button in the ui
    public void changePad(Stage stage) {
        ToggleButton sketch = SPad.getToolbar().Change_Pad;
        ToggleButton grid = SPad.getToolbar().Change_Pad;

        SPad.displayBackground();
        GPad.displayBackground();

        // Action Listener
        sketch.setOnAction(e -> {

            stage.setScene(GPad.scene);
            //System.out.println("Changing Pad");
        });


        grid.setOnAction(e -> {
            stage.setScene(SPad.scene);
        });
    }


}

// ("")
    // command pattern will directly connect commands to the interface.


/*
// main class, single class from where everything begins.
// Follows singleton principle from S.O.L.I.D

       connect logic of each parrt of template patt in ui classes
       should use constructor to keep values bc id want to use facade or decorator patt for that


//\IdeaProjects\Final-Project-OOD\--module-path "C:\Jpackages\javafx-sdk-26.0.1\lib" --add-modules javafx.controls,javafx.fxml,javafx.graphics


        Template pattern for pad variants

        Factory Pattern for Utensils

        Command pattern for Dealing with functions of the program across all drawing surfaces,
            for example, Undo, redo and draw are all supposed to work on each canvas type.

        considerationg decorator, probably facade for Ui. command connecting directly to ui

        JavaFx Components I will be using in priority coding order:

            - Canvas
            - Button
            - Toolbar
            - Slider

            Nice to have (In order of... "I Want"):

            - ToolTip
            - Toggle Button (Highlights Active Tool)
            - ContextMenu
                (Popup Menu when a user selects a tool-> allows for tool specific changes on the fly SUBVIEW B2)
            - ColorPicker

        NOTE NOT CURRENT

        Adapter pattern could be used to write a return of each function the program executes,(Or method)
            eventually this pattern could be utilized for capabilities for saving to multiple different file types.

        COR could be used in logging instead of adapter that involves
            - saving steps a user does often,
            - creating macros,
            - saving errors and making note how often they occur including during what method calls.

       Builder pattern could be used for creating utensils based on templates from a template pattern,
            and then allow a user to create custom toolbars and save them.

 */
