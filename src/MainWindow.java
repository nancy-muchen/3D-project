
import java.io.IOException;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import objects3D.*;
import org.lwjgl.BufferUtils;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;

import static java.awt.Color.white;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.util.glu.GLU.*;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;
import org.newdawn.slick.opengl.Texture;
import org.newdawn.slick.opengl.TextureLoader;
import org.newdawn.slick.util.ResourceLoader;

import GraphicsObjects.Arcball;
import GraphicsObjects.Utils;

public class MainWindow {

	private boolean MouseOnepressed = true;
	private boolean dragMode = false;
	/** position of pointer */
	float x = 400, y = 300;
	/** angle of rotation */
	float rotation = 0;
	/** time at last frame */
	long lastFrame;
	/** frames per second */
	int fps;
	/** last fps time */
	long lastFPS;

	long myDelta = 0; // to use for animation
	long StartTime; // beginAnimiation

	Arcball MyArcball = new Arcball();

	boolean DRAWGRID = false;
	boolean waitForKeyrelease = true;
	/** Mouse movement */
	int LastMouseX = -1;
	int LastMouseY = -1;

	int OrthoNumber = 1200; // using this for screen size, making a window of 1200 x 800 so aspect ratio 3:2
							// // do not change this for assignment 3 but you can change everything for your
							// project

	static float grey[] = { 0.5f, 0.5f, 0.5f, 1.0f };
	static float spot[] = { 0.1f, 0.1f, 0.1f, 0.5f };
	static float white[]={0.0f, 0.0f, 0.0f, 0.0f};


	private CubeRoom cubeRoom;
	private int cameraStatus = 0;
	private float parallelCameraCount = 0;
	private float parallelCameraCount1 = 0;
	private float parallelCameraCount2 = 0;

	private float verticalCameraCount = 0;
	// 小人位置和移动速度
	float humanPosX = 0.0f;
	float humanPosY = 0.0f;
	float humanPosZ = 0.0f;
	float humanRotation = 0.0f; // 小人移动速度
	private float target_x = 0f;
	private float target_y = 250f;
	private float target_z = -600f;

	public MainWindow() {
	}

	public void start() {

		StartTime = getTime();
		try {
			Display.setDisplayMode(new DisplayMode(1200, 800));
			Display.create();

		} catch (LWJGLException e) {
			e.printStackTrace();
			System.exit(0);
		}

		initGL(); // init OpenGL
		getDelta(); // call once before loop to initialise lastFrame
		lastFPS = getTime(); // call before loop to initialise fps timer

		while (!Display.isCloseRequested()) {
			int delta = getDelta();
			update(delta);
			renderGL();
			Display.update();
			Display.sync(120); // cap fps to 120fps
		}

		Display.destroy();
	}

	public void update(int delta) {

		int MouseX = Mouse.getX();
		int MouseY = Mouse.getY();
		int WheelPostion = Mouse.getDWheel();

		boolean MouseButonPressed = Mouse.isButtonDown(0);

		if (MouseButonPressed && !MouseOnepressed) {
			MouseOnepressed = true;
			// System.out.println("Mouse drag mode");
			MyArcball.startBall(MouseX, MouseY, 1800+OrthoNumber, 800);
			dragMode = true;

		} else if (!MouseButonPressed) {
			// System.out.println("Mouse drag mode end ");
			MouseOnepressed = false;
			dragMode = false;
		}

		if (dragMode) {
			MyArcball.updateBall(MouseX, MouseY, 1200, 800);
		}

		if (WheelPostion > 0) {
			OrthoNumber += 100;

		}

		if (WheelPostion < 0) {
			OrthoNumber -= 100;
			if (OrthoNumber < 610) {
				OrthoNumber = 610;
			}

		}

		/** rest key is R */
		if (Keyboard.isKeyDown(Keyboard.KEY_R))
			MyArcball.reset();

		if (Keyboard.isKeyDown(Keyboard.KEY_W)) {  // Move forward when W key is pressed
			humanPosZ += 1;// Move the human model along the Z axis

		}
		if (Keyboard.isKeyDown(Keyboard.KEY_S)) {  // Move backward when S key is pressed
			humanPosZ -= 1;// Move the human model along the Z axis in reverse
		}
		if (Keyboard.isKeyDown(Keyboard.KEY_A)) {  // Move left when A key is pressed
			humanRotation += 1;   // Rotate human model to the left by 1 degree

		}
		if (Keyboard.isKeyDown(Keyboard.KEY_D)) {   // Move right when D key is pressed
			humanRotation -=1;  // Rotate human model to the right by 1 degree

		}

		if (waitForKeyrelease) // check done to see if key is released
		{
			if (Keyboard.isKeyDown(Keyboard.KEY_G)) {

				DRAWGRID = !DRAWGRID;
				Keyboard.next();
				if (Keyboard.isKeyDown(Keyboard.KEY_G)) {
					waitForKeyrelease = true;
				} else {
					waitForKeyrelease = false;

				}
			}
		}
		// use C to switch between three cameras
		if  (Keyboard.isKeyDown(Keyboard.KEY_C)) {
			if (cameraStatus <= 1) {// Increment the camera mode
				cameraStatus++;
			} else {
				cameraStatus = 0; // Reset camera mode to 0 after the last mode
			}
		}

		// use Z to move the camera to left
		if (Keyboard.isKeyDown(Keyboard.KEY_Z)) {
			if (cameraStatus == 0) { // If the current camera is in mode 0
				if (parallelCameraCount <= 2150) { // Limit camera movement for mode 0
					parallelCameraCount += 50;// Move the camera to the left by increasing count
				}
			}
			if (cameraStatus == 1) {// If the current camera is in mode 1
				if (parallelCameraCount <= 700) { // Limit camera movement for mode 1
					parallelCameraCount += 50; // Move the camera to the left by increasing count
				}
			}
			if (cameraStatus == 2) {// If the current camera is in mode 2
				if (verticalCameraCount <= 1000) { // Limit camera movement for mode 2
					parallelCameraCount1 += 50;// Move parallel camera count left
					verticalCameraCount += 50;// Move vertical camera count left
				}
			}
		}

		// use X to move the camera to right
		if (Keyboard.isKeyDown(Keyboard.KEY_X)) {
			if (cameraStatus == 0) {  // If the camera is in mode 0
				if (parallelCameraCount >= -2150) {// Limit the camera movement for mode 0
					parallelCameraCount -= 50; // Move the camera to the right by decreasing the count
				}
			}
			if (cameraStatus == 1) { // If the camera is in mode 1
				if (parallelCameraCount >= 0) {// Limit the camera movement for mode 1
					parallelCameraCount -= 50; // Move the camera to the right by decreasing the count
				}
			}
			if (cameraStatus == 2) {// If the camera is in mode 2
				if (verticalCameraCount >= 0) {// Limit the camera movement for mode 2
					parallelCameraCount1 -= 50; // Move parallel camera count right
					verticalCameraCount -= 50;// Move vertical camera count right
				}
			}
		}

		if (Keyboard.isKeyDown(Keyboard.KEY_UP)) {// Move camera upwards when UP key is pressed
			if (parallelCameraCount2 <= 650) {// Check if the camera can still move upwards (limit at 650)
				parallelCameraCount2 += 50; // Move the camera upwards by 50 units
			}
		}

		if (Keyboard.isKeyDown(Keyboard.KEY_DOWN)) { // Move camera downwards when DOWN key is pressed
			if (parallelCameraCount2 >= -300) {// Check if the camera can still move downwards (limit at -300)
				parallelCameraCount2 -= 50;// Move the camera downwards by 50 units
			}
		}


		/** to check if key is released */
		if (Keyboard.isKeyDown(Keyboard.KEY_G) == false) {
			waitForKeyrelease = true;
		} else {
			waitForKeyrelease = false;

		}

		// keep quad on the screen
		if (x < 0)
			x = 0;
		if (x > 1200)
			x = 1200;
		if (y < 0)
			y = 0;
		if (y > 800)
			y = 800;

		updateFPS(); // update FPS Counter

		LastMouseX = MouseX;
		LastMouseY = MouseY;
	}

	/**
	 * Calculate how many milliseconds have passed since last frame.
	 * 
	 * @return milliseconds passed since last frame
	 */
	public int getDelta() {
		long time = getTime();
		int delta = (int) (time - lastFrame);
		lastFrame = time;

		return delta;
	}

	/**
	 * Get the accurate system time
	 * 
	 * @return The system time in milliseconds
	 */
	public long getTime() {
		return (Sys.getTime() * 1000) / Sys.getTimerResolution();
	}

	/**
	 * Calculate the FPS and set it in the title bar
	 */
	public void updateFPS() {
		if (getTime() - lastFPS > 1000) {
			Display.setTitle("FPS: " + fps);
			fps = 0;
			lastFPS += 1000;
		}
		fps++;
	}

	public void initGL() {
		glClearColor(1.0f, 1.0f, 1.0f, 1.0f);

		glMatrixMode(GL_PROJECTION);
		glLoadIdentity();

		changeOrth();
		MyArcball.startBall(0, 0, 1200, 800);
		glMatrixMode(GL_MODELVIEW);
		FloatBuffer lightPos = BufferUtils.createFloatBuffer(4);
		lightPos.put(10000f).put(1000f).put(1000).put(0).flip();

		FloatBuffer lightPos2 = BufferUtils.createFloatBuffer(4);
		lightPos2.put(0f).put(1000f).put(0).put(-1000f).flip();

		FloatBuffer lightPos3 = BufferUtils.createFloatBuffer(4);
		lightPos3.put(-10000f).put(1000f).put(1000).put(0).flip();

		FloatBuffer lightPos4 = BufferUtils.createFloatBuffer(4);
		lightPos4.put(1000f).put(1000f).put(1000f).put(0).flip();

		FloatBuffer ambient = BufferUtils.createFloatBuffer(4);
		ambient.put(new float[]{0.2f, 0.2f, 0.2f, 1.0f}).flip();  // environment light
		glLight(GL_LIGHT0, GL_AMBIENT, ambient);

		//glLight(GL_LIGHT0, GL_POSITION, lightPos); // specify the
													// position
													// of the
													// light
		glEnable(GL_LIGHT0); // switch light #0

		glLight(GL_LIGHT1, GL_POSITION, lightPos); // specify the
													// position
													// of the
													// light
		glEnable(GL_LIGHT1); // switch light #0 on
		glLight(GL_LIGHT1, GL_DIFFUSE, Utils.ConvertForGL(spot));

		glLight(GL_LIGHT2, GL_POSITION, lightPos3); // specify
													// the
													// position
													// of the
													// light
		glEnable(GL_LIGHT2); // switch light #0 on
		glLight(GL_LIGHT2, GL_DIFFUSE, Utils.ConvertForGL(grey));

		glLight(GL_LIGHT3, GL_POSITION, lightPos4); // specify
													// the
													// position
													// of the
													// light
		glEnable(GL_LIGHT3); // switch light #0 on
		glLight(GL_LIGHT3, GL_DIFFUSE, Utils.ConvertForGL(grey));

		glEnable(GL_LIGHTING); // switch lighting on
		glEnable(GL_DEPTH_TEST); // make sure depth buffer is switched
									// on
		glEnable(GL_NORMALIZE); // normalize normal vectors for safety
		glEnable(GL_COLOR_MATERIAL);

		glEnable(GL_BLEND);
		glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);
		try {
			init();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // load in texture

	}

	public void changeOrth() {

		glMatrixMode(GL_PROJECTION);
		glLoadIdentity();
		glOrtho( -600, 600, -400,400, 100000, -100000);

		glMatrixMode(GL_MODELVIEW);

		FloatBuffer CurrentMatrix = BufferUtils.createFloatBuffer(16);
		glGetFloat(GL_MODELVIEW_MATRIX, CurrentMatrix);
		MyArcball.getMatrix(CurrentMatrix);

		glLoadMatrix(CurrentMatrix);

	}

	/*
	 * This method is used to render the OpenGL scene.
	 * You can add your own objects here, but remember to load textures in the init method
	 * as textures take time to load.
	 */
	public void renderGL() {
		changeOrth();

		glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);// Clear color and depth buffer for new frame

		// Initialize the camera and switch camera views
		this.cameraOn();
		this.cameraChange();

		glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
		glColor3f(1.0f, 1.0f, 1.0f);// Set object color to white

		// Calculate delta time (time difference between now and the start time)
		myDelta = getTime() - StartTime;
		float delta = ((float) myDelta) / 10000 % 6.2F;

		// Code to help with animation, using a sine/cosine function for circular movement
		float theta = (float) (delta * 2 * Math.PI);// Angle based on time
		float thetaDeg = delta * 360;// Angle in degrees for rotation
		float posn_x = (float) Math.cos(theta); // X position on the circle
		float posn_y = (float) Math.sin(theta);// Y position on the circle

		// Draw the cube room
		cubeRoom = new CubeRoom(texture6, texture6, texture6, texture6, texture8, texture8);
		glPushMatrix();
		glTranslatef(0.0f, 1295.0f, -1280.0f);// Translate to the room's position
		glScalef(70f, 70f, 70f);// Scale the room
		if (cubeRoom != null) {
			cubeRoom.render();  // Draw the cube room
		}
		glPopMatrix();

		if (DRAWGRID) {
			glPushMatrix();
			Grid MyGrid = new Grid();
			glTranslatef(600, 400, 0);
			glScalef(200f, 200f, 200f);
			MyGrid.DrawGrid();
			glPopMatrix();
		}

		// Instantiate characters
		Auctioneer auctioneer = new Auctioneer();
		Audience audience1 = new Audience();
		Audience audience2 = new Audience();
		Audience audience3 = new Audience();
		Audience audience4 = new Audience();
		Audience audience5 = new Audience();
		Audience audience6 = new Audience();
		Audience audience7 = new Audience();
		Human human=new Human(humanPosX,humanPosY,humanPosZ,humanRotation);

		// Draw human character
		glPushMatrix();
		glTranslatef(-200.0f + humanPosX, 70.0f + humanPosY, -1400.0f + humanPosZ);  // Adjust human position
		glRotatef(humanRotation, 0.0f, 1.0f, 0.0f); // Rotate human to face the movement direction
		glScalef(90f, 90f, 90f);
		human.drawHuman(delta, true,texture1, texture3); // Render the human
		glPopMatrix();

		// Render individual audiences with animations
		// Audience 1
		glPushMatrix();
		glTranslatef(-200.0f, 0.0f, -400.0f);  // Adjust Audience 1 position
		glScalef(90f, 90f, 90f);

		if (delta > 0.2 && delta < 0.5) {
			target_x = interpolate(target_x, -200.0f, delta - 0.2f);
			target_y = interpolate(target_y, 50f, delta - 0.2f);
			target_z = interpolate(target_z, -400f, delta - 0.2f);
		}

		audience1.drawAudience(delta, true, false,false,texture1, texture3,null,0.2f);   // Render Audience 1
		glPopMatrix();

		// Audience 2
		glPushMatrix();
		glTranslatef(200.0f, 0.0f, -400.0f);
		glScalef(90f, 90f, 90f);

		if (delta > 0.8 && delta < 1.1) {
			target_x = interpolate(target_x, 200.0f, delta - 0.8f);
			target_y = interpolate(target_y, 50f, delta - 0.8f);
			target_z = interpolate(target_z, -400f, delta - 0.8f);
		}
		audience2.drawAudience(delta,true, false,false,texture3, texture4,shineFace,0.8f); //  draw Audience2
		glPopMatrix();

		// Audience 3
		glPushMatrix();
		glTranslatef(-600.0f, 0.0f, -400.0f);
		glScalef(90f, 90f, 90f);

		if (delta > 1.4 && delta < 1.7) {
			target_x = interpolate(target_x, -600.0f, delta - 1.4f);
			target_y = interpolate(target_y, 50f, delta - 1.4f);
			target_z = interpolate(target_z, -400f, delta - 1.4f);
		}
		audience3.drawAudience(delta, true, false,false,texture4, texture5,coolFace,1.4f);
		glPopMatrix();

		// Audience 4
		glPushMatrix();
		glTranslatef(600.0f, 0.0f, -400.0f);  // 调整第四个观众的位置
		glScalef(90f, 90f, 90f);
		if (delta > 2.1 && delta < 2.4) {
			target_x = interpolate(-600.0f, 600.0f, delta - 2.0f);
			target_z = -400.0f;
		}
		audience4.drawAudience(delta,true, false,false,texture5, texture6,coolFace,2.2f);
		glPopMatrix();

		// Audience  5
		glPushMatrix();
		glTranslatef(-400.0f, 0.0f, -800.0f);
		glScalef(90f, 90f, 90f);
		if (delta > 2.6 && delta < 2.9) {
			target_x = interpolate(target_x, -400.0f, delta - 2.6f);
			target_z = interpolate(target_z, -800f, delta - 2.6f);
		}
		audience5.drawAudience(delta, true, false,false,texture6, texture7,shineFace,2.7f);
		glPopMatrix();

		// Audience 6
		glPushMatrix();
		glTranslatef(400.0f, 0.0f, -800.0f);
		glScalef(90f, 90f, 90f);
		if (delta > 3.2 && delta < 3.5) {
			target_x = interpolate(target_x, 400.0f, delta - 3.2f);
		}
		audience6.drawAudience(delta, true, false,false,texture7, texture8,null,3.2f);
		glPopMatrix();

		// Audience 7
		boolean stand=(delta>5.7);
		boolean jump=(delta>5.9);
		glPushMatrix();
		glTranslatef(0.0f, 0.0f, -800.0f);
		glScalef(90f, 90f, 90f);
		if (delta > 3.8 && delta < 4.1) {
			target_x = interpolate(target_x, 0f, delta - 3.8f);
		}
		audience7.drawAudience(delta, true, stand,jump,texture8, texture9,smileFace,3.8f);
		glPopMatrix();

		if (delta > 5.2 && delta < 5.5) {
			target_z = interpolate(target_z, -250f, delta - 5f);
		}
		if (delta > 5.7) {
			target_z = interpolate(target_z, -800f, delta - 5.7f);
		}

		// Render auctioneer
		glPushMatrix();
		glTranslatef(0.0f, 0.0f, 0.0f); // Position the auctioneer
		glScalef(70f, 70f, 70f);
		auctioneer.drawHuman(delta, true, tie, texture2); // Render auctioneer
		glPopMatrix();

		// Render large and small screens
		glPushMatrix();
		glTranslatef(200.0f, -50.0f, 1000f); // Position the screens
		glScalef(90f, 90f, 90f);
		Scene.drawLargeScreen(texture2024); // Render the large screen
		Scene.drawSmallScreen(auction); // Render the small screen
		glPopMatrix();

	}
	// camera init setting
	public void cameraOn() {
		GL11.glMatrixMode(GL11.GL_PROJECTION); // Switch to projection matrix
		GL11.glLoadIdentity();
		GLU.gluPerspective(45f, 1.5f, 2.8f, 20000); // Set perspective projection
		GL11.glMatrixMode(GL11.GL_MODELVIEW); // Switch to model-view matrix
		GLU.gluLookAt(0f, 1295f, -1280f,
				0, 0, 0,
				0, 1, 0); // Set initial camera position
	}

	// 3 different camera positions
	public void cameraChange() {
		if (cameraStatus == 0) {// Camera position 1
			GL11.glLoadIdentity();
			GLU.gluLookAt(0, 400f, 50,
					target_x, target_y, target_z,
					0, 1, 0);
		}
		if (cameraStatus == 1) {// Camera position 2
			GL11.glLoadIdentity();
			GLU.gluLookAt(700f+ parallelCameraCount2,695f ,-680f + parallelCameraCount,
					0, 200, -380,
					0, 1, 0);
		}
		if (cameraStatus == 2) {// Camera position 3
			GL11.glLoadIdentity();
			GLU.gluLookAt(0f + verticalCameraCount,1000f,-1980f + parallelCameraCount1 + parallelCameraCount2,
					0, 0, 0,
					0, 1, 0);
		}
	}


	public static void main(String[] argv) {
		MainWindow hello = new MainWindow();
		hello.start();
	}

	Texture texture;
	Texture texture1;
	Texture texture2;
	Texture texture3;
	Texture texture4;
	Texture texture5;
	Texture texture6;
	Texture texture7;
	Texture texture8;
	Texture texture9;
	Texture texture10;
	Texture shineFace;
	Texture smileFace;
	Texture coolFace;
	Texture tie;
	Texture texture2024;
	Texture auction;
	/*
	 * Any additional textures for your assignment should be written in here. Make a
	 * new texture variable for each one so they can be loaded in at the beginning
	 */
	public void init() throws IOException {
		texture = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/background.jpg"));
		texture1 = TextureLoader.getTexture("PNG", ResourceLoader.getResourceAsStream("res/p1.png"));
		texture2 = TextureLoader.getTexture("PNG", ResourceLoader.getResourceAsStream("res/bowTie.png"));
		texture3 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p3.jpg"));
		texture4 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p4.jpg"));
		texture5 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p5.jpg"));
		texture6 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p6.jpg"));
		texture7 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p7.jpg"));
		texture8 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p8.jpg"));
		texture9 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p9.jpg"));
		texture10 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/p10.jpg"));
		shineFace= TextureLoader.getTexture("PNG", ResourceLoader.getResourceAsStream("res/shineFace.png"));
		smileFace= TextureLoader.getTexture("PNG", ResourceLoader.getResourceAsStream("res/smileFace.png"));
		coolFace=TextureLoader.getTexture("PNG", ResourceLoader.getResourceAsStream("res/coolFace.png"));
		tie=TextureLoader.getTexture("PNG", ResourceLoader.getResourceAsStream("res/tie.png"));
		texture2024 = TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/Texture2024.jpg"));
		auction=TextureLoader.getTexture("JPG", ResourceLoader.getResourceAsStream("res/auction1.jpg"));
		System.out.println("Texture loaded okay ");
	}

	// This method performs interpolation between two values (start and end) based on a parameter t.
	// It returns a value that is a weighted blend of start and end.
	// The parameter t is expected to be between 0 and 1, where 0 returns the start value
	// and 1 returns the end value. The factor '4' makes the interpolation more sensitive to t.
	public static float interpolate(float start, float end, float t) {
		return start + (end - start) * 4 * t;// Perform linear interpolation with scaling factor
	}
}
