package UiTempProject;

import javafx.application.Application;
import javafx.stage.Stage;

public class UiTemp extends Application {

    @Override
    public void start(Stage stage) {
        //stage is the window
        stage.setTitle("PAD APP");
        stage.setResizable(true);

        PadTemplate SPad = new SketchPad();
        PadTemplate GPad = new GridPad();


        SPad.displayBackground();
        GPad.displayBackground();

        //MyToolbar b = PadTemplate.getToolbar();
        //b.set
        //b.move it to front

        //b.getChange_Pad

        stage.setScene(SPad.scene);
        stage.setScene(GPad.scene);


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