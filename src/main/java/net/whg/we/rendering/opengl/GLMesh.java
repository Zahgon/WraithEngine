package net.whg.we.rendering.opengl;

import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import org.lwjgl.BufferUtils;
import net.whg.we.rendering.IMesh;
import net.whg.we.rendering.ShaderAttributes;
import net.whg.we.rendering.VertexData;

public class GLMesh implements IMesh {

    private final IOpenGL opengl;

    private final BindStates bindStates;

    private int vboId;

    private int vaoId;

    private int indexId;

    private int indexCount;

    private boolean disposed;

    private boolean created;

    /**
     * Creates a new OpenGL mesh object.
     *
     * @param bindStates
     *     - The container for binding GPU states.
     * @param opengl
     *     - The OpenGL instance.
     */
    GLMesh(BindStates bindStates, IOpenGL opengl) {
        this.bindStates = bindStates;
        this.opengl = opengl;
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
    public void render() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(VertexData vertexData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
