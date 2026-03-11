package view.components;

import javax.swing.JFrame;

import java.util.ArrayList;

import model.LSystem;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLCapabilities;
import com.jogamp.opengl.GLEventListener;
import com.jogamp.opengl.awt.GLCanvas;

public class Graphic3D extends JFrame implements GLEventListener {
    LSystem lSystem;
    GLCanvas canvas;
    
    public Graphic3D (LSystem lSystem) {
        this.lSystem = lSystem;
        this.setTitle("L-System 3D Graph");
        this.setSize(800, 600);
		// this.setLocationRelativeTo(this);

        canvas = new GLCanvas(new GLCapabilities(null));
        canvas.addGLEventListener(this);
        this.add(canvas);
    }

    @Override
    public void init(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        gl.glEnable(GL2.GL_DEPTH_TEST);
        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glLoadIdentity();
        gl.glFrustum(-1.0, 1.0, -1.0, 1.0, 1.0, 100.0);
        gl.glMatrixMode(GL2.GL_MODELVIEW);
        gl.glLoadIdentity();
    }

    @Override
    public void dispose(GLAutoDrawable drawable) {}

    @Override
    public void display(GLAutoDrawable drawable) {
        
        GL2 gl = drawable.getGL().getGL2();
        gl.glClear(GL2.GL_COLOR_BUFFER_BIT | GL2.GL_DEPTH_BUFFER_BIT);
        gl.glLoadIdentity();
        gl.glLineWidth(2.0f);
        gl.glColor3f(0.0f, 0.0f, 0.0f);

        // Camera settings
        float cameraAngleX = 0.0f;
        float cameraAngleY = -30.0f;
        float cameraAngleZ = 0.0f;
        float cameraDistance = 50.0f;

        gl.glTranslatef(0.0f, 0.0f, -cameraDistance);
        gl.glRotatef(cameraAngleX, 1.0f, 0.0f, 0.0f);
        gl.glRotatef(cameraAngleY, 0.0f, 1.0f, 0.0f);
        gl.glRotatef(cameraAngleZ, 0.0f, 0.0f, 1.0f);

        // Graph settings
        float X, Y, Z;
        String result = lSystem.getResult();
        float angle = lSystem.getAngle();
        float length = lSystem.getLength();

        ArrayList<Float> xs = new ArrayList<>();
        ArrayList<Float> ys = new ArrayList<>();
        ArrayList<Float> zs = new ArrayList<>();
        ArrayList<Float> ds = new ArrayList<>();
        xs.add(0.0f);
        ys.add(0.0f);
        zs.add(0.0f);
        ds.add(-90.0f);

        gl.glTranslatef(0.0f, 0.0f, 0.0f); // start position

        for (char symbol : result.toCharArray()) {
            int i = xs.size()-1; // || ys.size()-1
            float x = xs.get(i);
            float y = ys.get(i);
            float z = zs.get(i);
            float d = ds.get(i);

            switch (symbol) {
                case 'A':
                case 'B':
                case 'C':
                case 'D': // Draw line
                    X = x + Math.round(length * Math.cos(Math.toRadians(d)));
                    Y = y - Math.round(length * Math.sin(Math.toRadians(d)));
                    Z = z;
                    gl.glBegin(GL2.GL_LINES);
                    gl.glVertex3f(x, y, z); // start
                    gl.glVertex3f(X, Y, Z); // end
                    gl.glEnd();
                    xs.set(i, X);
                    ys.set(i, Y);
                    zs.set(i, Z);
                    break;
                case 'M':
                case 'N': // Move
                    X = x + Math.round(length * Math.cos(Math.toRadians(d)));
                    Y = y - Math.round(length * Math.sin(Math.toRadians(d)));
                    Z = z;
                    xs.set(i, X);
                    ys.set(i, Y);
                    zs.set(i, Z);
                case '+':
                    // Turn right
                    ds.set(i, d + angle);
                    break;
                case '-':
                    // Turn left
                    ds.set(i, d - angle);
                    break;
                case '[':
                    // Push position and angle
                    xs.add(x);
                    ys.add(y);
                    zs.add(z);
                    ds.add(d);
                    break;
                case ']':
                    // Pop position and angle
                    xs.remove(i);
                    ys.remove(i);
                    zs.remove(i);
                    ds.remove(i);
                    break;
                default:
                    break;
            }
        }
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glViewport(0, 0, width, height);
    }
}
