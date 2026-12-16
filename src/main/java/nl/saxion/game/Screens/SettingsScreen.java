package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.Managers.InterfaceStateMachine;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

public class SettingsScreen extends ScalableGameScreen {
    public SettingsScreen(InterfaceStateMachine interfaceStateMachine) {
        super(1280, 720);
        this.interfaceStateMachine = interfaceStateMachine;
    }

    InterfaceStateMachine interfaceStateMachine;

    @Override
    public void show() {
        GameApp.addFont("basic", "fonts/basic.ttf", 100); //add fonts
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        if (GameApp.isKeyPressed(Input.Keys.ENTER)){
            interfaceStateMachine.closeSettings();
        }

        GameApp.clearScreen("black");

        GameApp.startSpriteRendering();

        GameApp.drawTextCentered("basic", "placeholder for settings", getWorldWidth()/2, getWorldHeight()/2, "white");
        GameApp.drawTextCentered("basic", "press enter to exit", getWorldWidth()/2, getWorldHeight()/2 - 100, "white");

        GameApp.endSpriteRendering();
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
