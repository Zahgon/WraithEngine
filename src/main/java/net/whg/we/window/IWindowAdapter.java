package net.whg.we.window;

public abstract class IWindowAdapter implements IWindowListener {

    @Override
    public void onKeyPressed(IWindow window, int keyCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onKeyReleased(IWindow window, int keyCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMouseMove(IWindow window, float newX, float newY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMousePressed(IWindow window, int mouseButton) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMouseReleased(IWindow window, int mouseButton) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMouseWheel(IWindow window, float scrollX, float scrollY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onWindowDestroyed(IWindow window) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onWindowRequestClose(IWindow window) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onWindowResized(IWindow window, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onWindowUpdated(IWindow window) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
