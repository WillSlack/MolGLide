package uk.co.jcox.chemvis.application.moleditorstate

import uk.co.jcox.chemvis.application.graph.LevelContainer
import uk.co.jcox.chemvis.application.moleditorstate.action.IAction

import uk.co.jcox.chemvis.application.moleditorstate.action.AtomReplacementAction

class ActionManager (
    private val levelContainer: LevelContainer
) {

    private val pastActions = ArrayDeque<IAction>()
    private val discardedActions = ArrayDeque<IAction>()

    fun executeAction(action: IAction) {
        action.execute(levelContainer)
        pastActions.addLast(action)
    }


    fun undoLastAction() {
        if (pastActions.isNotEmpty()) {
            val last = pastActions.removeLast()
            if (last is AtomReplacementAction){
                // logic for if there is a single group left
                //atom = last.getAtom()
                
                last.setAtomVisible()
            }
            last.undo(levelContainer)
            discardedActions.addLast(last)
        }
    }

    fun restoreLastAction() {
        if (discardedActions.isNotEmpty()) {
            val last = discardedActions.removeLast()
            executeAction(last)
        }
    }
}