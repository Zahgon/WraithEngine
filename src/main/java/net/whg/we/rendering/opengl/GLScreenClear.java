package net.whg.we.rendering.opengl;

import net.whg.we.rendering.IScreenClearHandler;
import net.whg.we.rendering.Color;

public class GLScreenClear implements IScreenClearHandler {

    private final IOpenGL opengl;

    private Color clearColor;

    private boolean clearDepth;

    /**
     * Creates a new GLScreenClear object.
     *
     * @param opengl
     *     - The OpenGL instance to send screen clear requests to.
     */
    GLScreenClear(IOpenGL opengl) {
        this.opengl = opengl;
    }

    @Override
    public void clearScreen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClearColor(Color clearColor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClearDepth(boolean clearDepth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Color getClearColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getClearDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
