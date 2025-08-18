import java.awt.*;

public class Body {
    String name;
    int radius;
    Color color;
    double x, y;
    double vx, vy;
    double ax, ay;
    double mass;
    boolean fixed;

    public Body(String name, Color color, double mass, boolean fixed, double x, double y){
        this.x = x;
        this.y = y;
        this.mass = mass;
        this.radius = (int)Math.sqrt(mass);
        this.color = color;
        this.fixed = fixed;
    }

    public void applyForce(double fx, double fy){
        ax += fx / mass;
        ay += fy / mass;
    }

    public void update(double dt){
        vx += ax * dt;
        vy += ay * dt;
        x += vx * dt;
        y += vy * dt;
        ax = 0;
        ay = 0;
    }

    public void draw(Graphics g){
        g.setColor(color);
        g.fillOval((int)x - radius, (int)y - radius, radius, radius);
    }
}
