package net.whg.we.main;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * The update pipeline is triggered each frame to prepare a scene to be
 * rendered, or run logic which needs to be executed every frame.
 */
public class UpdatePipeline implements IPipelineAction {

    private final List<IUpdatable> objects = new CopyOnWriteArrayList<>();

    private final Timer timer;

    /**
     * Creates a new update pipeline object.
     *
     * @param timer
     *     - The timer associated with this update pipeline.
     */
    public UpdatePipeline(Timer timer) {
        this.timer = timer;
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void enableBehavior(AbstractBehavior behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void disableBehavior(AbstractBehavior behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
