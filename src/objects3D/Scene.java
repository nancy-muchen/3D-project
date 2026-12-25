package objects3D;


import org.newdawn.slick.opengl.Texture;

import static org.lwjgl.opengl.GL11.*;

public class Scene {
    // Draw a large screen (to display product)
    public static void drawLargeScreen(Texture productTexture) {
        // Create a rectangle to represent the screen
        glPushMatrix();
        {
            glTranslatef(-5.0f, 4.0f, -10.0f);  // Position the screen at an appropriate location
            glRotatef(-90, 0.0f, 0.0f, 1.0f);  // Rotate the screen to face the viewer
            // Set the size and material properties for the large screen
            glScalef(3.0f, 2.0f, 0.1f);  // Make the screen bigger to display the product

            // Enable texture mapping and bind the product image texture
            glEnable(GL_TEXTURE_2D);
            productTexture.bind();

            // Create a textured cube (representing the large screen)
            TexCube largeScreen = new TexCube();
            largeScreen.drawTexCube(productTexture);  // Draw the large screen with the product texture

            glDisable(GL_TEXTURE_2D);  // Disable texture mapping after use
        }
        glPopMatrix();
    }

    // 绘制小屏幕（展示价格）
    public static void drawSmallScreen(Texture texture) {
        // Create a rectangle to represent the small screen
        glPushMatrix();
        {
            glTranslatef(5.0f, 4.0f, -10.0f);  // Position the small screen
            glRotatef(-90, 0.0f, 0.0f, 1.0f);  // Rotate the small screen to face the viewer
            // Set the size for the small screen
            glScalef(2.0f, 2.0f, 0.1f);  // Make the small screen smaller

            // Draw the frame of the small screen
            glEnable(GL_TEXTURE_2D);
            texture.bind();  // Bind the texture for the price
            TexCube cube = new TexCube();
            cube.drawTexCube(texture);  // Draw the frame of the small screen

            // Draw the rectangular screen, applying the texture on it
            glBegin(GL_QUADS);
            {
                // Define the texture coordinates and vertices for the rectangle
                glTexCoord2f(0.0f, 0.0f); glVertex3f(-1.0f, -1.0f, 0.0f);  // Bottom-left corner
                glTexCoord2f(1.0f, 0.0f); glVertex3f(1.0f, -1.0f, 0.0f);   // Bottom-right corner
                glTexCoord2f(1.0f, 1.0f); glVertex3f(1.0f, 1.0f, 0.0f);    // Top-right corner
                glTexCoord2f(0.0f, 1.0f); glVertex3f(-1.0f, 1.0f, 0.0f);   // Top-left corner
            }
            glEnd();

            // Disable texture mapping after use
            glDisable(GL_TEXTURE_2D);
        }
        glPopMatrix();
    }




}
