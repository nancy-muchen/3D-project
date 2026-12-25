package objects3D;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.opengl.Texture;

import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL11.*;

public class CubeRoom {
    int scale=20;

    private Texture frontTexture, backTexture, leftTexture, rightTexture, topTexture, bottomTexture;

    public CubeRoom(Texture front, Texture back, Texture left, Texture right, Texture top, Texture bottom) {
        this.frontTexture = front;
        this.backTexture = back;
        this.leftTexture = left;
        this.rightTexture = right;
        this.topTexture = top;
        this.bottomTexture = bottom;
    }

    public void render() {
        // 设置光源的位置为房间内部
        FloatBuffer lightPos = BufferUtils.createFloatBuffer(4);
        lightPos.put(new float[]{0.0f, 500.0f, 0.0f, 1.0f}).flip();  // 设置光源位置
        glLight(GL_LIGHT0, GL_POSITION, lightPos);

        // Enable 2D textures
        GL11.glEnable(GL11.GL_TEXTURE_2D);

        // Draw the front face of the cube
        drawFrontFace(frontTexture);
        drawBackFace(backTexture);
        drawLeftFace(leftTexture);
        drawRightFace(rightTexture);
        drawTopFace(topTexture);
        drawBottomFace(bottomTexture);
        // Disable textures
        GL11.glDisable(GL11.GL_TEXTURE_2D);
    }

    private void drawFrontFace(Texture texture) {
        // Bind texture for the face
        texture.bind();
        // Begin drawing the face with a quadrilateral
        GL11.glBegin(GL11.GL_QUADS);
        glNormal3f(0.0f, 0.0f, 1.0f); // Normal vector for front face
        // Define the vertices and texture coordinates for the face
        glTexCoord2f(0.0f, 0.0f); glVertex3f(-1.0f*scale, -1.0f*scale, 1.0f*scale); // Bottom-left
        glTexCoord2f(1.0f, 0.0f); glVertex3f(1.0f*scale, -1.0f*scale, 1.0f*scale); // Bottom-right
        glTexCoord2f(1.0f, 1.0f); glVertex3f(1.0f*scale, 1.0f*scale, 1.0f*scale); // Top-right
        glTexCoord2f(0.0f, 1.0f); glVertex3f(-1.0f*scale, 1.0f*scale, 1.0f*scale); // Top-left

        GL11.glEnd();
    }
    private void drawBackFace(Texture texture) {
        // Bind texture for the face
        texture.bind();

        // Begin drawing the face with a quadrilateral
        GL11.glBegin(GL11.GL_QUADS);
        glNormal3f(0.0f, 0.0f, -1.0f); // Normal vector for back face
        glTexCoord2f(0.0f, 0.0f); glVertex3f(-1.0f*scale, -1.0f*scale, -1.0f*scale); // Bottom-left
        glTexCoord2f(1.0f, 0.0f); glVertex3f(-1.0f*scale, 1.0f*scale, -1.0f*scale); // Top-left
        glTexCoord2f(1.0f, 1.0f); glVertex3f(1.0f*scale, 1.0f*scale, -1.0f*scale); // Top-right
        glTexCoord2f(0.0f, 1.0f); glVertex3f(1.0f*scale, -1.0f*scale, -1.0f*scale); // Bottom-right

        GL11.glEnd();
    }

    private void drawLeftFace(Texture texture) {
        // Bind texture for the face
        texture.bind();

        // Begin drawing the face with a quadrilateral
        GL11.glBegin(GL11.GL_QUADS);
        glNormal3f(-1.0f, 0.0f, 0.0f); // Normal vector for left face
        glTexCoord2f(0.0f, 0.0f); glVertex3f(-1.0f*scale, -1.0f*scale, -1.0f*scale); // Bottom-front
        glTexCoord2f(1.0f, 0.0f); glVertex3f(-1.0f*scale, -1.0f*scale, 1.0f*scale); // Bottom-back
        glTexCoord2f(1.0f, 1.0f); glVertex3f(-1.0f*scale, 1.0f*scale, 1.0f*scale); // Top-back
        glTexCoord2f(0.0f, 1.0f); glVertex3f(-1.0f*scale, 1.0f*scale, -1.0f*scale); // Top-front
        GL11.glEnd();
    }
    private void drawRightFace(Texture texture) {
        // Bind texture for the face
        texture.bind();

        // Begin drawing the face with a quadrilateral
        GL11.glBegin(GL11.GL_QUADS);
        glNormal3f(1.0f, 0.0f, 0.0f); // Normal vector for right face
        glTexCoord2f(0.0f, 0.0f); glVertex3f(1.0f*scale, -1.0f*scale, -1.0f*scale); // Bottom-front
        glTexCoord2f(1.0f, 0.0f); glVertex3f(1.0f*scale, 1.0f*scale, -1.0f*scale); // Top-front
        glTexCoord2f(1.0f, 1.0f); glVertex3f(1.0f*scale, 1.0f*scale, 1.0f*scale); // Top-back
        glTexCoord2f(0.0f, 1.0f); glVertex3f(1.0f*scale, -1.0f*scale, 1.0f*scale); // Bottom-back
        GL11.glEnd();
    }
    private void drawTopFace(Texture texture) {
        // Bind texture for the face
        texture.bind();

        // Begin drawing the face with a quadrilateral
        GL11.glBegin(GL11.GL_QUADS);
        glNormal3f(0.0f, 1.0f, 0.0f); // Normal vector for top face
        glTexCoord2f(0.0f, 0.0f); glVertex3f(-1.0f*scale, 1.0f*scale, -1.0f*scale); // Back-left
        glTexCoord2f(1.0f, 0.0f); glVertex3f(1.0f*scale, 1.0f*scale, -1.0f*scale); // Back-right
        glTexCoord2f(1.0f, 1.0f); glVertex3f(1.0f*scale, 1.0f*scale, 1.0f*scale); // Front-right
        glTexCoord2f(0.0f, 1.0f); glVertex3f(-1.0f*scale, 1.0f*scale, 1.0f*scale); // Front-left
        GL11.glEnd();
    }

    private void drawBottomFace(Texture texture) {
        // Bind texture for the face
        texture.bind();

        // Begin drawing the face with a quadrilateral
        GL11.glBegin(GL11.GL_QUADS);
        glNormal3f(0.0f, -1.0f, 0.0f); // Normal vector for bottom face
        glTexCoord2f(0.0f, 0.0f); glVertex3f(-1.0f*scale, -1.0f*scale, -1.0f*scale); // Back-left
        glTexCoord2f(1.0f, 0.0f); glVertex3f(-1.0f*scale, -1.0f*scale, 1.0f*scale); // Front-left
        glTexCoord2f(1.0f, 1.0f); glVertex3f(1.0f*scale, -1.0f*scale, 1.0f*scale); // Front-right
        glTexCoord2f(0.0f, 1.0f); glVertex3f(1.0f*scale, -1.0f*scale, -1.0f*scale); // Back-right
        GL11.glEnd();
    }
}