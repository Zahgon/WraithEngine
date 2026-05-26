package net.whg.we.rendering.opengl;

import net.whg.we.rendering.CullingMode;
import net.whg.we.rendering.IMesh;
import net.whg.we.rendering.IRenderingEngine;
import net.whg.we.rendering.IScreenClearHandler;
import net.whg.we.rendering.IShader;
import net.whg.we.rendering.ITexture;
import net.whg.we.rendering.Color;

/**
 * This is the basic OpenGL implementation of the rendering engine. It uses
 * OpenGL 3.3, and renders on the main thread.
 */
public class OpenGLRenderingEngine implements IRenderingEngine {

    private final IOpenGL opengl;

    private final BindStates bindStates;

    private final IScreenClearHandler screenClearHandler;

    private boolean depthTesting = true;

    private CullingMode cullingMode = CullingMode.BACK_FACING;

    private boolean disposed;

    public OpenGLRenderingEngine(IOpenGL opengl) {
        this.opengl = opengl;
        bindStates = new BindStates(opengl);
        screenClearHandler = new GLScreenClear(opengl);
    }

    @Override
    public void init() {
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

    @Override
    public IScreenClearHandler getScreenClearHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IMesh createMesh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IShader createShader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDepthTesting(boolean depthTesting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCullingMode(CullingMode cullingMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ITexture createTexture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
