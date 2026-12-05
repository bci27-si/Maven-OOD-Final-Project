package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class PadInvoker{

    Marking marker;

// Draw command here
    CommandInterface drawCmd;

    // active utensil
    UtensilFactory utensil;

    // add all listeners here
    public void connectListener(MyToolbar bar, GraphicsContext g){

        marker = new Marking(g);
        drawCmd = new Draw(marker);

        if(bar == null){
            bar.getPen_1().setOnAction(e ->{

                // just setup the pen here
                utensil = new Pen(g);
                utensil.makeUtensil();
                marker.setCurrentUtensil(utensil);

                System.out.println("Pen1 pressed");
            });

        }

        //listener for pen 1
        bar.getPen_1().setOnAction(e ->{

            // just setup the pen here
            utensil = new Pen(g);
            utensil.makeUtensil();
            //utensil.setLineWidth(newVal.doubleValue());
            marker.setCurrentUtensil(utensil);

            System.out.println("Pen1 pressed");
        });
/*
        marker.valueProperty().addListener((obs, oldVal, newVal) -> {

            //g.setLinewidth(double lw); // default value is 1.0 SET A MAXIMUM SIZE IT GOES TO +INFINITY
            g.setLineWidth(newVal.doubleValue());
            System.out.println("Val: " + newVal);
        });

 */

        bar.getPen_2().setOnAction(e ->{
            utensil = new Pen(g);
            utensil.makeUtensil();

            marker.setCurrentUtensil(utensil);
        });

        bar.getHighlighter_1().setOnAction(e ->{

            utensil = new Highlighter(g);
            utensil.makeUtensil();

            marker.setCurrentUtensil(utensil);
        });

        bar.getHighlighter_2().setOnAction(e ->{
            utensil = new Highlighter(g);
            utensil.makeUtensil();

            marker.setCurrentUtensil(utensil);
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
