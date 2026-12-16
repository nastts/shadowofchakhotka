package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.UI_Objects.Rectangle;

public  class DrawingMenuContext {
    public float worldWidth;
    public float worldHeight;
    public int buttonWidth;
    public int buttonHeight;
    public float rectangleButtonX;
    public Rectangle startButton;
    public Rectangle settingsButton;
    public Rectangle exitButton;
    public String color;
    public String font;

    public DrawingMenuContext(float worldWidth, float worldHeight, int rectangleButtonWidth, int buttonHeight, float rectangleButtonX, Rectangle startButton, Rectangle settingsButton, Rectangle exitButton, String color, String font){
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.buttonWidth = rectangleButtonWidth;
        this.buttonHeight = buttonHeight;
        this.rectangleButtonX = rectangleButtonX;
        this.startButton = startButton;
        this.settingsButton = settingsButton;
        this.exitButton = exitButton;
        this.color = color;
        this.font = font;
    }
}
