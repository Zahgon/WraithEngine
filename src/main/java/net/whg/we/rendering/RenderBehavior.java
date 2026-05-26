package net.whg.we.rendering;

import org.joml.Matrix4f;
import net.whg.we.main.AbstractBehavior;

/**
 * This behavior is used as a method for rendering a mesh to the scene. When
 * attached to a game object, this behavior ties into the scene renderer the
 * game object is currently sitting in and allows for the game object to have a
 * renderable mesh attached to it.
 */
public class RenderBehavior extends AbstractBehavior {

    private final Matrix4f bufferMatrix = new Matrix4f();

    private IMesh mesh;

    private Material material;

    /**
     * Sets the mesh to be rendered.
     *
     * @param mesh
     *     - The mesh.
     */
    public void setMesh(IMesh mesh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the mesh this render behavior is rendering.
     *
     * @return The mesh.
     */
    public IMesh getMesh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the material used to render the mesh with.
     *
     * @param material
     *     - The material.
     */
    public void setMaterial(Material material) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the material used to render the mesh with.
     *
     * @return The material.
     */
    public Material getMaterial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the mesh the material, and the game object have all been assigned.
     *
     * @return True if all components have been assigned. False otherwise.
     */
    private boolean canRender() {
        return getGameObject() != null && mesh != null && material != null;
    }

    /**
     * Calls for this object to be rendered. This will bind the currently assigned
     * material and trigger a draw call for the mesh. This method does nothing if
     * this behavior has not yet been initialized, or if the mesh or material have
     * not yet been assigned.
     *
     * @throws IllegalStateException
     *     If this behavior was already disposed.
     */
    void render(Camera camera) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onDispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
