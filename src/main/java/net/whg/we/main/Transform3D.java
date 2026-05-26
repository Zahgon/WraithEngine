package net.whg.we.main;

import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * Represents a standard tranformation object in 3D space. It is used to allow
 * simple transformations, (position, rotation, and scale) to be used and
 * calculated as needed into a transformation matrix.
 */
public class Transform3D {

    private Transform3D parent;

    private Vector3f position = new Vector3f();

    private Quaternionf rotation = new Quaternionf();

    private Vector3f size = new Vector3f(1f, 1f, 1f);

    private Matrix4f matrixBuffer = new Matrix4f();

    /**
     * Gets the position of this transform in 3D space.
     *
     * @return The position vector for this transform.
     */
    public Vector3f getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the position of this transform based on the values given by the input.
     *
     * @param position
     *     - The position vector to copy the values from.
     */
    public void setPosition(Vector3f position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the position of this transform based on the values given by the input.
     *
     * @param x
     *     - The x position.
     * @param y
     *     - The y position.
     * @param z
     *     - The z position.
     */
    public void setPosition(float x, float y, float z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the size/scaling vector for this transform.
     *
     * @return The size vector for this transform.
     */
    public Vector3f getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the size of this transform based on the values given by the inout.
     *
     * @param size
     *     - The size vector to copt the values from.
     */
    public void setSize(Vector3f size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the size of this transform based on the values given by the inout.
     *
     * @param size
     *     - The uniform scaling value.
     */
    public void setSize(float size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the size of this transform based on the values given by the inout.
     *
     * @param x
     *     - The x scale.
     * @param y
     *     - The y scale.
     * @param z
     *     - The z scale.
     */
    public void setSize(float x, float y, float z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the current rotation of this transform.
     *
     * @return The rotation of this transform.
     */
    public Quaternionf getRotation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the rotation of this transform.
     *
     * @param rot
     *     - The quaternion to copy the rotation from.
     */
    public void setRotation(Quaternionf rot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the local matrix for this transform, and stores it in the output
     * matrix parameter.
     *
     * @param out
     *     - The matrix to store the output into.
     */
    public void getLocalMatrix(Matrix4f out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the full matrix for this transform and stores it in the output
     * matrix parameter. A full transform is considered:
     * <p>
     * <code>out = parent * local</code>
     * <p>
     * for the given transforms. If this transform does not have a parent, then this
     * method returns the local transformation matrix.
     *
     * @param out
     *     - The matrix to store the output into.
     */
    public void getFullMatrix(Matrix4f out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the parent transformation for this object. When calculating the
     * transformation matrix, this object's transformation is influenced by the
     * parent's transformation.
     *
     * @return The parent transformation object, or null if this transformation has
     *     no parent.
     */
    public Transform3D getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assigned a new parent transformation for this object.
     *
     * @param parent
     *     - The new parent transformation object, or null to remove this
     *     transformation's parent.
     */
    public void setParent(Transform3D parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
