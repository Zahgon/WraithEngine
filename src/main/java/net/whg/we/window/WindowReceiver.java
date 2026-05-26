package net.whg.we.window;

import net.whg.we.util.IDisposable;

/**
 * A simple handler for allowing a window receiver to connect to a window
 * seamlessly and listen for all window events as they occur.
 */
public abstract class WindowReceiver implements IDisposable {

    private IWindow window;

    private IWindowListener listener;

    private boolean disposed = true;

    /**
     * Marks this receiver to listen to the given window. If this object is
     * currently disposed, it will be reset. If it is already listening to another
     * window, it will be removed from that window.
     *
     * @param window
     *     - The window to listen to.
     * @param listener
     *     - The listener for accepting events.
     */
    protected void listenTo(IWindow window, IWindowListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDisposed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
