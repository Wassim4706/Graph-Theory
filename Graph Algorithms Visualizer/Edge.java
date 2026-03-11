package Graph;

import java.awt.*;

class Edge {
    private Node srcNode, destNode;
    private int weight;

    public Edge(Node src, Node dest, int weight) {
        this.srcNode = src;
        this.destNode = dest;
        this.weight = weight;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawLine(srcNode.getX(), srcNode.getY(), destNode.getX(), destNode.getY());

        int textX = (srcNode.getX() + destNode.getX()) / 2;
        int textY = (srcNode.getY() + destNode.getY()) / 2;

        g.setColor(Color.WHITE);
        g.fillRect(textX - 10, textY - 10, 20, 15);
        g.setColor(Color.RED);
        g.drawString(String.valueOf(weight), textX, textY);
    }

    public Node getSrcNode() { return srcNode; }
    public Node getDestNode() { return destNode; }
    public int getWeight() { return weight; }
}
