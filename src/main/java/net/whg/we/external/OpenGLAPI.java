package net.whg.we.external;

import static org.lwjgl.opengl.GL30.*;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GLUtil;
import net.whg.we.rendering.CullingMode;
import net.whg.we.rendering.opengl.GLException;
import net.whg.we.rendering.opengl.IOpenGL;
import net.whg.we.util.OutputStreamWrapper;
import net.whg.we.util.OutputStreamWrapper.LogLevel;

/**
 * The implementation of the OpenGL api.
 */
public class OpenGLAPI implements IOpenGL {

    private boolean debugMode;

    /**
     * Creates a new OpenGL API bridge instance.
     */
    public OpenGLAPI() {
        this(false);
    }

    /**
     * Creates a new OpenGL API bridge instance.
     *
     * @param debugMode
     *     - Whether or not to enable debug mode. Provides useful debugging
     *     messages, but may be slower.
     */
    public OpenGLAPI(boolean debugMode) {
        this.debugMode = debugMode;
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDepthTesting(boolean depthTesting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCullingMode(CullingMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClearColor(float r, float g, float b, float a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearScreen(boolean color, boolean depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int compileShader(String code, int type) {
        int id = glCreateShader(type);
        glShaderSource(id, code);
        glCompileShader(id);
        if (glGetShaderi(id, GL_COMPILE_STATUS) != GL_TRUE) {
            String logMessage = glGetShaderInfoLog(id);
            throw new GLException("Failed to compiled vertex shader! '" + logMessage + "'");
        }
        return id;
    }

    @Override
    public int createVertexShader(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int createFragementShader(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int createShaderProgram() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteShaderProgram(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void attachShaderProgram(int shaderId, int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void linkShader(int shaderId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteShader(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getUniformLocation(int shaderId, String uniform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUniformMat4(int location, FloatBuffer mat4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindShader(int shaderId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteBuffer(int bufferId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteVertexArray(int vaoId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindVertexArray(int vaoId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindBuffer(boolean elementBuffer, int bufferId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void drawElements(int indexCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void uploadBufferData(FloatBuffer data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void uploadBufferData(ShortBuffer data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int generateBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int generateVertexArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVertexAttributePointer(int index, int size, int stride, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindTextureSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindTexture(int textureId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int generateTexture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteTexture(int textureId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTexture2DClampWrapMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTexture2DRepeatWrapMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void uploadTexture2DDataRGBA8(ByteBuffer pixels, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void generateTexture2DMipmaps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTexture2DNearestInterpolation(boolean mipmaps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTexture2DBilinearInterpolation(boolean mipmaps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTexture2DTrilinearpolation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTexture2DNearestSmoothedInterpolation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUniformInt(int location, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindAttributeLocation(int shaderId, String attribute, int location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
