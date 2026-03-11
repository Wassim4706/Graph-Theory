package Graph;

import java.awt.*;

class Node {
    private int x, y;
    private String name;

    public Node(int index, int x, int y) {
        this.x = x;
        this.y = y;
        this.name = String.valueOf((char) ('A' + index));
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillOval(x - 15, y - 15, 30, 30);
        g.setColor(Color.WHITE);
        g.drawString(name, x - 5, y + 5);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public String getName() { return name; }

    public boolean contains(Point p) {
        int radius = 15;
        return (Math.pow(p.x - x, 2) + Math.pow(p.y - y, 2)) <= Math.pow(radius, 2);
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}


