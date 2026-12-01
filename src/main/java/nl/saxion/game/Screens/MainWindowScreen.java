package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.game.Objects.Button;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

public class MainWindowScreen extends ScalableGameScreen {

    public MainWindowScreen() {
        super(1280, 720);
    }

    public final float MAIN_RECTANGLE_WIDTH = getWorldWidth();
    public final float MAIN_RECTANGLE_HEIGHT = (float) (getWorldHeight()/2.5);
    public final float MAIN_RECTANGLE_X = 0;
    public final float MAIN_RECTANGLE_Y = 0;

    public String color = "red-600"; //for placeholder

    Button bodyInspectButton = new Button();
    Button temperatureInspectButton = new Button();
    Button eyesInspectButton = new Button();


    @Override
    public void show() {
        GameApp.addFont("basic", "fonts/basic.ttf", 100); //add fonts
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        if (GameApp.isKeyPressed(Input.Keys.ENTER)){
            GameApp.switchScreen("MainMenuScreen");
        }

        DrawMainWindow DMW = new DrawMainWindow();
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight(), MAIN_RECTANGLE_WIDTH, MAIN_RECTANGLE_HEIGHT, MAIN_RECTANGLE_X, MAIN_RECTANGLE_Y, color));
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
