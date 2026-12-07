package UiTempProject;

import javafx.application.Application;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

public class PadApp extends Application {

    // child pad objects
    private PadTemplate SPad = new SketchPad();
    private PadTemplate GPad = new GridPad();

    @Override
    public void start(Stage stage) {
        //stage is the window
        stage.setTitle("PAD APP");
        stage.setResizable(true);

        // child canvas display
        SPad.displayBackground();
        GPad.displayBackground();

        // pad toggle button call and default pad
        changePad(stage);
        stage.setScene(SPad.scene);

        stage.setOnCloseRequest(e ->
                System.out.println("Listener for closing the window" + e.getEventType()));

        stage.show();
    }

// methods for switching between pads on button click of the change_pad button in the ui
    public void changePad(Stage stage) {
        ToggleButton sketch = SPad.getToolbar().Change_Pad;
        ToggleButton grid = GPad.getToolbar().Change_Pad;

        // Action Listener for
        sketch.setOnAction(e -> {

            stage.setScene(GPad.scene);
            GPad.switchCanvas();

            // swap pads
            grid.setSelected(true);
            sketch.setSelected(false);
        });

        grid.setOnAction(e -> {
            stage.setScene(SPad.scene);
            SPad.switchCanvas();

            grid.setSelected(false);
            sketch.setSelected(true);
        });
    }

    /**
     * PadApp main [client] Class
     * Contains;
     * start9Stage stage0
     * changePad9Stage stage0
     *
     * change pad has logic for switching pads
     *
     */
}


