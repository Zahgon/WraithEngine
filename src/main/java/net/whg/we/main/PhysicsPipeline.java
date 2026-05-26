package net.whg.we.main;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * The physics pipeline action is an action in charge of triggering physics
 * updates each frame based on the physics framerate.
 */
public class PhysicsPipeline implements IPipelineAction {

    private final List<IFixedUpdatable> objects = new CopyOnWriteArrayList<>();

    private final Timer timer;

    private final float framerate;

    private long physicsFrame;

    /**
     * Creates a new Physics pipeline action.
     *
     * @param timer
     *     - The timer to being this action to.
     * @param framerate
     *     - The number of physics frames per second.
     */
    public PhysicsPipeline(Timer timer, float framerate) {
        if (framerate < 0f)
            throw new IllegalArgumentException("Physics framerate cannot be negative!");
        this.timer = timer;
        this.framerate = framerate;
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

    /**
     * Gets the number of physics frames per second.
     *
     * @return The number of physics frames which should be run each second.
     */
    public float getFramerate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
