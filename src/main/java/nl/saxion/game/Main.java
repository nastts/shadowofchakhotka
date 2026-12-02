package nl.saxion.game;

import nl.saxion.game.Screens.BodyInspectionScreen;
import nl.saxion.game.Screens.Inspect.Inspect;
import nl.saxion.game.Screens.MainWindowScreen;
import nl.saxion.game.Screens.MainMenuScreen;
import nl.saxion.game.Screens.SettingsScreen;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        // Add screens
        GameApp.addScreen("MainMenuScreen", new MainMenuScreen());
        GameApp.addScreen("YourGameScreen", new MainWindowScreen());
        GameApp.addScreen("SettingsScreen", new SettingsScreen());
        GameApp.addScreen("BodyInspectionScreen", new BodyInspectionScreen());

        Inspect pon = new Inspect();

        // Start game loop and show main menu screen
        GameApp.start("Shadow Of Chakhotka", 800, 450, 60, false, "MainMenuScreen");
    }
}
