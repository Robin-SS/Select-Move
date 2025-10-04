package com.gabriel.drawfx.model;

import com.gabriel.drawfx.service.RendererService;
import lombok.Data;

import java.awt.*;

@Data
public abstract class Shape {
    int id;
    private Point location;
    private Point end;
    private int width;
    private int height;
    private Color color;
    private Color fill;
    private RendererService rendererService;

    public Shape(Point location){
        this.setLocation(location);
        this.setEnd(location);
        this.width = 0;
        this.height = 0;
    }

    public void setEnd(Point end){
        this.end = end;
        if(end != null && location != null){
            this.width = end.x - location.x;
            this.height = end.y - location.y;
        }
    }
}
