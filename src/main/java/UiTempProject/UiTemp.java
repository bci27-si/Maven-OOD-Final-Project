package UiTempProject;

import javafx.application.Application;
import javafx.stage.Stage;

public class UiTemp extends Application {

    @Override
    public void start(Stage stage) {
        //stage is the window
        stage.setTitle("PAD APP");
        stage.setResizable(true);
        PadTemplate GPad = new GridPad();
        PadTemplate SPad = new SketchPad();

        GPad.displayBackground();
        SPad.displayBackground();


        stage.setScene(GPad.scene);
        stage.setScene(SPad.scene);

        stage.setOnCloseRequest(e ->
                System.out.println("missing logic for closing the window" + e.getEventType()));

        stage.show();
    }
}

/*
        public Boolean activeLayer() {
            // check for canvas
            try {
                // use instanceof

                if (canvas instanceof Canvas) {
                    return true;
                }
            }
            catch (Exception e) {
            return;
            }
        }
// ("")
    // command pattern will directly connect commands to the interface.

*/