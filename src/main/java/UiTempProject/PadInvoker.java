package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class PadInvoker{

    //UtensilFactory pen = new Pen(gc);
    //UtensilFactory h = new Highlighter(gc);

    Marking marker;
    //Canvas canvas;
    //GraphicsContext gc;

// holds here
    CommandInterface drawCmd;

    // active utensil
    UtensilFactory utensil;


    // add all listeners here
    public void connectListener(MyToolbar bar, GraphicsContext g){

        marker = new Marking(g);
        drawCmd = new Draw(marker);


        //listener for pen 1
        bar.getPen_1().setOnAction(e ->{

            // just setup the pen here
            utensil = new Pen(g);
            utensil.makeUtensil();
            marker.setCurrentUtensil(utensil);

            System.out.println("Pen1 pressed");
        });


    }



    public void addCommand(CommandInterface cmd) {

    }

    public void executeCommand(CommandInterface exCmd) {
        addCommand(exCmd);
        exCmd.execute();

    }

    public CommandInterface getCommand() {

        return drawCmd;
    }

/*
    //=======================================
    // ui even listeners placed here for now


        slider.valueProperty().addListener((obs, oldVal, newVal) -> {

        //g.setLinewidth(double lw); // default value is 1.0 SET A MAXIMUM SIZE IT GOES TO +INFINITY
        gc.setLineWidth(newVal.doubleValue());
        System.out.println("Val: " + newVal);
    });



    //listener for button 2
        Pen_2.setOnAction(e ->{

        h.makeUtensil();

        System.out.println("Pen2 pressed");
    });

    //listener for button 3

        Highlighter_1.setOnAction(e ->{
        System.out.println("Highlighter1 pressed");
    });

    //listener for button 4
        Highlighter_2.setOnAction(e ->{

        System.out.println("Highlighter2 pressed");

    });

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



}
