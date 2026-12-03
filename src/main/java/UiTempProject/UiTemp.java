package UiTempProject;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class UiTemp extends Application {

    /// ***** proposed plan; *****
    /// use decorator.
    ///     - canvas is the parent class everything looks up to,
    ///
    /// ===========
    /// then using child classes work with adding certain parts to it.
    /// - buttons, and slider in one class
    /// - utensil logic called from a utensilUi class
    /// - errors related to actions
    /// - etc

    @Override
    public void start(Stage stage) throws Exception {
        //stage is the windwow
        stage.setTitle("PAD APP");
        stage.setResizable(true);


        stage.setOnCloseRequest(e -> {
            System.out.println("missing logic for closing the window");
        });

        stage.show();
    }


}
//FIXME move this logic when tested for function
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

            }
            return;
        }
*/


// ("")
    // probably will use decorator of facade for this ui. Canvas will be the sort of main baby

    // command pattern will directly connect commands to the interfcae.
    // this will connect to the main for PadApp. Ui Gets run et. need to figure out how first everything sort of goes together


    /*


    JavaFx Components I will be using in priority coding order:

            - Canvas
            - Button
                ui components--
                Action Event
                    https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.base/javafx/event/ActionEvent.html

                Event Handler
                    https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.base/javafx/event/EventHandler.html

            - Toolbar
                https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.controls/javafx/scene/control/ToolBar.html

            - Slider

            Nice to have (In order of... "I Want"):
            - ToolTip
                https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.controls/javafx/scene/control/skin/TooltipSkin.html#%3Cinit%3E(javafx.scene.control.Tooltip)

            - Toggle Button (Highlights Active Tool)
                https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.controls/javafx/scene/control/ToggleButton.html

            - ContextMenu
                (Popup Menu when a user selects a tool-> allows for tool specific changes on the fly SUBVIEW B2)
            - ColorPicker

            - canvas
                https://docs.oracle.com/javafx/2/canvas/jfxpub-canvas.htm
                ** quite useful for what im doing **

            - basic inspiration for javafx
                https://youtu.be/FLkOX4Eez6o


public UiTemplate() {
        // constructor for Ui Components,
        // make sure components for-- i think thats just for threading

    }

     */

/*

- add javafx to the project as an sdk.
- File > projectStructure > Library > add "the library from its directory"

 CHANGE THE SCOPE OF THE DEPENDENCY to "Provided"
 then go to modules and add the module. if you dno't this error will appear in terminal:
      "Error: JavaFX runtime components are missing, and are required to run this application"

 */

//in case of another java fx package problem...
// C:\Users\NAME\.jdks\jdk-27.0.1.1\lib
// C:\Jpackages\javafx-sdk-26.0.1\lib

