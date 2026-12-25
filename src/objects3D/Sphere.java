package objects3D;

import org.lwjgl.opengl.GL11;

import static org.lwjgl.opengl.GL11.*;

public class Sphere {

	public Sphere() {

	}

	// Implement using notes and examine Tetrahedron to aid in the coding look at
	// lecture 7 , 7b and 8
	// 7b should be your primary source, we will cover more about circles in later
	// lectures to understand why the code works
	public void drawSphere(float radius, float nSlices, float nSegments) {
		float phiStep = (float) Math.PI / nSlices;             // Increment for latitude (φ)
		float thetaStep = (float) (2.0 * Math.PI / nSegments); // Increment for longitude (θ)

		GL11.glBegin(GL11.GL_TRIANGLES);// Use GL_TRIANGLES to draw the sphere as a set of triangles

		// Loop through each latitude slice
		for (int i = 0; i < nSlices; i++) {
			float phi = i * phiStep;             // Current latitude angle
			float nextPhi = (i + 1) * phiStep;   // Next latitude angle

			// Loop through each longitude segment
			for (int j = 0; j < nSegments; j++) {
				float theta = j * thetaStep;          // Current longitude angle
				float nextTheta = (j + 1) * thetaStep; // Next longitude angle

				// Vertex 1 - Current latitude and longitude
				float x1 = (float) (radius * Math.sin(phi) * Math.cos(theta));
				float y1 = (float) (radius * Math.cos(phi));
				float z1 = (float) (radius * Math.sin(phi) * Math.sin(theta));

				// Vertex 2 - Current latitude and next longitude
				float x2 = (float) (radius * Math.sin(phi) * Math.cos(nextTheta));
				float y2 = (float) (radius * Math.cos(phi));
				float z2 = (float) (radius * Math.sin(phi) * Math.sin(nextTheta));

				// Vertex 3 - Next latitude and current longitude
				float x3 = (float) (radius * Math.sin(nextPhi) * Math.cos(theta));
				float y3 = (float) (radius * Math.cos(nextPhi));
				float z3 = (float) (radius * Math.sin(nextPhi) * Math.sin(theta));

				// Vertex 4 - Next latitude and next longitude
				float x4 = (float) (radius * Math.sin(nextPhi) * Math.cos(nextTheta));
				float y4 = (float) (radius * Math.cos(nextPhi));
				float z4 = (float) (radius * Math.sin(nextPhi) * Math.sin(nextTheta));

				// Draw two triangles to form a quadrilateral between the vertices

				// First triangle (Vertex 1, Vertex 3, Vertex 2)
				GL11.glNormal3f(x1 / radius, y1 / radius, z1 / radius);// Normal for Vertex 1
				GL11.glVertex3f(x1, y1, z1);// Vertex 1
				GL11.glNormal3f(x3 / radius, y3 / radius, z3 / radius);// Normal for Vertex 3
				GL11.glVertex3f(x3, y3, z3); // Vertex 3
				GL11.glNormal3f(x2 / radius, y2 / radius, z2 / radius);// Normal for Vertex 2
				GL11.glVertex3f(x2, y2, z2);// Vertex 2

				// Second triangle (Vertex 3, Vertex 4, Vertex 2)
				GL11.glNormal3f(x3 / radius, y3 / radius, z3 / radius);// Normal for Vertex 3
				GL11.glVertex3f(x3, y3, z3);// Vertex 3
				GL11.glNormal3f(x4 / radius, y4 / radius, z4 / radius); // Normal for Vertex 4
				GL11.glVertex3f(x4, y4, z4);// Vertex 4
				GL11.glNormal3f(x2 / radius, y2 / radius, z2 / radius); // Normal for Vertex 2
				GL11.glVertex3f(x2, y2, z2);// Vertex 2
			}

		}

		GL11.glEnd();// End drawing the sphere
	}
}
