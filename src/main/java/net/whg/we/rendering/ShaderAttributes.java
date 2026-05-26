package net.whg.we.rendering;

import java.util.Arrays;

/**
 * Represents a specification of how vertices are formatted, as well as which
 * attributes the information represents, in order to be sent to the shader.
 *
 * @author TheDudeFromCI
 */
public class ShaderAttributes {

    private static void indexOutOfBounds(int size, int index) {
        throw new ArrayIndexOutOfBoundsException(String.format("Index out of bounds! Size: %d, Actual: %d", size, index));
    }

    /**
     * A simple utility method for calculating the name of an attribute in which
     * multiple attributes of the same type are required. Such as: uv, uv2, uv3,
     * etc.
     * <p>
     * Additional attributes, after the first, can also be created by using the
     * format <code>attribute + id</code>, where id is the index of the uv coords.
     *
     * @param attribute
     *     - The attribute name.
     * @param index
     *     - The index of the attribute.
     * @return The new attribute name for the given index.
     */
    public static String getIndexedAttribute(String attribute, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The position attribute.
     */
    public static final String ATTRIB_POSITION = "pos";

    /**
     * The normal attribute.
     */
    public static final String ATTRIB_NORMAL = "normal";

    /**
     * The uv attribute.
     */
    public static final String ATTRIB_UV = "uv";

    /**
     * The color attribute.
     */
    public static final String ATTRIB_COLOR = "color";

    /**
     * The bone indices attribute. Used for pointing to the bones used on the
     * vertex.
     */
    public static final String ATTRIB_BONE_INDICES = "bone_indices";

    /**
     * The bone weights attribute. Used for pointing to the bone weights for each
     * corresponding bone.
     */
    public static final String ATTRIB_BONE_WEIGHTS = "bone_weights";

    /**
     * The tangent attribute.
     */
    public static final String ATTRIB_TANGENT = "tangent";

    /**
     * The bitantent attribute.
     */
    public static final String ATTRIB_BITANGENT = "bitangent";

    private String[] attribNames;

    private int[] attribSizes;

    private int count;

    private int vertexSize;

    /**
     * Creates a new, empty, shader attrbutes object. This uses the initial internal
     * buffer size of 4. Buffers are resized as needed.
     */
    public ShaderAttributes() {
        this(4);
    }

    /**
     * Creates a new, empty, shader attrbutes object.
     *
     * @param bufferSize
     *     - The initial size of the internal arrays. This is automatically resized
     *     as needed.
     */
    public ShaderAttributes(int bufferSize) {
        attribNames = new String[bufferSize];
        attribSizes = new int[bufferSize];
    }

    /**
     * Gets the number of attributes that have been specified.
     *
     * @return The number of attributes.
     */
    public int getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the current size of each vertex, in floats, based on the current
     * attribute sizes.
     *
     * @return The size of each vertex.
     */
    public int getVertexSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the name of the attribute at the given index.
     *
     * @param index
     *     - The index of the attribute.
     * @return The name of the attribute.
     */
    public String getAttributeName(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the size of the attribute at the given index.
     *
     * @param index
     *     - The index of the attribute.
     * @return The size of the attribute.
     */
    public int getAttributeSize(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Appends a new attribute to the end of the attribute list. If the internal
     * arraylist does not have the capacity to hold a new attribute, the buffer is
     * increased by 4 slots.
     *
     * @param name
     *     - The name of the new attribute.
     * @param size
     *     - The size of the new attribute. This must be a value between 1 and 4,
     *     inclusive.
     */
    public void addAttribute(String name, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes the attribute at the given index. All attribute after this are moved
     * down.
     *
     * @param index
     *     - The index of the attribute to remove.
     */
    public void removeAttribute(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the size of each vertex in bytes.
     *
     * @return The size of each vertice in bytes.
     * @see ShaderAttributes#getVertexSize()
     */
    public int getVertexByteSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A shorthand method for writing<br>
     * <code>getAttributeSize(indexOf(attrib))</code><br>
     * with error checking in case the attribute is not found.
     *
     * @param attrib
     *     - The name of the attribute.
     * @return The size of the attribute, or -1 if the attribute could not be found.
     */
    public int getSizeOf(String attrib) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the index of the attribute with the given name. Preforms a search and
     * returns the index of the first attribute found with a matching name.
     *
     * @param attrib
     *     - The name of the attribute.
     * @return The index of the attribute, or -1 if the attribute could not be
     *     found.
     */
    public int indexOf(String attrib) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A shorthand method for writing<br>
     * <code>getPositionInVertex(indexOf(attrib))</code><br>
     * with error checking in case the attribute is not found.
     *
     * @param attribute
     *     - The name of the attribute.
     * @return The position within the vertex of this attribute, or -1 if the
     *     attribute could not be found.
     */
    public int getPositionInVertex(String attribute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the starting position of this attribute within the vertex, based on the
     * sizes of all previous attributes.
     *
     * @param index
     *     - The index of the attribute.
     * @return The position within the vertex of this attribute.
     */
    public int getPositionInVertex(int index) {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
