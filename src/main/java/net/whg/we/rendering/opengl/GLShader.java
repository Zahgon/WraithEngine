package net.whg.we.rendering.opengl;

import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.whg.we.rendering.IShader;
import net.whg.we.rendering.RawShaderCode;
import net.whg.we.rendering.ShaderAttributes;

public class GLShader implements IShader {

    private static final String SHADER_DISPOSED = "Shader already disposed!";

    private static final Logger logger = LoggerFactory.getLogger(GLShader.class);

    private final Map<String, Integer> uniforms = new HashMap<>();

    private final IOpenGL opengl;

    private final BindStates bindStates;

    private int shaderId;

    private boolean disposed;

    private boolean created;

    /**
     * Creates a new OpenGL shader object.
     *
     * @param bindStates
     *     - The container for binding GPU states.
     * @param opengl
     *     - The OpenGL instance.
     */
    GLShader(BindStates bindStates, IOpenGL opengl) {
        this.bindStates = bindStates;
        this.opengl = opengl;
    }

    @Override
    public void bind() {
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

    /**
     * Destroys the current shader object from the GPU.
     */
    private void destroyShader() {
        if (!created)
            return;
        if (bindStates.getBoundShader() == shaderId)
            bindStates.bindShader(0);
        opengl.deleteShaderProgram(shaderId);
    }

    @Override
    public void update(RawShaderCode shaderCode, ShaderAttributes shaderAttributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to bind the shader attributes object to the shader before linking the
     * program. Does nothing if the given shader attributes are null.
     *
     * @param shaderAttributes
     *     - The shader attribute layout to assign to the shader program.
     */
    private void bindShaderAttributes(ShaderAttributes shaderAttributes) {
        if (shaderAttributes == null)
            return;
        int attribCount = shaderAttributes.getCount();
        for (int i = 0; i < attribCount; i++) opengl.bindAttributeLocation(shaderId, shaderAttributes.getAttributeName(i), i);
        logger.debug("Assigned Shader Attributes: {}", shaderAttributes);
    }

    /**
     * Gets the location of a uniform.
     *
     * @param uniform
     *     - The name of the uniform.
     * @return The location of the uniform. verify(opengl).bindAttributeLocation(1,
     *     "pos", 0);
     */
    private int getUniform(String uniform) {
        if (uniforms.containsKey(uniform))
            return uniforms.get(uniform);
        int loc = opengl.getUniformLocation(shaderId, uniform);
        uniforms.put(uniform, loc);
        return loc;
    }

    @Override
    public void setUniformMat4(String uniform, FloatBuffer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUniformInt(String uniform, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
