package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.game.DrawingClasses.DrawMainMenu;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Objects.Button;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class MainMenuScreen extends ScalableGameScreen {
    public MainMenuScreen() throws FileNotFoundException {
        super(1280, 720);
    }

    public static final int RECTANGLE_BUTTON_WIDTH = 475;
    public static final int RECTANGLE_BUTTON_HEIGHT = 80;
    public final float RECTANGLE_BUTTON_X = getWorldWidth()/2 - getWorldHeight()/3;

    Button start_button = new Button();
    Button settings_button = new Button();
    Button exit_button = new Button();
    NPCManager npcManager = new NPCManager();

    public String buttonColor = "buttonColor";
    public String main_font = "basic";

    @Override
    public void show() {
        GameApp.addFont(main_font, "fonts/basic.ttf", 100); //add fonts

        GameApp.addColor(buttonColor, 255, 255, 255, 0);

        start_button.width = RECTANGLE_BUTTON_WIDTH;
        start_button.height = RECTANGLE_BUTTON_HEIGHT;

        settings_button.width = RECTANGLE_BUTTON_WIDTH;
        settings_button.height = RECTANGLE_BUTTON_HEIGHT;

        exit_button.width = RECTANGLE_BUTTON_WIDTH;
        exit_button.height = RECTANGLE_BUTTON_HEIGHT;
        //npcManager.show();
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        //x for buttons is always the same
        start_button.x = RECTANGLE_BUTTON_X;
        settings_button.x = RECTANGLE_BUTTON_X;
        exit_button.x = RECTANGLE_BUTTON_X;

        start_button.y = getWorldHeight() - 340;
        settings_button.y = getWorldHeight() - 440;
        exit_button.y = getWorldHeight() - 540;

        start_button.color = buttonColor;
        settings_button.color = buttonColor;
        exit_button.color = buttonColor;

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)){
            float mouseX = getMouseX();
            float mouseY = getMouseY();

            //check click on start game button
            if ((mouseX >= start_button.x && mouseX <= start_button.x + start_button.width) && (mouseY >= start_button.y && mouseY <= start_button.y + start_button.height)){
                GameApp.switchScreen("YourGameScreen");
            }else if ((mouseX >= settings_button.x && mouseX <= settings_button.x + settings_button.width) && (mouseY >= settings_button.y && mouseY <= settings_button.y + settings_button.height)){
                GameApp.switchScreen("SettingsScreen");
            }else if ((mouseX >= exit_button.x && mouseX <= exit_button.x + exit_button.width) && (mouseY >= exit_button.y && mouseY <= exit_button.y + exit_button.height)){
                GameApp.quit();
            }
        }

        //draw menu using drawing classes
        DrawMainMenu DMM = new DrawMainMenu();
        DMM.draw(new DrawingMenuContext(getWorldWidth(), getWorldHeight(), RECTANGLE_BUTTON_WIDTH, RECTANGLE_BUTTON_HEIGHT, RECTANGLE_BUTTON_X, start_button, settings_button, exit_button,"white", main_font));
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
