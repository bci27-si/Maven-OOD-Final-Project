package UiTempProject;

public class Undo implements CommandInterface {

    private Do u;

    public Undo(Do u) {
        this.u = u;
    }

    @Override
    public void execute() {
        u.operationUndo();
    }

    /**
     *  concrete command class
     *  creates Do Object from receiver class
     *  constructor Undo
     *  uses execute command from CommandInterface
     */
}

