import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class OrbitSim extends JPanel{

    ArrayList<Body> bodies = new ArrayList<>();

    public OrbitSim(){
        bodies.add(new Body("earth", Color.blue, 200, false, 600, 400));
        bodies.get(0).vx = 4.5;
        bodies.add(new Body("sun", Color.yellow, 800, true, 600, 600));
        bodies.add(new Body("pluto", Color.gray, 100, false, 200, 200));
        bodies.add(new Body("jupiter", Color.red, 350, false, 600, 500));
        bodies.get(3).vx = -3;
        
        Timer timer = new Timer(50, e -> {
            updateBodies();
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g){ // Assuming repaint() calls paintComponent which is overrided.
        super.paintComponent(g);
        for (Body b : bodies){
            b.draw(g);
        }
    }

    private void updateBodies(){
        // where pluto ???
        // System.out.println("x:" + bodies.get(2).x);
        // System.out.println("y:" + bodies.get(2).y);
        double G = 3.5;

        for (int i = 0; i < bodies.size(); i++){
            Body a = bodies.get(i);
            if (a.fixed) continue;

            for (int j = 0; j < bodies.size(); j++) {
                if (i == j) continue;

                Body b = bodies.get(j);

                // Vector from a to b
                double dx = b.x - a.x;
                double dy = b.y - a.y;
                double distSq = dx*dx + dy*dy;
                double dist = Math.sqrt(distSq);

                if (dist < a.radius + b.radius) continue; // skip if overlapping

                // Force magnitude
                double force = (G * a.mass * b.mass) / distSq;

                // Normalize direction
                double fx = force * dx / dist;
                double fy = force * dy / dist;

                a.applyForce(fx, fy);
            }
        }
        for (Body b : bodies){
            b.update(1);
        }
    }

    public static void main(String[] args){
        JFrame frame = new JFrame("Orbit Simulation");
        OrbitSim panel = new OrbitSim();

        frame.add(panel);
        frame.setSize(1200, 1200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        
    }
}