package net.whg.we.window;

/**
 * A window settings object is a data container object for storing a set of
 * properties about a window which should be used to create a window or modify
 * an existing window. The window settings object contains a set of properties
 * which are common among windows handlers.
 */
public class WindowSettings {

    private String title = "Untitled";

    private int width = 800;

    private int height = 600;

    private boolean fullscreen = false;

    private boolean vsync = false;

    private boolean resizable = false;

    private int samples = 1;

    /**
     * Creates a new window settings object with the default window properties
     * assigned. Default Values:
     * <ul>
     * <li>Title: "Untitled"</li>
     * <li>Width: 800</li>
     * <li>Height: 600</li>
     * <li>Fullscreen: false</li>
     * <li>VSync: false</li>
     * <li>Resizable: false</li>
     * <li>Samples-Per-Pixel: 1</li>
     * </ul>
     */
    public WindowSettings() {
    }

    /**
     * Creates a new window settings container with the properties copied from
     * another object. Useful for cloning a window settings object.
     *
     * @param toClone
     *     - The object to uuse the properties from.
     */
    public WindowSettings(WindowSettings toClone) {
        set(toClone);
    }

    /**
     * Gets the title property of this window settings container.
     *
     * @return The title.
     */
    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the title property of this window settings container.
     * <p>
     * The default value is "Untitled".
     *
     * @param title
     *     - The new title.
     * @throws IllegalArgumentException
     *     If the title is null.
     */
    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the width property of this window settings container.
     *
     * @return The widith.
     */
    public int getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the width property of this window settings container.
     * <p>
     * The default value is 800.
     *
     * @param width
     *     - The new width.
     * @throws IllegalArgumentException
     *     If the width is less than 1 pixel.
     */
    public void setWidth(int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the height property of this window settings container.
     *
     * @return The height.
     */
    public int getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the height property of this window settings container.
     * <p>
     * The default value is 600.
     *
     * @param height
     *     - The new height.
     * @throws IllegalArgumentException
     *     If the height is less than 1 pixel.
     */
    public void setHeight(int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the fullscreen property of this window settings container.
     *
     * @return Whether or not the window is fullscreen.
     */
    public boolean isFullscreen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the fullscreen property of this window settings container.
     * <p>
     * The default value is false.
     *
     * @param fullscreen
     *     - Whether or not the window is fullscreen.
     */
    public void setFullscreen(boolean fullscreen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the vSync property of this window settings container.
     *
     * @return Whether or not the window has vSync enabled.
     */
    public boolean isVsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the vSync property of this window settings container.
     * <p>
     * The default value is false.
     *
     * @param vsync
     *     - Whether or not the window has vSync enabled.
     */
    public void setVsync(boolean vsync) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the samples-per-pixel property of this window settings container.
     *
     * @return The number of samples to use per pixel when rendering.
     */
    public int getSamples() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the samples-per-pixel property of this window settings container.
     * <p>
     * The default value is 1.
     *
     * @param samples
     *     - The number of samples to use per pixel when rendering.
     * @throws IllegalArgumentException
     *     If the sample count is less than 1 or greater than 32.
     */
    public void setSamples(int samples) {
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
     * Gets the resizable property of this window settings container.
     *
     * @return Whether or not the window is resizable.
     */
    public boolean isResizable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the resizable property of this window settings container.
     * <p>
     * The default value is false.
     *
     * @param resizable
     *     - Whether or not the window can be resized.
     */
    public void setResizable(boolean resizable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the current aspect ratio of this window.
     *
     * @return The aspect ratio.
     */
    public float getAspectRatio() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the properties of this window settings container to match that of
     * another window settings container object.
     *
     * @param settings
     *     - The object to copy the settings from.
     */
    public void set(WindowSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the width and the height of this window.
     *
     * @param width
     *     - The new width.
     * @param height
     *     - The new height.
     * @see WindowSettings#setWidth(int)
     * @see WindowSettings#setHeight(int)
     */
    public void setSize(int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
