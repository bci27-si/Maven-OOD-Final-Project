package UiTempProject;


import javafx.scene.image.WritableImage;

public class Draw implements CommandInterface {

    private Marking draw;
    //private param input;


    // cnv before and after utensil draws. like an overlay
    WritableImage first;
    WritableImage last;

    public Draw(Marking draw, WritableImage first, WritableImage last) {

        this.draw = draw;
        this.first = first;
        this.last = last;
    }

    // command for calling execute on draw

    @Override
    public void execute() {

        draw.operationDraw();
    }

}


/**
 * Constructor
 * execute command from interface
 */