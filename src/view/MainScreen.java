package view;

import controller.Controller;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;

public class MainScreen  extends JTabbedPane{

    private final Controller controller;
    private AccountsView accountsView;
    private AdminSetupView adminSetupView;
    private MerchEntryView merchEntryView;
    private OrderPlacingView orderPlacingView;


    public MainScreen(Component parent, Controller controller){
        this.controller = controller;
        setPreferredSize(parent.getPreferredSize());
        setBorder(new BevelBorder(BevelBorder.RAISED));
        addComponents();
    }

    private void addComponents() {
        accountsView = new AccountsView();
        adminSetupView = new AdminSetupView();
        merchEntryView = new MerchEntryView();
        orderPlacingView = new OrderPlacingView();

        //TODO- add all the the views to be inflated



    }


}
