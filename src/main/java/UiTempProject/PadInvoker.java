package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class PadInvoker {

    Marking marker;

    // Draw command here
    CommandInterface drawCmd;

    // active utensil
    UtensilFactory utensil;

    MyToolbar bar;
    GraphicsContext g;

    // add all listeners here
    public void connectListener(MyToolbar bar, GraphicsContext g) {

        this.bar = bar;
        this.g = g;// keeping to store for utensil check so it doesnt throw errors

        marker = new Marking(g);
        drawCmd = new Draw(marker);

        //listener for pen 1
        bar.getPen_1().setOnAction(e -> {

            // just setup the pen here
            utensil = new Pen(g);
            utensil.makeUtensil();

            // SET PEN WIDTH
            bar.getSlider().setValue(utensil.getWidth());
            marker.setCurrentUtensil(utensil);

            System.out.println("Pen1 pressed");
        });

        bar.getSlider().valueProperty().addListener((obs, oldVal, newVal) -> {

            //g.setLinewidth(double lw); // default value is 1.0 SET A MAXIMUM SIZE IT GOES TO +INFINITY
            utensil.setWidth(newVal.doubleValue());
            System.out.println("Val: " + newVal);
        });


        bar.getPen_2().setOnAction(e -> {
            utensil = new Pen(g);
            utensil.makeUtensil();

            bar.getSlider().setValue(utensil.getWidth());
            marker.setCurrentUtensil(utensil);
        });

        bar.getHighlighter_1().setOnAction(e -> {

            utensil = new Highlighter(g);
            utensil.makeUtensil();

            bar.getSlider().setValue(utensil.getWidth());
            marker.setCurrentUtensil(utensil);
        });

        bar.getHighlighter_2().setOnAction(e -> {
            utensil = new Highlighter(g);
            utensil.makeUtensil();

            bar.getSlider().setValue(utensil.getWidth());
            marker.setCurrentUtensil(utensil);
        });

    }

    public void utensilCheck(){

        if(utensil == null){
            utensil = new Pen(g);
            utensil.makeUtensil();

            // fix slider and
            marker.setCurrentUtensil(utensil);
            bar.getSlider().setValue(utensil.getWidth());

        }

    }

    public void addCommand(CommandInterface cmd) {

    }

    public void executeCommand(CommandInterface exCmd) {

        // checks every time  in order
        utensilCheck();
        addCommand(exCmd);
        exCmd.execute();

    }

    public CommandInterface getCommand() {

        return drawCmd;
    }
}
/***
 * marking, CommandInterface, MyToolBar objects
 * connectListener(MyToolbar bar, GraphicsContext g ) contains listener objects for all of the toolbar
 * addCommand() - adds command to
 * executeCommand() - executes command sends to correct
 *
 *
 */

//FIXME some bug is causing the value of the tools to go back to where they started. prob width. fix later

/*
    //=======================================
    // ui even listeners placed here for now

    //listener for button 5
        Undo.setOnAction(e ->{
        System.out.println("Undo pressed");
    });

        Redo.setOnAction(e ->{
        System.out.println("Redo pressed");
    });

        Erase.setOnAction(e ->{
        System.out.println("Erase pressed");
    });


 */




