package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.game.DrawingClasses.DrawMainMenu;
import nl.saxion.game.Objects.Rectangle;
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

    public String buttonColor = "buttonColor";
    public String main_font = "basic";

    Rectangle start_rectangle = new Rectangle(RECTANGLE_BUTTON_X, getWorldHeight() - 340, RECTANGLE_BUTTON_WIDTH, RECTANGLE_BUTTON_HEIGHT, buttonColor);
    Rectangle settings_rectangle = new Rectangle(RECTANGLE_BUTTON_X, getWorldHeight() - 440, RECTANGLE_BUTTON_WIDTH, RECTANGLE_BUTTON_HEIGHT, buttonColor);
    Rectangle exit_rectangle = new Rectangle(RECTANGLE_BUTTON_X, getWorldHeight() - 540, RECTANGLE_BUTTON_WIDTH, RECTANGLE_BUTTON_HEIGHT, buttonColor);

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
            if ((mouseX >= start_rectangle.x && mouseX <= start_rectangle.x + start_rectangle.width) && (mouseY >= start_rectangle.y && mouseY <= start_rectangle.y + start_rectangle.height)){
                GameApp.switchScreen("YourGameScreen");
            }else if ((mouseX >= settings_rectangle.x && mouseX <= settings_rectangle.x + settings_rectangle.width) && (mouseY >= settings_rectangle.y && mouseY <= settings_rectangle.y + settings_rectangle.height)){
                GameApp.switchScreen("SettingsScreen");
            }else if ((mouseX >= exit_rectangle.x && mouseX <= exit_rectangle.x + exit_rectangle.width) && (mouseY >= exit_rectangle.y && mouseY <= exit_rectangle.y + exit_rectangle.height)){
                GameApp.quit();
            }
        }

        //draw menu using drawing classes
        DrawMainMenu DMM = new DrawMainMenu();
        DMM.draw(new DrawingMenuContext(getWorldWidth(), getWorldHeight(), RECTANGLE_BUTTON_WIDTH, RECTANGLE_BUTTON_HEIGHT, RECTANGLE_BUTTON_X, start_rectangle, settings_rectangle, exit_rectangle,"white", main_font));
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
