package UiTempProject;

import java.util.ArrayList;
import java.util.List;

public interface CommandInterface {
    // execute command
    void execute();

    // list for undo and redo actions
    List<CommandInterface> UndoList = new ArrayList<>();

    List<CommandInterface> RedoList = new ArrayList<>();
}
