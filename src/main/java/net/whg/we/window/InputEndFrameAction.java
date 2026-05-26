package net.whg.we.window;

import net.whg.we.main.ILoopAction;
import net.whg.we.main.PipelineConstants;

/**
 * This action triggers the end-frame method for input objects near the end of
 * the loop to prepare the object for recieving input updates.
 */
public class InputEndFrameAction implements ILoopAction {

    private final Input input;

    public InputEndFrameAction(Input input) {
        this.input = input;
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
