package nl.saxion.game.ContextClasses;

public class DrawingMainWindowContext {
    public float worldWith;
    public float worldHeight;
    public int mainRectangleWidth;
    public int mainRectangleHeight;
    public float mainRectangleX;
    public float mainRectangleY;
    public String color;

    public DrawingMainWindowContext(float worldWith, float worldHeight, int mainRectangleWidth, int mainRectangleHeight, float mainRectangleX, float mainRectangleY, String color){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;
        this.mainRectangleWidth = mainRectangleWidth;
        this.mainRectangleHeight = mainRectangleHeight;
        this.mainRectangleX = mainRectangleX;
        this.mainRectangleY = mainRectangleY;
        this.color = color;
    }
}
