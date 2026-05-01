package controller;

import javax.swing.*;
import java.awt.*;

public class Main {


    private static final int FRAME_WIDTH = 800;
    private static final int FRAME_HEIGHT = 600;

    public Main() {

        createAndShowGUI();
    }

    private void createAndShowGUI() {
        JFrame jFrame = new JFrame();
        jFrame.setTitle("La Main Forte");
        jFrame.setPreferredSize(new Dimension(FRAME_WIDTH,FRAME_HEIGHT));
        addComponents(jFrame);
        jFrame.setLocationRelativeTo(null);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.pack();
        jFrame.setVisible(true);

    }

    private void addComponents(JFrame jFrame) {
        //TODO add the different views
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);

    }
}
