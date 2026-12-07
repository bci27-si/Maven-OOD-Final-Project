package UiTempProject;

public class Do {

    Marking mark;

    // logic for these commands goes here
    public Do(Marking mark){
        this.mark = mark;
    }
    // using the undo list, reverts that the last action was on the active pad
    public void operationUndo() {

        if(CommandInterface.UndoList.isEmpty()){
            System.out.println("There are no commands to undo.");
            return;
        }

        //adding the most recent command action
        CommandInterface recentCmd = CommandInterface.UndoList.remove(CommandInterface.UndoList.size()-1);
        CommandInterface.RedoList.add(recentCmd);

        // adds the last stroke to the correct place so it can be undone
        mark.operationRedraw(CommandInterface.UndoList);
    }

    // using the redo list, reverts the action to the active
    public void operationRedo() {
        if(CommandInterface.RedoList.isEmpty()){
            System.out.println("There are no commands to Redo.");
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
