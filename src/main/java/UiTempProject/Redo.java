package UiTempProject;

public class Redo implements CommandInterface {

    private Do r;

    public Redo(Do r) {
        this.r = r;
    }

    @Override
    public void execute() {
        r.operationRedo();
    }

    /**
     *  concrete command class
     *  creates Do Object from receiver class
     *  constructor Redo
     *  uses execute command from CommandInterface
     */
}




