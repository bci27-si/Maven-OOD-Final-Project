package UiTempProject;

import javafx.scene.canvas.GraphicsContext;

public class PadInvoker {

    // undo and redo
    CommandInterface undoCmd;
    CommandInterface redoCmd;

    Marking marker;

    // Draw command here
    Draw drawCmd;

    // active utensil
    UtensilFactory ActiveUtensil;

    // per utensil settings
    UtensilFactory pen1,pen2,highlighter1,highlighter2;

    MyToolbar bar;
    GraphicsContext g;


    //FIXME put listeners into their own methods, split this into 3 methods, each takes a toolbar, and gc,
    // but only one listener with switch statements for standard buttons

    // add all listeners here
    public void connectListener(MyToolbar bar, GraphicsContext g) {

        this.bar = bar;
        this.g = g;// keeping to store for utensil check so it doesnt throw errors

        marker = new Marking(g);
        drawCmd = new Draw(marker);

        Do d =  new Do(marker);
        undoCmd = new Undo(d);
        redoCmd = new Redo(d);

        pen1 = UtensilFactory.perTool("Pen1",g);
        pen2 = UtensilFactory.perTool("Pen2",g);

        highlighter1 = UtensilFactory.perTool("Highlighter1",g);
        highlighter2 = UtensilFactory.perTool("Highlighter2",g);

        //listener for pen 1
        bar.getPen_1().setOnAction(e -> {

            // just setup the pen here
            ActiveUtensil = pen1;
            ActiveUtensil.makeUtensil();

            // fixed, tool created then width added.
            marker.setCurrentUtensil(ActiveUtensil);
            // SET WIDTH OF ACTIVE UTENSIL
            bar.getSlider().setValue(ActiveUtensil.getWidth());

            System.out.println("Pen-1 ; " + e);
        });

        bar.getSlider().valueProperty().addListener((obs, oldVal, newVal) -> {

            //g.setLinewidth(double lw);
            if (ActiveUtensil != null) {
                ActiveUtensil.setWidth(newVal.doubleValue());
            }

            System.out.println("Val: " + newVal);
        });

        //Pen 2 action listener for button in MyToolbar
        bar.getPen_2().setOnAction(e -> {
            ActiveUtensil = pen2;
            ActiveUtensil.makeUtensil();

            bar.getSlider().setValue(ActiveUtensil.getWidth());
            marker.setCurrentUtensil(ActiveUtensil);
            System.out.println("Highlighter-2 ; " + e);
        });

        //Highlighter 1 action listener for button in MyToolbar
        bar.getHighlighter_1().setOnAction(e -> {

            ActiveUtensil = highlighter1;
            ActiveUtensil.makeUtensil();

            bar.getSlider().setValue(ActiveUtensil.getWidth());
            marker.setCurrentUtensil(ActiveUtensil);

                System.out.println("Highlighter-1 ; " + e);
        });

        //Highlighter 2 action listener for button in MyToolbar
        bar.getHighlighter_2().setOnAction(e -> {
            ActiveUtensil = highlighter2;
            ActiveUtensil.makeUtensil();

            bar.getSlider().setValue(ActiveUtensil.getWidth());
            marker.setCurrentUtensil(ActiveUtensil);
            System.out.println("Slider Final Value; " + e);
        });

        bar.getUndo().setOnAction(e -> {
            undoCmd.execute();
        });

        bar.getRedo().setOnAction(e -> {
            redoCmd.execute();
        });
    }

    public void utensilCheck(){

        if(ActiveUtensil == null){
            ActiveUtensil = pen1;
            ActiveUtensil.makeUtensil();

            // fix slider
            marker.setCurrentUtensil(ActiveUtensil);
            bar.getSlider().setValue(ActiveUtensil.getWidth());

        }

    }

    public void addCommand(CommandInterface cmd) {
        if(cmd != null){
            CommandInterface.UndoList.add(cmd);
        }
    }

    public void executeCommand(CommandInterface exCmd) {

        // checks every time  in order
        utensilCheck();
        //addCommand(exCmd);
        exCmd.execute();

    }

    public CommandInterface getCommand() {

        return drawCmd;
    }

    public void beginStroke(double x, double y) {
        utensilCheck();
        drawCmd = new Draw(marker);
        drawCmd.setTool(ActiveUtensil);
        drawCmd.addPoint(x, y);

        addCommand(drawCmd);

    }

    public Draw getDrawCmd() {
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


