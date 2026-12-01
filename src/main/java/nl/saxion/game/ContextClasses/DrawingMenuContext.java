package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.MainMenuButton;

public  class DrawingMenuContext {
    public float worldWidth;
    public float worldHeight;
    public int rectangleButtonWidth;
    public int rectangleButtonHeight;
    public float rectangleButtonX;
    public MainMenuButton start_button;
    public MainMenuButton settings_button;
    public MainMenuButton exit_button;
    public String buttonColor;
    public String font;

    public DrawingMenuContext(float worldWidth, float worldHeight, int rectangleButtonWidth, int rectangleButtonHeight, float rectangleButtonX, MainMenuButton start_button, MainMenuButton settings_button, MainMenuButton exit_button, String buttonColor, String font){
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.rectangleButtonWidth = rectangleButtonWidth;
        this.rectangleButtonHeight = rectangleButtonHeight;
        this.rectangleButtonX = rectangleButtonX;
        this.start_button = start_button;
        this.settings_button = settings_button;
        this.exit_button = exit_button;
        this.buttonColor = buttonColor;
        this.font = font;
    }
}
