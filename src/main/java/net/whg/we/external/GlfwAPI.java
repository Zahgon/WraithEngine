package net.whg.we.external;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryUtil.*;
import java.io.PrintStream;
import java.util.List;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWVidMode;
import net.whg.we.window.IWindow;
import net.whg.we.window.IWindowListener;
import net.whg.we.window.glfw.GLFWException;
import net.whg.we.window.glfw.IGlfw;

/**
 * This class acts as the bridge between GLFW and WraithEngine.
 */
public final class GlfwAPI implements IGlfw {

    @Override
    public void terminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroyWindow(long windowId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setErrorCallback(PrintStream printStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWindowHints(boolean resizable, int openGlMajor, int openGlMinor, int samples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long createWindow(int width, int height, String title, boolean fullscreen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] getScreenSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWindowPosition(long windowId, int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setContextThread(long windowId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVSync(int swapRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void showWindow(long windowId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWindowSize(long windowId, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWindowTitle(long windowId, String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWindowResizable(long windowId, boolean resizable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void swapBuffers(long windowId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void pollEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean shouldWindowClose(long windowId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addMousePosListener(IWindow window, List<IWindowListener> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addMouseButtonListener(IWindow window, List<IWindowListener> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addMouseWheelListener(IWindow window, List<IWindowListener> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addKeyListener(IWindow window, List<IWindowListener> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addWindowResizeListener(IWindow window, List<IWindowListener> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
