package UiTempProject;

import java.util.ArrayList;
import java.util.List;

public interface CommandInterface {
    // execute command
    void execute();

    // list for undo and redo for another time
    List<CommandInterface> UndoList = new ArrayList<>();

    List<CommandInterface> RedoList = new ArrayList<>();

}
