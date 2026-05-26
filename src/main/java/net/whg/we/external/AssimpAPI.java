package net.whg.we.external;

import java.io.File;
import java.nio.IntBuffer;
import org.lwjgl.assimp.AIFace;
import org.lwjgl.assimp.AIMesh;
import org.lwjgl.assimp.AIPropertyStore;
import org.lwjgl.assimp.AIScene;
import org.lwjgl.assimp.AIVector3D;
import org.lwjgl.assimp.Assimp;
import net.whg.we.resource.assimp.IAssimp;
import net.whg.we.resource.assimp.IAssimpMesh;
import net.whg.we.resource.assimp.IAssimpScene;

/**
 * An implementation of the Assimp loading API.
 */
public class AssimpAPI implements IAssimp {

    @Override
    public IAssimpScene loadScene(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents a scene which was loaded by assimp.
     */
    public class AssimpScene implements IAssimpScene {

        private final AIScene scene;

        private boolean disposed;

        private AssimpScene(AIScene scene) {
            this.scene = scene;
        }

        @Override
        public int countMeshes() {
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
        public IAssimpMesh getMesh(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a mesh which was loaded by Assimp.
     */
    public class AssimpMesh implements IAssimpMesh {

        private final AIMesh mesh;

        private AssimpMesh(AIMesh mesh) {
            this.mesh = mesh;
        }

        @Override
        public int countBones() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int countVertices() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int countTriangles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int countUVLayers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getVertexPosition(float[] data, int pos, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getVertexNormal(float[] data, int pos, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getVertexTangent(float[] data, int pos, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getVertexBitangent(float[] data, int pos, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getVertexUV(float[] data, int pos, int index, int uvLayer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getTriangle(short[] data, int pos, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
