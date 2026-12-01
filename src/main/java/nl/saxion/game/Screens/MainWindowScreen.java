package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

public class MainWindowScreen extends ScalableGameScreen {

    public MainWindowScreen() {
        super(1280, 720);
    }

    public static final int MAIN_RECTANGLE_WIDTH = 0;
    public static final int MAIN_RECTANGLE_HEIGHT = 0;
    public static final float MAIN_RECTANGLE_X = 0;
    public static final float MAIN_RECTANGLE_Y = 0;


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
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight(), 400, 400, 400.0F, 400.0F, "red-600"));
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
