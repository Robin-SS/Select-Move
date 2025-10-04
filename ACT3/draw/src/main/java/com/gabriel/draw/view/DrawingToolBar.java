package com.gabriel.draw.view;

import com.gabriel.drawfx.ActionCommand;
import com.gabriel.drawfx.command.CommandService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.net.URL;

public class DrawingToolBar extends JToolBar {
    private static JButton undoButton;
    private static JButton redoButton;
    private JButton lineButton;
    private JButton rectangleButton;
    private JButton ellipseButton;
    private JButton colorButton;
    private JButton fillColorButton;

    public DrawingToolBar(ActionListener actionListener) {
        // Debug: show where resources load from
        System.out.println("Classpath root: " + DrawingToolBar.class.getResource("/"));

        undoButton = createButton("Undo", "Undo last action", ActionCommand.UNDO, actionListener);
        undoButton.setEnabled(false);
        add(undoButton);
        addSeparator();

        redoButton = createButton("Redo", "Redo last action", ActionCommand.REDO, actionListener);
        redoButton.setEnabled(false);
        add(redoButton);
        addSeparator();

        lineButton = createButton("Line", "Draw a line", ActionCommand.LINE, actionListener);
        add(lineButton);
        addSeparator();

        rectangleButton = createButton("Rectangle", "Draw a rectangle", ActionCommand.RECT, actionListener);
        add(rectangleButton);
        addSeparator();

        ellipseButton = createButton("Ellipse", "Draw an ellipse", ActionCommand.ELLIPSE, actionListener);
        add(ellipseButton);
        addSeparator();

        colorButton = createButton("Color", "Choose border color", ActionCommand.COLOR, actionListener);
        add(colorButton);
        addSeparator();

        fillColorButton = createButton("Fill", "Choose fill color", ActionCommand.FILL, actionListener);
        add(fillColorButton);
        addSeparator();
    }

    /**
     * Creates an image-only toolbar button.
     */
    private JButton createButton(String name, String tooltip, String actionCommand, ActionListener actionListener) {
        JButton button = new JButton();
        button.setActionCommand(actionCommand);
        button.addActionListener(actionListener);
        button.setToolTipText(tooltip);

        String imgLocation = "/com/gabriel/draw/view/images/" + name + ".png"; // e.g. /images/Line.png
        URL imageUrl = DrawingToolBar.class.getResource(imgLocation);

        if (imageUrl != null) {
            button.setIcon(new ImageIcon(imageUrl, tooltip));

            ImageIcon originalIcon = new ImageIcon(imageUrl);

            Image scaledImage = originalIcon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);

            button.setIcon(scaledIcon);

            button.setText(null);               // no text
            button.setBorderPainted(false);     // remove border
            button.setContentAreaFilled(false); // remove background
            button.setFocusPainted(false);      // remove focus outline
        } else {
            // fallback if image is missing
            button.setText(name);
            System.err.println("Resource not found: " + imgLocation);
        }

        return button;
    }

    /**
     * Enables or disables undo/redo buttons depending on stack state.
     */
    public static void blockAccess() {
        if (CommandService.undoStack.empty()) {
            undoButton.setEnabled(false);
        } else {
            undoButton.setEnabled(true);
        }

        if (CommandService.redoStack.empty()) {
            redoButton.setEnabled(false);
        } else {
            redoButton.setEnabled(true);
        }
    }

    void pickToolBarButtons(int a) {
        System.out.println(a);
    }
}
