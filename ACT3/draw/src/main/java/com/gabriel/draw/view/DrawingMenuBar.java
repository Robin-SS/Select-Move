package com.gabriel.draw.view;

import com.gabriel.drawfx.ActionCommand;
//import com.gabriel.drawfx.ShapeMode;
//import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
//import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class DrawingMenuBar extends JMenuBar {

    private final JMenuItem lineMenuItem = new JMenuItem("Line");
    private final JMenuItem rectangleMenuItem = new JMenuItem("Rectangle");
    private final JMenuItem ellipseMenuItem = new JMenuItem("Ellipse");

    private final JMenuItem undoMenuItem = new JMenuItem("Umdo");
    private final JMenuItem redoMenuItem = new JMenuItem("Redo");
    private final JMenuItem colorMenuItem = new JMenuItem("Color");
    private final JMenuItem fillColorMenuItem = new JMenuItem("Fill");


    public DrawingMenuBar( ActionListener actionListener ){
        super();
         JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E);
        add(editMenu);

        //UNDO
        undoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK));
        undoMenuItem.addActionListener(actionListener);
        undoMenuItem.setActionCommand(ActionCommand.UNDO);
        editMenu.add(undoMenuItem);

        //REDO
        redoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        redoMenuItem.addActionListener(actionListener);
        redoMenuItem.setActionCommand(ActionCommand.REDO);
        editMenu.add(redoMenuItem);

        JMenu drawMenu = new JMenu("Draw");
        drawMenu.setMnemonic(KeyEvent.VK_D);
        editMenu.add(drawMenu);


        //LINE
        lineMenuItem.setActionCommand(ActionCommand.LINE);
        lineMenuItem.addActionListener(actionListener);
        drawMenu.add(lineMenuItem);

        //RECTANGLE
        rectangleMenuItem.addActionListener(actionListener);
        rectangleMenuItem.setActionCommand(ActionCommand.RECT);
        drawMenu.add(rectangleMenuItem);

        //ELLIPSE
        ellipseMenuItem.addActionListener(actionListener);
        ellipseMenuItem.setActionCommand(ActionCommand.ELLIPSE);
        drawMenu.add(ellipseMenuItem);

        JMenu propMenu = new JMenu("Properties");
        propMenu.setMnemonic(KeyEvent.VK_P);

        this.add(propMenu);

        //PARA SA SET COLOR AND FILL (NOTE WALA PANG FILL)
        colorMenuItem.addActionListener(actionListener);
        colorMenuItem.setActionCommand(ActionCommand.COLOR);
        propMenu.add(colorMenuItem);
        fillColorMenuItem.addActionListener(actionListener);
        fillColorMenuItem.setActionCommand(ActionCommand.FILL);
        propMenu.add(fillColorMenuItem);
    }


}

