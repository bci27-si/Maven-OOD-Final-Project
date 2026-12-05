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

    /**
     *  concrete command class
     *  creates Do Object from receiver class
     *  constructor Undo
     *  uses execute command from CommandInterface
     */
}

