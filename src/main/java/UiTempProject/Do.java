package UiTempProject;

public class Do {
    // logic for these commands goes here
    public Do(){

    }

    public void OperationUndo() {

        if(CommandInterface.UndoList.isEmpty()){
            System.out.println("There are no commands to undo.");
            return;

        }
        //adding the most recent command action
        CommandInterface recentCmd = CommandInterface.UndoList.remove(CommandInterface.UndoList.size()-1);
        CommandInterface.RedoList.add(recentCmd);

        recentCmd.execute();

    }

    public void OperationRedo() {
        if(CommandInterface.RedoList.isEmpty()){
            System.out.println("There are no commands to undo.");
            return;
        }

        //adding the most recent command action
        CommandInterface recentCmd = CommandInterface.RedoList.remove(CommandInterface.RedoList.size()-1);
        CommandInterface.UndoList.add(recentCmd);

        recentCmd.execute();

    }

/**
 * Do receiver class
 * methods;
 * OperationUndo
 * operationRedo
 *
 */
}
