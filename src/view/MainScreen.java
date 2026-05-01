package view;

import controller.Controller;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;

public class MainScreen  extends JTabbedPane{

    private final Controller controller;


    public MainScreen(Component parent, Controller controller){
        this.controller = controller;
        setPreferredSize(parent.getPreferredSize());
        setBorder(new BevelBorder(BevelBorder.RAISED));
        addComponents();
    }

    private void addComponents() {

    }


}
