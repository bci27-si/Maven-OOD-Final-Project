package UiTempProject;

public class Undo implements CommandInterface {

    Do u;
    public Undo(Do u) {
        this.u = u;
    }

    @Override
    public void execute() {
        u.OperationUndo();
    }

    // concrete ocmmand class

        // do is the reciever class
        // param is the paramaters

}
