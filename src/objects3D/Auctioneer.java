package objects3D;

import GraphicsObjects.Utils;
import org.newdawn.slick.Color;
import org.newdawn.slick.opengl.Texture;

import static org.lwjgl.opengl.GL11.*;

public class Auctioneer {

    // basic colours
    static float black[] = { 0.0f, 0.0f, 0.0f, 1.0f };
    static float white[] = { 1.0f, 1.0f, 1.0f, 1.0f };
    static float orange[] = { 1.0f, 0.5f, 0.0f, 1.0f, 1.0f };
    static float pink[] = { 1.0f, 0.6f, 0.6f, 1.0f, 1.0f };
    static float skinColor[] = { 1.0f, 0.8f, 0.6f, 1.0f };

    public Auctioneer() {
        // Constructor for Human object
    }

    // Method to draw the human model with animation and textures
    public void drawHuman(float delta, boolean GoodAnimation,Texture texture1,Texture texture2) {
        // Calculate angle for animation based on delta (time or frame number)
        float theta = (float) (delta * 5 * Math.PI);// Calculate angle for animation

        // Variables for limb rotation and forearm bend during animation
        float ForearmBend;
        float LimbRotation;
        float LowerLimbRotation;

        // Variables for limb rotation and forearm bend during animation
        if (GoodAnimation) {
            LimbRotation = Math.max((float) Math.cos(theta) * 60,0);// Rotate limbs (arms and legs)
            LowerLimbRotation = Math.max((float) Math.cos(theta) * 20,-(float) Math.cos(theta)*20);// Lower limb rotation (leg movement)
            ForearmBend = -90+Math.max((float) Math.sin(theta) * 30,20);// Bend forearms based on sine function
        } else {
            // If animation is not good, keep limbs in neutral positions
            LimbRotation = 0;
            LowerLimbRotation = 0;
            ForearmBend=120;// Keep forearms straight in this case
        }

        // Create 3D objects for body parts (sphere for head, cylinder for limbs)
        Sphere sphere = new Sphere();
        Cylinder cylinder = new Cylinder();

        // Push current transformation matrix onto the stack (used for saving and restoring transformations)
        glPushMatrix();
        {
            // Translate the scene to position the body correctly in space (moves it upwards)
            glTranslatef(0.0f, 0.5f, 0.0f);

            // Draw the head (sphere)
            sphere.drawSphere(0.5f, 32, 32);

            // Set color to white for the chest (RGBA values)
            glColor3f(white[0], white[1], white[2]);
            glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(white));

            // Push a new matrix to work with the chest transformation
            glPushMatrix();
            {
                // Translate chest position
                glTranslatef(0.0f, 0.5f, 0.0f);

                // Enable texturing and bind the texture to the chest model
                glEnable(GL_TEXTURE_2D);
                texture1.bind();   // Bind the first texture for the chest

                // Create a textured sphere for the chest area using the texture
                TexSphere texSphere = new TexSphere();// Create a TexSphere object (a sphere with a texture)
                texSphere.DrawTexSphere(0.5f, 32, 32, texture1); // Draw the textured sphere with radius 0.5 and 32 slices and stacks
                glDisable(GL_TEXTURE_2D);// Disable texturing after use

                // Now work on the neck: Set the color to skin tone for realism
                glColor3f(skinColor[0], skinColor[1], skinColor[2]);
                glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor));// Set skin color for material

                // Create a new matrix to apply transformations for the neck
                glPushMatrix();
                {
                    // Translate neck to position above the chest (move it upwards)
                    glTranslatef(0.0f, 0.0f, 0.0f);

                    // Rotate the neck to align with the body (rotate 90 degrees on the X-axis)
                    glRotatef(-90.0f, 1.0f, 0.0f, 0.0f); // Rotate the neck (align it properly)

                    // Draw the neck (cylinder)
                    cylinder.drawCylinder(0.15f, 0.7f, 32);

                    // head
                    glColor3f(skinColor[0], skinColor[1],skinColor[2]);// Set the color to skin tone for the head
                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor)); // Set the material properties for the head (skin color)
                    glPushMatrix();// Save the current transformation matrix to isolate transformations for the head
                    {
                        glTranslatef(0.0f, 0.0f, 1.0f);// Translate the head upwards along the Z-axis to position it properly
                        sphere.drawSphere(0.5f, 32, 32);// Draw the head as a sphere with radius 0.5 and 32 slices and stacks
                        {
                            glColor3f(black[0], black[1], black[2]);// Set color to black for the eyes
                            glPushMatrix();// Save the matrix for the left eye
                            {
                                glTranslatef(-0.2f, 0.4f, 0.2f);// Translate the left eye to the appropriate position
                                sphere.drawSphere(0.1f, 16, 16);// Draw the left eye as a small sphere with radius 0.1
                            }
                            glPopMatrix();// Restore the matrix after drawing the left eye
                            glPushMatrix();// Save the matrix for the right eye
                            {
                                glTranslatef(0.2f, 0.4f, 0.2f);// Translate the right eye to the appropriate position
                                sphere.drawSphere(0.1f, 16, 16); // Draw the right eye as a small sphere with radius 0.1
                            }
                            glPopMatrix();// Restore the matrix after drawing the right eye

                            // Draw the nose (orange color)
                            glColor3f(orange[0], orange[1], orange[2]);// Set the color to orange for the nose
                            glPushMatrix();// Save the matrix for the nose
                            {
                                glTranslatef(0.0f, 0.5f, 0.1f);// Translate the nose to the appropriate position
                                sphere.drawSphere(0.08f, 16, 16);// Draw the nose as a small sphere with radius 0.08
                            }
                            glPopMatrix();// Restore the matrix after drawing the nose
                        }
                        //restore the original transformations
                        glPopMatrix();
                    }
                    glPopMatrix();

                    // left shoulder
                    glColor3f(pink[0], pink[1], pink[2]);// Set the color to pink for the left shoulder
                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(pink));// Set material properties for the left shoulder (pink)
                    glPushMatrix();// Save the current matrix for the left shoulder
                    {
                        glTranslatef(0.5f, 0.4f, 0.0f);// Translate the left shoulder to the appropriate position
                        sphere.drawSphere(0.25f, 32, 32);// Draw the left shoulder as a small sphere with radius 0.25

                        // left arm
                        glColor3f(orange[0], orange[1], orange[2]);// Set color to orange for the left arm
                        glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange));// Set material properties for the left arm (orange)
                        glPushMatrix(); // Save the matrix for the left arm
                        {
                            glTranslatef(0.0f, 0.0f, 0.0f);// No translation needed for the arm
                            glRotatef(90.0f, 1.0f, 0.0f, 0.0f);// Rotate the arm by 90 degrees along the X-axis
                            if (delta > 5.3 && delta< 5.7) {
                                glRotatef(LimbRotation * 2, 1.0f, 0.0f, 0.0f);// Apply additional rotation based on limb movement
                            }
                            cylinder.drawCylinder(0.15f, 0.7f, 32);// Draw the left arm as a cylinder with radius 0.15 and height 0.7

                            // left elbow
                            glColor3f(skinColor[0], skinColor[1], skinColor[2]);// Set the color to skin tone for the elbow
                            glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor));// Set material properties for the elbow (skin color)
                            glPushMatrix();// Save the matrix for the left elbow
                            {
                                glTranslatef(0.0f, 0.0f, 0.75f);// Translate the elbow to the correct position along the Z-axis
                                sphere.drawSphere(0.2f, 32, 32);// Draw the left elbow as a small sphere with radius 0.2

                                // left forearm
                                glColor3f(orange[0], orange[1], orange[2]);// Set the color to orange for the left forearm
                                glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange));// Set material properties for the left forearm (orange)
                                glPushMatrix(); // Save the matrix for the left forearm
                                {
                                    glTranslatef(0.0f, 0.0f, 0.0f);// No translation needed for the forearm
                                    if (delta > 5.3 && delta < 5.7) {
                                        glRotatef(-ForearmBend, 1.0f, 0.0f, 0.0f);// Apply rotation to the forearm based on forearm bend
                                    } else {
                                        glRotatef(90, 1.0f, 0.0f, 0.0f);// Apply rotation to the forearm based on forearm bend
                                    }

                                    cylinder.drawCylinder(0.1f, 0.7f, 32);// Draw the left forearm as a cylinder with radius 0.1 and height 0.7

                                    // left hand
                                    glColor3f(skinColor[0], skinColor[1], skinColor[2]);// Set the color to skin tone for the left hand
                                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor)); // Set material properties for the left hand (skin color)
                                    glPushMatrix();
                                    {
                                        glTranslatef(0.0f, 0.0f, 0.75f);// Translate the hand to the correct position along the Z-axis
                                        sphere.drawSphere(0.2f, 32, 32); // Draw the left hand as a small sphere with radius 0.2
                                        glRotatef(180, 0.0f, 0.0f, 1.0f);
                                        drawHammer(); // Draw the hammer (you already have this method defined)

                                    }
                                    glPopMatrix();// Restore the matrix after drawing the left hand
                                }
                                glPopMatrix();// Restore the matrix after drawing the left forearm
                            }
                            glPopMatrix();// Restore the matrix after drawing the left elbow
                        }
                        glPopMatrix(); // Restore the matrix after drawing the left arm
                    }
                    glPopMatrix();// Restore the matrix after drawing the left shoulder

                    // right shoulder
                    glColor3f(pink[0], pink[1], pink[2]); // Set the color to pink for the right shoulder
                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(pink)); // Set material properties for the right shoulder (pink)
                    glPushMatrix();// Save the current matrix for the right shoulder
                    {
                        glTranslatef(-0.5f, 0.4f, 0.0f);// Translate the right shoulder to the appropriate position
                        sphere.drawSphere(0.25f, 32, 32);// Draw the right shoulder as a small sphere with radius 0.25

                        // right arm
                        glColor3f(orange[0], orange[1], orange[2]); // Set color to orange for the right arm
                        glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange));// Set material properties for the right arm (orange)
                        glPushMatrix();// Save the matrix for the right arm
                        {
                            glTranslatef(0.0f, 0.0f, 0.0f); // No translation needed for the arm
                            if (delta > 5.3 && delta < 5.7) {
                                glRotatef(90.0f, 1.0f, 0.0f, 0.0f); // Rotate the arm by 90 degrees along the X-axis

                                glRotatef(LimbRotation, 1.0f, 0.0f, 0.0f); // Apply additional rotation based on opposite limb movement
                            } else {
                                glRotatef(90.0f, 1.0f, 0.0f, 0.0f); // Rotate the arm by 90 degrees along the X-axis

                                glRotatef(-LimbRotation, 0.0f, 1.0f, 0.0f); // Apply additional rotation based on opposite limb movement
                            }


                            cylinder.drawCylinder(0.15f, 0.7f, 32); // Draw the right arm as a cylinder with radius 0.15 and height 0.7

                            // Right elbow
                            glColor3f(skinColor[0], skinColor[1], skinColor[2]); // Set the color to skin tone for the right elbow
                            glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor)); // Set material properties for the right elbow (skin color)
                            glPushMatrix(); // Save the matrix for the right elbow
                            {
                                glTranslatef(0.0f, 0.0f, 0.75f); // Translate the elbow to the correct position along the Z-axis
                                sphere.drawSphere(0.2f, 32, 32); // Draw the right elbow as a small sphere with radius 0.2

                                // Right forearm
                                glColor3f(orange[0], orange[1], orange[2]); // Set the color to orange for the right forearm
                                glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange)); // Set material properties for the right forearm (orange)
                                glPushMatrix(); // Save the matrix for the right forearm
                                {
                                    glTranslatef(0.0f, 0.0f, 0.0f); // No translation needed for the forearm
                                    if (delta > 5.3 && delta < 5.7) {
                                        glRotatef((-LimbRotation + 90), 1.0f, 0.0f, 0.0f); // Apply rotation to the forearm based on forearm bend
                                        glRotatef((LimbRotation - 45) * 1.5f, 1.0f, 1.0f, 0.0f); // Apply rotation to the forearm based on forearm bend
                                    } else {
                                        glRotatef(ForearmBend, 0.0f, 1.0f, 0.0f); // Apply rotation to the forearm based on forearm bend
                                    }
                                    cylinder.drawCylinder(0.1f, 0.7f, 32); // Draw the right forearm as a cylinder with radius 0.1 and height 0.7

                                    // Right hand
                                    glColor3f(skinColor[0], skinColor[1], skinColor[2]); // Set the color to skin tone for the right hand
                                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor)); // Set material properties for the right hand (skin color)
                                    glPushMatrix(); // Save the matrix for the right hand
                                    {
                                        glTranslatef(0.0f, 0.0f, 0.75f); // Translate the hand to the correct position along the Z-axis
                                        sphere.drawSphere(0.2f, 32, 32); // Draw the right hand as a small sphere with radius 0.2

                                    }
                                    glPopMatrix(); // Restore the matrix after drawing the right hand
                                }
                                glPopMatrix(); // Restore the matrix after drawing the right forearm
                            }
                            glPopMatrix(); // Restore the matrix after drawing the right elbow
                        }
                        glPopMatrix(); // Restore the matrix after drawing the right arm
                    }
                    glPopMatrix(); // Restore the matrix after drawing the right shoulder

                }
                glPopMatrix();

                // left hip
                glColor3f(skinColor[0], skinColor[1], skinColor[2]);// Skin tone for left hip
                glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor));// Set material
                glPushMatrix();
                {
                    glTranslatef(-0.5f, -0.2f, 0.0f);// Position for left hip
                    sphere.drawSphere(0.25f, 32, 32);// Draw left hip sphere

                    // left high leg
                    glColor3f(orange[0], orange[1], orange[2]);// Set color to orange for leg
                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange));// Set material
                    glPushMatrix();
                    {
                        glTranslatef(0.0f, 0.0f, 0.0f);
                        //glRotatef(((LimbRotation/3)*2) + 90, 1.0f, 0.0f, 0.0f);// Rotate thigh
                        glRotatef( 90, 1.0f, 0.0f, 0.0f);// Rotate thigh

                        cylinder.drawCylinder(0.15f, 0.7f, 32);//Draw thigh

                        // left knee
                        glColor3f(skinColor[0], skinColor[1], skinColor[2]);// Set color for knee
                        glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor));// Set material
                        glPushMatrix();
                        {
                            glTranslatef(0.0f, 0.0f, 0.75f); // Position knee
                            sphere.drawSphere(0.25f, 32, 32);// Draw knee sphere

                            // left low leg
                            glColor3f(orange[0], orange[1], orange[2]);// Set color for calf
                            glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange));// Set material
                            glPushMatrix();
                            {
                                glTranslatef(0.0f, 0.0f, 0.0f);
                                //glRotatef(-LowerLimbRotation*3/2, 1.0f, 0.0f, 0.0f);// Rotate calf
                                cylinder.drawCylinder(0.15f, 0.7f, 32);// Draw calf

                                // left foot
                                glColor3f(white[0],white[1], white[2]);// Set color for foot
                                glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(white));// Set material
                                glPushMatrix();
                                {
                                    glTranslatef(0.0f, 0.0f, 0.75f);

                                    glEnable(GL_TEXTURE_2D); // Enable texture mapping
                                    texture2.bind();// Bind texture
                                    texSphere.DrawTexSphere(0.3f, 32, 32, texture2); // Draw textured foot
                                    glDisable(GL_TEXTURE_2D);// Disable texture mapping
                                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(white));// Reset material
                                    glPushMatrix();
                                    {
                                        glTranslatef(0.0f, -0.15f, 0.0f);// Adjust foot position
                                        glEnable(GL_TEXTURE_2D);
                                        texture2.bind(); // Bind texture for foot
                                        texSphere.DrawTexSphere(0.3f, 32, 32, texture2); // Draw foot with texture
                                        glDisable(GL_TEXTURE_2D);

                                        glTranslatef(0.0f, -0.2f, 0.0f);
                                        glEnable(GL_TEXTURE_2D);
                                        texture2.bind(); // Bind texture for foot
                                        texSphere.DrawTexSphere(0.3f, 32, 32, texture2); // 传入纹理
                                        glDisable(GL_TEXTURE_2D);
                                    }
                                    glPopMatrix();
                                }
                                glPopMatrix();
                            }
                            glPopMatrix();
                        }
                        glPopMatrix();
                    }
                    glPopMatrix();
                }
                glPopMatrix();

                glColor3f(skinColor[0], skinColor[1], skinColor[2]);// Skin color for right hip
                glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor));
                glPushMatrix();
                {
                    glTranslatef(0.5f, -0.2f, 0.0f);
                    sphere.drawSphere(0.25f, 32, 32);// Draw right hip sphere

                    // Right high leg
                    glColor3f(orange[0], orange[1], orange[2]);// Set color for right leg
                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange));
                    glPushMatrix();
                    {
                        glTranslatef(0.0f, 0.0f, 0.0f);
                        //glRotatef(((-LimbRotation/3)*2 ) + 90, 1.0f, 0.0f, 0.0f);// Rotate thigh
                        glRotatef( 90, 1.0f, 0.0f, 0.0f);// Rotate thigh

                        cylinder.drawCylinder(0.15f, 0.7f, 32);// Set material

                        // Right knee
                        glColor3f(skinColor[0], skinColor[1], skinColor[2]); // Skin color for knee
                        glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(skinColor));
                        glPushMatrix();
                        {
                            glTranslatef(0.0f, 0.0f, 0.75f);
                            sphere.drawSphere(0.25f, 32, 32); // Draw knee sphere

                            // Right low leg
                            glColor3f(orange[0], orange[1], orange[2]); // Set color for calf
                            glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(orange));
                            glPushMatrix();
                            {
                                glTranslatef(0.0f, 0.0f, 0.0f);
                                //glRotatef(-LowerLimbRotation*3/2, 1.0f, 0.0f, 0.0f); // Rotate calf
                                cylinder.drawCylinder(0.15f, 0.7f, 32);// Draw calf

                                // Right foot
                                glColor3f(white[0], white[1],white[2]);// Set color for foot
                                glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(white));
                                glPushMatrix();
                                {
                                    glTranslatef(0.0f, 0.0f, 0.75f);
                                    //glRotatef(LowerLimbRotation*3/2, 1.0f, 0.0f, 0.0f);

                                    // Enable texture mapping and draw textured foot
                                    glEnable(GL_TEXTURE_2D);
                                    texture2.bind();   // Bind texture
                                    texSphere.DrawTexSphere(0.3f, 32, 32, texture2);// Draw textured foot
                                    glDisable(GL_TEXTURE_2D);

                                    // Reset material and draw additional foot parts
                                    glMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE, Utils.ConvertForGL(white));
                                    glPushMatrix();
                                    {
                                        glTranslatef(0.0f, -0.15f, 0.0f);
                                        glEnable(GL_TEXTURE_2D);
                                        Color.white.bind();
                                        texture2.bind();  // Bind texture for foot
                                        texSphere.DrawTexSphere(0.3f, 32, 32, texture2);// Draw textured foot
                                        glDisable(GL_TEXTURE_2D);

                                        glTranslatef(0.0f, -0.2f, 0.0f); // Adjust further
                                        glEnable(GL_TEXTURE_2D);

                                        Color.white.bind();
                                        texture2.bind();  // Bind texture for foot
                                        texSphere.DrawTexSphere(0.3f, 32, 32, texture2); // Draw textured foot
                                        glDisable(GL_TEXTURE_2D);
                                    }
                                    glPopMatrix();
                                }
                                glPopMatrix();
                            }
                            glPopMatrix();
                        }
                        glPopMatrix();
                    }
                    glPopMatrix();
                }
                glPopMatrix();
                drawTable();
                drawHumanShadow();

            }
            glPopMatrix();

        }

    }
    public void drawHammer() {
        Cylinder hammerHandle = new Cylinder();  // The hammer's handle
        Cylinder hammer = new Cylinder();  // The hammer's head

        // Draw the hammer handle
        glPushMatrix();
        {
            glTranslatef(0.0f, -0.08f, 0.2f);  // Position of the hammer handle
            glRotatef(90, 0.0f, 0.0f, 1.0f);  // Rotate the handle to the correct orientation
            hammerHandle.drawCylinder(0.05f, 0.3f, 10);  // Draw the handle (radius=0.05, length=0.3)
        }
        glPopMatrix();

        // Draw the hammer head
        glPushMatrix();
        {
            glTranslatef(0.0f, 0.25f, 0.35f);  // Position of the hammer head
            glRotatef(90, 1.0f, 0.0f, 0.0f);  // Rotate the head to the correct orientation
            hammer.drawCylinder(0.2f, 0.7f, 10);  // Draw the hammer head (radius=0.2, length=0.7)
        }
        glPopMatrix();
    }

    public void drawTable() {
        Cube table = new Cube();  // Create a cube for the table
        glPushMatrix();
        {
            glTranslatef(0.0f, -1.0f, -1.6f);  // Position of the table
            glScalef(1.0f, 1.0f, 0.3f);  // Scale the table (thinner for the tabletop)
            table.drawCube();  // Draw the table
        }
        glPopMatrix();

        // Draw the shadow for the table
        glPushMatrix();
        {
            glColor4f(0f, 0f, 0f, 0.5f);  // Set the color to semi-transparent black (for shadow)

            // Move the coordinates to the ground and simulate the shadow projection
            glTranslatef(-1.0f, -2.0f, -1.5f);  // Position the shadow on the ground
            glScalef(1.2f, 0.01f, 0.5f);  // Scale the shadow (flatten it to create an elliptical shape)

            // Draw the shadow (simulated as a flat circle or ellipse)
            Cube shadow = new Cube();
            shadow.drawCube();  // Draw the shadow
        }
        glPopMatrix();
    }

    private void drawHumanShadow() {
        glPushMatrix();
        {
            glColor4f(0f, 0f, 0f, 0.5f);  // Set color to semi-transparent black (for shadow)

            // Move the coordinate system to the ground, simulating the shadow projection
            glTranslatef(-1.0f, -1.7f, -0.6f);  // Position the shadow on the ground

            glRotatef(90, 1.0f, 0.0f, 0.0f);  // Rotate 90 degrees around the X-axis to make the cylinder horizontal

            // Draw the shadow (simulated as a flat circle or ellipse)
            Cylinder shadow = new Cylinder();
            shadow.drawCylinder(0.5f, 0.01f, 32);  // Draw the shadow (radius=0.5, height=0.01, 32 segments)
        }
        glPopMatrix();
    }

}
