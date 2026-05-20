package cg.bouncysquare;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

public class Square {

    private final FloatBuffer vertexBuffer;
    private final ByteBuffer colorBuffer;
    private final ByteBuffer indexBuffer;

    public Square() {
        float[] vertices = {
                -2.0f, -1.0f,
                 1.0f, -1.0f,
                -1.0f,  1.0f,
                 1.0f,  1.0f
        };

        byte maxColor = (byte) 255;

        byte[] colors = {
                0, maxColor, 0, maxColor,
                0, maxColor, 0, maxColor,
                0, maxColor, 0, maxColor,
                0, maxColor, 0, maxColor
        };

        byte[] indices = {
                0, 3, 1,
                0, 2, 3
        };

        ByteBuffer vbb = ByteBuffer.allocateDirect(vertices.length * 4);
        vbb.order(ByteOrder.nativeOrder());

        vertexBuffer = vbb.asFloatBuffer();
        vertexBuffer.put(vertices);
        vertexBuffer.position(0);

        colorBuffer = ByteBuffer.allocateDirect(colors.length);
        colorBuffer.put(colors);
        colorBuffer.position(0);

        indexBuffer = ByteBuffer.allocateDirect(indices.length);
        indexBuffer.put(indices);
        indexBuffer.position(0);
    }

    public void draw(GL10 gl) {
        gl.glFrontFace(GL11.GL_CW);

        gl.glVertexPointer(2, GL11.GL_FLOAT, 0, vertexBuffer);
        gl.glColorPointer(4, GL11.GL_UNSIGNED_BYTE, 0, colorBuffer);

        gl.glDrawElements(
                GL11.GL_TRIANGLES,
                6,
                GL11.GL_UNSIGNED_BYTE,
                indexBuffer
        );

        gl.glFrontFace(GL11.GL_CCW);
    }
}
