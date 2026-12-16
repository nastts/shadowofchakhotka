package nl.saxion.game.Objects.UI_Objects;

import java.io.File;

public class Rectangle {
    public float x;
    public float y;
    public float width;
    public float height;
    public String color;
    public File filePath;

    public Rectangle(float x, float y, float width, float height, String color){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }
}
