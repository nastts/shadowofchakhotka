package nl.saxion.game;

import nl.saxion.game.Screens.Inspect.BodyInspection;
import nl.saxion.game.Screens.Inspect.EyesInspection;
import nl.saxion.game.Screens.Inspect.TemperatureInspection;
import nl.saxion.game.Screens.MainWindowScreen;
import nl.saxion.game.Screens.MainMenuScreen;
import nl.saxion.game.Screens.SettingsScreen;
import nl.saxion.game.ShadowOfChakhotka.YourGameScreen;
import nl.saxion.game.ShadowOfChakhotka.MainMenuScreen;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        BodyInspection bodyInspection = new BodyInspection();
        TemperatureInspection temperatureInspection = new TemperatureInspection();
        EyesInspection eyesInspection = new EyesInspection();

        // Add screens
        GameApp.addScreen("MainMenuScreen", new MainMenuScreen());
        GameApp.addScreen("YourGameScreen", new MainWindowScreen(bodyInspection, temperatureInspection, eyesInspection));
        GameApp.addScreen("SettingsScreen", new SettingsScreen());
        GameApp.addScreen("BodyInspectionScreen", bodyInspection);
        GameApp.addScreen("TemperatureInspectionScreen", temperatureInspection);
        GameApp.addScreen("EyesInspectionScreen", eyesInspection);

        // Start game loop and show main menu screen
        GameApp.start("Shadow Of Chakhotka", 800, 450, 60, false, "MainMenuScreen");
    }
}
