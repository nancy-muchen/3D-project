package objects3D;

import static org.lwjgl.opengl.GL11.*;
import GraphicsObjects.Point4f;
import GraphicsObjects.Vector4f;
import org.lwjgl.opengl.GL11;

import java.math.*;

public class Cylinder {

	
	public Cylinder() { 
	}
	// DrawCylinder method creates and renders a cylinder in OpenGL
	public void drawCylinder(float radius, float height, int nSegments) {
		float angleStep = (float) (2.0f * Math.PI / nSegments); // Angle between segments

		// Draw the top face of the cylinder
		GL11.glBegin(GL11.GL_TRIANGLES);
		for (int i = 0; i < nSegments; i++) {
			float angle = i * angleStep;
			float nextAngle = (i + 1) * angleStep;

			// Define the center point normal of the top face
			GL11.glNormal3f(0, 0, 1); // Normal points upward for the top face
			GL11.glVertex3f(0, 0, height); // Center point of the top face

			// Define the edge points of the top face
			GL11.glVertex3f((float) Math.cos(angle) * radius, (float) Math.sin(angle) * radius, height);
			GL11.glVertex3f((float) Math.cos(nextAngle) * radius, (float) Math.sin(nextAngle) * radius, height);
		}
		GL11.glEnd();

		// Draw the bottom face of the cylinder
		GL11.glBegin(GL11.GL_TRIANGLES);
		for (int i = 0; i < nSegments; i++) {
			float angle = i * angleStep;
			float nextAngle = (i + 1) * angleStep;

			// Define the center point normal of the bottom face
			GL11.glNormal3f(0, 0, -1); // Normal points downward for the bottom face
			GL11.glVertex3f(0, 0, 0); // Center point of the bottom face

			// Define the edge points of the bottom face
			GL11.glVertex3f((float) Math.cos(nextAngle) * radius, (float) Math.sin(nextAngle) * radius, 0);
			GL11.glVertex3f((float) Math.cos(angle) * radius, (float) Math.sin(angle) * radius, 0);
		}
		GL11.glEnd();

		// Draw the sides of the cylinder
		GL11.glBegin(GL11.GL_TRIANGLES);
		for (int i = 0; i < nSegments; i++) {
			float angle = i * angleStep;
			float nextAngle = (i + 1) * angleStep;

			// Calculate edge points of the side
			float x1 = (float) Math.cos(angle) * radius;
			float y1 = (float) Math.sin(angle) * radius;
			float x2 = (float) Math.cos(nextAngle) * radius;
			float y2 = (float) Math.sin(nextAngle) * radius;

			// First triangle for the side (top left, bottom left, top right)
			GL11.glNormal3f(x1, y1, 0); // Normal for the left side
			GL11.glVertex3f(x1, y1, height);  // Top left vertex
			GL11.glVertex3f(x1, y1, 0);       // Bottom left vertex
			GL11.glNormal3f(x2, y2, 0);       // Normal for the right side
			GL11.glVertex3f(x2, y2, height);  // Top right vertex

			// Second triangle for the side (bottom left, bottom right, top right)
			GL11.glVertex3f(x1, y1, 0);       // Re-use the normal for left side
			GL11.glVertex3f(x2, y2, 0);       // Bottom right vertex
			GL11.glVertex3f(x2, y2, height);  // Top right vertex
		}
		GL11.glEnd();
	}
}
