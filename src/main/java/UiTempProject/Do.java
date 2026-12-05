package UiTempProject;

public class Do {
    // logic for these commands goes here
    public Do(){

    }

    public void OperationUndo() {

        if(CommandInterface.UndoList.isEmpty()){
            System.out.println("There are no commands to undo.");

        }
        //adding the most recent command action
        CommandInterface recentCmd = CommandInterface.UndoList.get(CommandInterface.UndoList.size()-1);
        CommandInterface.RedoList.add(recentCmd);

        //recentCmd.
    }
// try restore method
    /*
    graphics context --> restore()
     */

    public void OperationRedo() {
        if(CommandInterface.RedoList.isEmpty()){
            System.out.println("There are no commands to undo.");

        }

        //adding the most recent command action
        CommandInterface recentCmd = CommandInterface.RedoList.get(CommandInterface.UndoList.size()-1);
        CommandInterface.RedoList.add(recentCmd);

        //recentCmd.

    }

/**
 * Do receiver class
 * methods;
 * OperationUndo
 * operationRedo
 *
 */
}
