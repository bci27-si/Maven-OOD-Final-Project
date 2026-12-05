package UiTempProject;

import javafx.application.Application;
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

        SPad.displayBackground();
        GPad.displayBackground();

        changePad(stage);
        stage.setScene(SPad.scene);

        // switch pad
        //stage.setScene(GPad.scene);

        stage.setOnCloseRequest(e ->
                System.out.println("missing logic for closing the window" + e.getEventType()));

        stage.show();
    }

// methods for switching between pads on button click of the change_pad button in the ui
    public void changePad(Stage stage) {
        ToggleButton sketch = SPad.getToolbar().Change_Pad;
        ToggleButton grid = GPad.getToolbar().Change_Pad;

        // Action Listener
        sketch.setOnAction(e -> {

            stage.setScene(GPad.scene);
            GPad.SwitchCanvas();

            // swap pads
            grid.setSelected(true);
            sketch.setSelected(false);
        });

        grid.setOnAction(e -> {
            stage.setScene(SPad.scene);
            SPad.SwitchCanvas();

            grid.setSelected(false);
            sketch.setSelected(true);

        });
    }

}

//FIXME ad if / null check to tools so they don't randomly break in the background
// Sketch pad on bottom shows first

