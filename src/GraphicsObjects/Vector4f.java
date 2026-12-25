package GraphicsObjects;

public class Vector4f {
	// Fields representing the four components of a 4D vector
	public float x = 0;
	public float y = 0;
	public float z = 0;
	public float a = 0;

	// Default constructor initializes the vector to (0, 0, 0, 0)
	public Vector4f() {
		x = 0.0f;
		y = 0.0f;
		z = 0.0f;
		a = 0.0f;
	}

	// Constructor to initialize the vector with specific values
	public Vector4f(float x, float y, float z, float a) {
		this.x = x;
		this.y = y;
		this.z = z;
		this.a = a;
	}

	// Adds another vector to the current vector and returns the result
	public Vector4f PlusVector(Vector4f Additonal) {
		return new Vector4f(this.x + Additonal.x, this.y + Additonal.y, this.z + Additonal.z, this.a + Additonal.a);
	}

	// Subtracts another vector from the current vector and returns the result
	public Vector4f MinusVector(Vector4f minus) {
		return new Vector4f(this.x - minus.x, this.y - minus.y, this.z - minus.z, this.a - minus.a);
	}

	// Adds a point to the current vector and returns the resulting point
	public Point4f PlusPoint(Point4f additional) {
		return new Point4f(this.x + additional.x, this.y + additional.y, this.z + additional.z, this.a + additional.a);
	}
	// Do not implement Vector minus a Point as it is undefined

	// Multiplies the vector by a scalar (float) and returns the resulting vector
	public Vector4f byScalar(float scale) {
		return new Vector4f(this.x * scale, this.y * scale, this.z * scale, this.a * scale);

	}

	// Negates the current vector (multiplies all components by -1) and returns the result
	public Vector4f NegateVector() {
		return new Vector4f(-this.x, -this.y, -this.z, -this.a);

	}

	// Calculates and returns the length (magnitude) of the vector
	public float length() {
		return (float) Math.sqrt(x * x + y * y + z * z + a * a);
	}

	// Returns the normalized version of the vector (length = 1)
	public Vector4f Normal() {
		float LengthOfTheVector = this.length();
		return this.byScalar(1.0f / LengthOfTheVector);
	}

	// Calculates and returns the dot product of this vector with another vector
	public float dot(Vector4f v) {
		return this.x * v.x + this.y * v.y + this.z * v.z + this.a * v.a;

	}

	// Implemented this for you to avoid confusion
	// as we will not normally be using 4 float vector
	public Vector4f cross(Vector4f v) {
		float u0 = (this.y * v.z - z * v.y);
		float u1 = (z * v.x - x * v.z);
		float u2 = (x * v.y - y * v.x);
		float u3 = 0; // ignoring this for now
		return new Vector4f(u0, u1, u2, u3);
	}

}
	 
	   

/*

										MMMM                                        
										MMMMMM                                      
 										MM MMMM                                    
 										MMI  MMMM                                  
 										MMM    MMMM                                
 										MMM      MMMM                              
  										MM        MMMMM                           
  										MMM         MMMMM                         
  										MMM           OMMMM                       
   										MM             .MMMM                     
MMMMMMMMMMMMMMM                        MMM              .MMMM                   
MM   IMMMMMMMMMMMMMMMMMMMMMMMM         MMM                 MMMM                 
MM                  ~MMMMMMMMMMMMMMMMMMMMM                   MMMM               
MM                                  OMMMMM                     MMMMM            
MM                                                               MMMMM          
MM                                                                 MMMMM        
MM                                                                   ~MMMM      
MM                                                                     =MMMM    
MM                                                                        MMMM  
MM                                                                       MMMMMM 
MM                                                                     MMMMMMMM 
MM                                                                  :MMMMMMMM   
MM                                                                MMMMMMMMM     
MM                                                              MMMMMMMMM       
MM                             ,MMMMMMMMMM                    MMMMMMMMM         
MM              IMMMMMMMMMMMMMMMMMMMMMMMMM                  MMMMMMMM            
MMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMMM               ZMMMMMMMM              
MMMMMMMMMMMMMMMMMMMMMMMMMMMMM          MM$             MMMMMMMMM                
MMMMMMMMMMMMMM                       MMM            MMMMMMMMM                  
  									MMM          MMMMMMMM                     
  									MM~       IMMMMMMMM                       
  									MM      DMMMMMMMM                         
 								MMM    MMMMMMMMM                           
 								MMD  MMMMMMMM                              
								MMM MMMMMMMM                                
								MMMMMMMMMM                                  
								MMMMMMMM                                    
  								MMMM                                      
  								MM                                        
                             GlassGiant.com */