package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.game.DrawingClasses.DrawMainMenu;
import nl.saxion.game.Managers.InterfaceStateMachine;
import nl.saxion.game.Objects.UI_Objects.Rectangle;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class MainMenuScreen extends ScalableGameScreen {
    public MainMenuScreen(InterfaceStateMachine interfaceStateMachine) throws FileNotFoundException {
        super(1280, 720);
        this.interfaceStateMachine = interfaceStateMachine;
    }

    public static final int RECTANGLE_BUTTON_WIDTH = 475;
    public static final int RECTANGLE_BUTTON_HEIGHT = 80;
    public final float RECTANGLE_BUTTON_X = getWorldWidth()/2 - getWorldHeight()/3;

    public String buttonColor = "buttonColor";
    public String main_font = "basic";

    Rectangle startButton = new Rectangle(
            RECTANGLE_BUTTON_X,
            getWorldHeight() - 340,
            RECTANGLE_BUTTON_WIDTH,
            RECTANGLE_BUTTON_HEIGHT,
            buttonColor,
            null
    );
    Rectangle settingsButton = new Rectangle(
            RECTANGLE_BUTTON_X,
            getWorldHeight() - 440,
            RECTANGLE_BUTTON_WIDTH,
            RECTANGLE_BUTTON_HEIGHT,
            buttonColor,
            null
    );
    Rectangle exitButton = new Rectangle(
            RECTANGLE_BUTTON_X,
            getWorldHeight() - 540,
            RECTANGLE_BUTTON_WIDTH,
            RECTANGLE_BUTTON_HEIGHT,
            buttonColor,
            null
    );

    InterfaceStateMachine interfaceStateMachine;

    @Override
    public void show() {
        GameApp.addFont(main_font, "fonts/basic.ttf", 100); //add fonts

        GameApp.addColor(buttonColor, 255, 255, 255, 0);
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)){
            float mouseX = getMouseX();
            float mouseY = getMouseY();

            //check click on start game button
            if (
                    (mouseX >= startButton.x && mouseX <= startButton.x + startButton.width) &&
                    (mouseY >= startButton.y && mouseY <= startButton.y + startButton.height)
            ){
                interfaceStateMachine.openGame();
            }else if (
                    (mouseX >= settingsButton.x && mouseX <= settingsButton.x + settingsButton.width) &&
                    (mouseY >= settingsButton.y && mouseY <= settingsButton.y + settingsButton.height)
            ){
                interfaceStateMachine.openSettings();
            }else if (
                    (mouseX >= exitButton.x && mouseX <= exitButton.x + exitButton.width) &&
                    (mouseY >= exitButton.y && mouseY <= exitButton.y + exitButton.height)
            ){
                interfaceStateMachine.closeGame();
            }
        }

        //draw menu using drawing classes
        DrawMainMenu DMM = new DrawMainMenu();
        DMM.draw(new DrawingMenuContext(getWorldWidth(), getWorldHeight(), RECTANGLE_BUTTON_WIDTH, RECTANGLE_BUTTON_HEIGHT, RECTANGLE_BUTTON_X, startButton, settingsButton, exitButton,"white", main_font));
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
