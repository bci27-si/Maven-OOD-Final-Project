package UiTempProject;

public class Redo implements CommandInterface {

    Do r;

    public Redo(Do r) {
        this.r = r;
    }

    @Override
    public void execute() {
        r.OperationRedo();
    }

    // concrete ocmmand class
}




