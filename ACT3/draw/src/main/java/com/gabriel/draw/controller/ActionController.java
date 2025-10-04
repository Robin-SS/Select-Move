package com.gabriel.draw.controller;

import com.gabriel.drawfx.ActionCommand;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.draw.view.DrawingMenuBar;
import com.gabriel.draw.view.DrawingToolBar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionController implements ActionListener {
    AppService appService;
    public  ActionController(AppService appService){
        this.appService = appService;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String  cmd = e.getActionCommand();

        switch (cmd){
            case ActionCommand.UNDO:
                appService.undo();
                break;

            case ActionCommand.REDO:
                appService.redo();
                break;

            case ActionCommand.LINE:
                appService.setShapeMode(ShapeMode.Line);
                break;

            case ActionCommand.RECT:
                appService.setShapeMode(ShapeMode.Rectangle);
                break;

            case ActionCommand.ELLIPSE:
                appService.setShapeMode(ShapeMode.Ellipse);
                break;

            case ActionCommand.COLOR:
                Color borderColor = JColorChooser.showDialog(null,"Pick a Color", Color.GREEN);
                appService.setColor(borderColor);
                break;

            case ActionCommand.FILL:
                Color fillColor = JColorChooser.showDialog(null,"Pick a Color", Color.YELLOW);
                appService.setFill(fillColor);
                break;
        }
        DrawingToolBar.blockAccess();
    }
}
