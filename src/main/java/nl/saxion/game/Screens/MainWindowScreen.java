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

    //main table
    public final float MAIN_TABLE_WIDTH = getWorldWidth();
    public final float MAIN_TABLE_HEIGHT = (float) (getWorldHeight()/2.5);
    public final float MAIN_TABLE_X = 0;
    public final float MAIN_TABLE_Y = 0;

    public String color = "gray-600"; //for placeholder

    //inspect buttons
    Button bodyInspectButton = new Button();
    Button temperatureInspectButton = new Button();
    Button eyesInspectButton = new Button();

    //accept and decline buttons
    Button acceptButton = new Button();
    Button declineButton = new Button();

    @Override
    public void show() {
        GameApp.addFont("basic", "fonts/basic.ttf", 100); //add fonts
        //inspect buttons
        bodyInspectButton.x = 700;
        temperatureInspectButton.x = 900;
        eyesInspectButton.x = 1100;

        bodyInspectButton.y = 100;
        temperatureInspectButton.y = 100;
        eyesInspectButton.y = 100;

        bodyInspectButton.color = "sky-500";
        temperatureInspectButton.color = "sky-500";
        eyesInspectButton.color = "sky-500";

        bodyInspectButton.width = 100;
        temperatureInspectButton.width = 100;
        eyesInspectButton.width = 100;

        bodyInspectButton.height = 100;
        temperatureInspectButton.height = 100;
        eyesInspectButton.height = 100;

        //accept and decline buttons
        acceptButton.x = 100;
        declineButton.x = 300;

        acceptButton.y = 100;
        declineButton.y = 100;

        acceptButton.color = "red-500";
        declineButton.color = "green-500";

        acceptButton.width = 100;
        declineButton.width = 100;

        acceptButton.height = 100;
        declineButton.height = 100;
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        if (GameApp.isKeyPressed(Input.Keys.ENTER)){
            GameApp.switchScreen("MainMenuScreen");
        }

        DrawMainWindow DMW = new DrawMainWindow();
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight(), MAIN_TABLE_WIDTH, MAIN_TABLE_HEIGHT, MAIN_TABLE_X, MAIN_TABLE_Y, color, bodyInspectButton, temperatureInspectButton, eyesInspectButton, acceptButton, declineButton));
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
