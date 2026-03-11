package Graph;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Frame {
	public static void main(String[] args) {
        JFrame frame = new JFrame("Graph Visualization");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int numVertices = scanner.nextInt();

        GraphGUI graphGUI = new GraphGUI(numVertices);
        graphGUI.setPreferredSize(new Dimension(600, 400));
        
        JButton addNodeButton = new JButton("Add Node");
        addNodeButton.addActionListener(e -> graphGUI.addNode((int) (Math.random() * 500) + 50, (int) (Math.random() * 300) + 50));
        
        JButton addEdgeButton = new JButton("Add Edge");
        addEdgeButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter edge (src dest weight):");
            if (input != null) {
                String[] parts = input.split(" ");
                if (parts.length == 3) {  // Ensure all three values are provided
                    int src = Integer.parseInt(parts[0]);
                    int dest = Integer.parseInt(parts[1]);
                    int weight = Integer.parseInt(parts[2]);
                    graphGUI.addEdge(src, dest, weight);  // Pass weight too
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter: source destination weight", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        JPanel controlPanel = new JPanel();
        controlPanel.add(addNodeButton);
        controlPanel.add(addEdgeButton);
        
        frame.add(graphGUI, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
