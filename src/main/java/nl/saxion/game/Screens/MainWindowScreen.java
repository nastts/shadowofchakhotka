package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Objects.Rectangle;
import nl.saxion.game.Objects.NPC;
import nl.saxion.game.Objects.NPCPosition;
import nl.saxion.game.Screens.Inspect.BodyInspection;
import nl.saxion.game.Screens.Inspect.EyesInspection;
import nl.saxion.game.Screens.Inspect.TemperatureInspection;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class MainWindowScreen extends ScalableGameScreen {

    public MainWindowScreen(BodyInspection bodyInspection, TemperatureInspection temperatureInspection, EyesInspection eyesInspection) throws FileNotFoundException {
        super(1280, 720);
        this.bodyInspection = bodyInspection;
        this.temperatureInspection = temperatureInspection;
        this.eyesInspection = eyesInspection;
    }

    public final float BACKGROUND_WIDTH = getWorldWidth();
    public final float BACKGROUND_HEIGHT = getWorldHeight();;
    public final float BACKGROUND_X = 0;
    public final float BACKGROUND_Y = 0;

    public final float MAIN_TABLE_WIDTH = getWorldWidth();
    public final float MAIN_TABLE_HEIGHT = getWorldHeight();;
    public final float MAIN_TABLE_X = 0;
    public final float MAIN_TABLE_Y = 0;

    public final float BODY_BUTTON_X = 700;
    public final float TEMPERATURE_BUTTON_X = 900;
    public final float EYES_BUTTON_X = 1100;

    public final float ACCEPT_BUTTON_X = 100;
    public final float DECLINE_BUTTON_X = 300;
    public final String ACCEPT_BUTTON_COLOR = "red-500";
    public final String DECLINE_BUTTON_COLOR = "green-500";

    public final float BUTTON_Y = 100;
    public final float BUTTON_SIZE = 100;
    public final String BUTTON_INSPECTION_COLOR = "sky-500";

    public final String MAIN_TABLE_FILEPATH = "resources/textures/mainWindow.png";
    public final String BUTTON_TEMPERATURE_INSPECTION_FILEPATH = "resources/textures/temperatureInspectionButton.png";
    public final String BUTTON_EYE_INSPECTION_FILEPATH = "resources/textures/eyeInspectionButton.png";
    public final String BACKGROUND_FILEPATH = "resources/textures/background.png";

    public final String NPC_COLOR = "orange-100";

    //background
    Rectangle background = new Rectangle(BACKGROUND_X, BACKGROUND_Y, BACKGROUND_WIDTH, BACKGROUND_HEIGHT,null, BACKGROUND_FILEPATH);

    //main table
    Rectangle mainTable = new Rectangle(MAIN_TABLE_X, MAIN_TABLE_Y, MAIN_TABLE_WIDTH, MAIN_TABLE_HEIGHT,null, MAIN_TABLE_FILEPATH);

    //inspect buttons
    Rectangle bodyInspectButton = new Rectangle(BODY_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, BUTTON_INSPECTION_COLOR, null);
    Rectangle temperatureInspectButton = new Rectangle(TEMPERATURE_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, null, BUTTON_TEMPERATURE_INSPECTION_FILEPATH);
    Rectangle eyesInspectButton = new Rectangle(EYES_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, null, BUTTON_EYE_INSPECTION_FILEPATH);

    //accept and decline buttons
    Rectangle acceptButton = new Rectangle(ACCEPT_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, ACCEPT_BUTTON_COLOR, null);
    Rectangle declineButton = new Rectangle(DECLINE_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, DECLINE_BUTTON_COLOR, null);

    //NPC
    NPCPosition NPCPosition = new NPCPosition(300, 100, 200, 400);
    NPCManager npcManager = new NPCManager();
    NPC currentNPC;


    //inspection
    BodyInspection bodyInspection;
    EyesInspection eyesInspection;
    TemperatureInspection temperatureInspection;

    @Override
    public void show() {
        GameApp.addFont("basic", "fonts/basic.ttf", 100); //add fonts

        currentNPC = npcManager.getCurrentNPC();
        NPCPosition.color = NPC_COLOR;

        GameApp.addTexture("background", "textures/background.png");
        GameApp.addTexture("mainWindow", "textures/mainWindow.png");
        GameApp.addTexture("temperatureButton", "textures/temperatureInspectionButton.png");
        GameApp.addTexture("eyeButton", "textures/eyeInspectionButton.png");

    }

    @Override
    public void render(float delta) {
        super.render(delta);
        float mouseX = getMouseX();
        float mouseY = getMouseY();
        GameApp.clearScreen("black");

        DrawMainWindow DMW = new DrawMainWindow(bodyInspection, temperatureInspection, eyesInspection);
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight(), background, mainTable, bodyInspectButton, temperatureInspectButton, eyesInspectButton, acceptButton, declineButton, NPCPosition, currentNPC));

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)) {
            //now, there is no functionality related to sorting people to accept or decline, only changing NPCs
            if ((mouseX >= acceptButton.x && mouseX <= acceptButton.x + acceptButton.width) && (mouseY >= acceptButton.y && mouseY <= acceptButton.y + acceptButton.height)) {
                if (npcManager.changeCurrentNPCindex()) {
                    currentNPC = npcManager.getCurrentNPC();

                    bodyInspection.resetInspection();
                    temperatureInspection.resetInspection();
                    eyesInspection.resetInspection();

                    npcManager.show();
                }
            } else if ((mouseX >= declineButton.x && mouseX <= declineButton.x + declineButton.width) && (mouseY >= declineButton.y && mouseY <= declineButton.y + declineButton.height)) {
                if (npcManager.changeCurrentNPCindex()) {

                    currentNPC = npcManager.getCurrentNPC();

                    bodyInspection.resetInspection();
                    temperatureInspection.resetInspection();
                    eyesInspection.resetInspection();

                    npcManager.show();
                }
                //inspection buttons
            } else if ((mouseX >= bodyInspectButton.x && mouseX <= bodyInspectButton.x + bodyInspectButton.width) && (mouseY >= bodyInspectButton.y && mouseY <= bodyInspectButton.y + bodyInspectButton.height)) {
                bodyInspection.startBodyInspection();
            }else if ((mouseX >= temperatureInspectButton.x && mouseX <= temperatureInspectButton.x + temperatureInspectButton.width) && (mouseY >= temperatureInspectButton.y && mouseY <= temperatureInspectButton.y + temperatureInspectButton.height)) {
                temperatureInspection.startTemperatureInspection(npcManager);
            }else if ((mouseX >= eyesInspectButton.x && mouseX <= eyesInspectButton.x + eyesInspectButton.width) && (mouseY >= eyesInspectButton.y && mouseY <= eyesInspectButton.y + eyesInspectButton.height)) {
                eyesInspection.startEyesInspection(npcManager);
            }
        }
    }


    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}