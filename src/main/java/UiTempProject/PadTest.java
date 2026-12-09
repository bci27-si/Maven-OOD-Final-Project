package UiTempProject;

import java.util.ArrayList;

import javafx.application.Application;
import javafx.geometry.Bounds;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.MouseButton;
import javafx.event.Event;
import javafx.scene.Node;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.robot.Robot;

import static javafx.application.Application.launch;


public class PadTest extends Application {

    Robot robot;
    PadApp app;
    Stage stage;

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        app = new PadApp();
        app.start(stage);
        robot = new Robot();
        uiComponent();
        repeatDraw();


    }

    public static void main(String[] args) {
// run the java event simulation. apparently its built in
        launch(args);
    }

    // create a reference to my toolbar
    MyToolbar toolbar;

// get all the components of the toolbar
    Button pen1 = toolbar.getPen_1();
    Button pen2 = toolbar.getPen_2();

    Button Highlighter1 = toolbar.getHighlighter_1();
    Button Highlighter2 = toolbar.getHighlighter_2();

    Button erase =  toolbar.getErase();

    Button undo = toolbar.getUndo();
    Button redo = toolbar.getRedo();

    Slider slider = toolbar.getSlider();

    ToggleButton change_pad = toolbar.getChange_Pad();

// list for all the utensil buttons
    ArrayList<Button> uiButtons = new ArrayList<>();

    // add all the ui buttons that will be used to test draw
    public void uiComponent() {

        uiButtons.add(pen1);
        uiButtons.add(pen2);

        uiButtons.add(Highlighter1);
        uiButtons.add(Highlighter2);

        uiButtons.add(erase);
    }


    public void mouseMove(Node node){
        Bounds b = node.localToScreen(node.getBoundsInLocal());

        robot.mouseMove(b.getMinX(), b.getMinY());

    }


    // for the for loop to call for each button to click
    public void getClicks(Node node) {

        mouseMove(node);
        robot.mouseClick(MouseButton.PRIMARY);

    }

/*
    private int click;

    public void setClicks(int clicks) {
        this.click = click;
    }
 */

    // draw a line before selecting any utensils
    /*
    Not selecting but drawing first (testing what ahppens if no tool is selected.
        -->** (I already know it defaults to pen, but its a test class...)) **<--
                - move mouse,
                - click and draw,
                - adjust slider,
                - click and draw,
                - undo,
                - redo,
                - select tool,
                - repeat with each tool,
                - toggle to second pad, repeat.
                 */

    // select REPEAT Draw
    public void repeatDraw() {

        // FIXME change to getter or whatever later
        int pads = 2;

        // get the total number of pads then -1
        for (int i = (pads-1); ; i--) {
            // click each button, draw a line move on
            for (int j = uiButtons.toArray().length; !uiButtons.isEmpty(); j--) {

                System.out.println("Testing button: " + uiButtons.get(j));

                mouseMove(uiButtons.get(j));
                robot.mousePress(MouseButton.PRIMARY);

                mouseMove(uiButtons.get(j));
                robot.mouseRelease(MouseButton.PRIMARY);
            }

            /*
            use these for events in between
            ** uit eements NOT in List
            * - unod
            * - redo
            * - slider
            * - toggle
             */

        }



    }



}


/*

public void clickButton(Node button){
    MouseEvent click = new MouseEvent(MouseEvent.MOUSE_CLICKED, 10, 50, 10, 50, MouseButton.PRIMARY, 1, false, false, false,
            false,false,false,false,false,null,null);
    // the buttons are all set with the Hbox in pane in scene

    Event.fireEvent(button,click);

}

public void moveSlider(double sliderV){
    // change the slider and draw another line
    double newVal = sliderV;
    slider.setValue(sliderV);

    adjustmentEvent = new
}
 */