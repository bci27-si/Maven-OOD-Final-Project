package UiTempProject;

public class PadInvoker{

/*
private command

    public void setCommand(command){

    }
*/

    public void addCommand(CommandInterface cmd) {


    }

    public void executeCommand(CommandInterface exCmd) {

    }

/*
    //=======================================
    // ui even listeners placed here for now


        slider.valueProperty().addListener((obs, oldVal, newVal) -> {

        //g.setLinewidth(double lw); // default value is 1.0 SET A MAXIMUM SIZE IT GOES TO +INFINITY
        gc.setLineWidth(newVal.doubleValue());
        System.out.println("Val: " + newVal);
    });

        Change_Pad.setOnAction(e -> {

        if (Change_Pad.isSelected()) {

// get children.bringtofront

            System.out.println("Change Pad Selected: GridPad Enabled");

        } else if (!Change_Pad.isSelected()) {


            System.out.println("Change Pad Not Selected: Default (SketchPad) ");
        }

        System.out.println("Changing Pad");
    });


    UtensilFactory pen = new Pen(gc);
    UtensilFactory h = new Highlighter(gc);


    //listener for button 1
        Pen_1.setOnAction(e ->{

        // just setup the pen here
        pen.makeUtensil();

        System.out.println("Pen1 pressed");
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
