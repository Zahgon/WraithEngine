package net.whg.we.main;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.whg.we.util.IDisposable;

/**
 * A game object is a single entity which exists within the game. A game object
 * is comprised of a set of components which are used to define the object's
 * properties and behavior.
 */
public final class GameObject implements IDisposable {

    private static final String OBJECT_DISPOSED = "Object already disposed!";

    private final List<AbstractBehavior> behaviors = new CopyOnWriteArrayList<>();

    private final Transform3D transform = new Transform3D();

    private final UUID uuid;

    private String name = "New GameObject";

    private boolean markedForRemoval;

    private boolean disposed;

    private Scene scene;

    /**
     * Creates a new empty game object with a randomized UUID.
     */
    public GameObject() {
        uuid = UUID.randomUUID();
    }

    /**
     * Gets the UUID of this game object.
     *
     * @return The UUID.
     */
    public UUID getUUID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the name of this game object. This is used primarily for reference
     * purposes.
     *
     * @param name
     *     - The new name to assign to this game object.
     * @throws IllegalArgumentException
     *     If the name parameter is null.
     */
    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the name of this game object.
     *
     * @return The name.
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a new behavior to this game object. This method does nothing if the
     * behavior is null or is already attached to this game object.
     *
     * @param behavior
     *     - The behavior to add.
     */
    public void addBehavior(AbstractBehavior behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a behavior from this game object. This method does nothing if the
     * behavior is null or is not attached to this game object.
     *
     * @param behavior
     *     - The behavior to remove.
     */
    public void removeBehavior(AbstractBehavior behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets and returns the behavior of the given type attached to this game object.
     * Subclasses of the given type are also considered as well. If multiple
     * matching behaviors are present, only the first instance is returned.
     *
     * @param <T>
     *     - The class type of behavior to retrieve. Used for casting the behavior
     *     when returning.
     * @param behaviorType
     *     - The type of behavior to get.
     * @return The behavior with the given superclass, or null if no matching
     *     behavior is found.
     */
    @SuppressWarnings("unchecked")
    public <T> T getBehavior(Class<? extends T> behaviorType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a list of all behaviors on this game object.
     *
     * @return A new list containing all behaviors on this game object.
     */
    public List<AbstractBehavior> getBehaviors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a list of all behaviors attached to this game object of the given class
     * type. All subclasses of the given type are returned as well.
     *
     * @param <T>
     *     - The class type of behavior to retrieve. Used for casting the behavior
     *     when returning.
     * @param behaviorType
     *     - The type of behaviors to get.
     * @return A list of behaviors with the given superclass.
     */
    @SuppressWarnings("unchecked")
    public <T> List<T> getBehaviors(Class<? extends T> behaviorType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Marks this game object for removal.
     * <p>
     * When a game object is marked for removal, it is removed from the scene, along
     * with all child game objects, at the end of the frame.
     */
    public void markForRemoval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this game object is marked for removal.
     * <p>
     * When a game object is marked for removal, it is removed from the scene, along
     * with all child game objects, at the end of the frame.
     *
     * @return True if this game object will be removed at the end of the frame.
     *     False otherwise.
     */
    public boolean isMarkedForRemoval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the number of behaviors attached to this game object.
     *
     * @return The number of behaviors.
     */
    public int getBehaviorCount() {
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
     * Gets the scene this object currently exists within.
     *
     * @return The scene this object is in, or null if this object is not in a
     *     scene.
     */
    public Scene getScene() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the scene this object is in.
     *
     * @param scene
     *     - The new scene this object is in.
     */
    void setScene(Scene scene) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the transformation object used by this game object.
     *
     * @return This object's transformation.
     */
    public Transform3D getTransform() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
