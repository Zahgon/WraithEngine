package net.whg.we.main;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CullGameObjectsPipeline implements IPipelineAction {

    private final List<GameObject> gameObjects = new CopyOnWriteArrayList<>();

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void enableGameObject(GameObject gameObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void disableGameObject(GameObject gameObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
