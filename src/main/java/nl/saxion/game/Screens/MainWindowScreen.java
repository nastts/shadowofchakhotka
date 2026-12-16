package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.game.Managers.InterfaceStateMachine;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Objects.NPC_Objects.*;
import nl.saxion.game.Objects.UI_Objects.*;
import nl.saxion.game.Screens.Inspect.*;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class MainWindowScreen extends ScalableGameScreen {

    public MainWindowScreen(BodyInspection bodyInspection, TemperatureInspection temperatureInspection, EyesInspection eyesInspection, InterfaceStateMachine interfaceStateMachine, NPCManager npcManager) throws FileNotFoundException {
        super(1280, 720);
        this.bodyInspection = bodyInspection;
        this.temperatureInspection = temperatureInspection;
        this.eyesInspection = eyesInspection;
        this.interfaceStateMachine = interfaceStateMachine;
        this.npcManager = npcManager;
    }

    public final float TEXTURE_WIDTH = getWorldWidth();
    public final float TEXTURE_HEIGHT = getWorldHeight();
    public final float TEXTURE_X = 0;
    public final float TEXTURE_Y = 0;

    public final String MAIN_TABLE_FILEPATH = "resources/textures/mainWindow.png";
    public final String BUTTON_TEMPERATURE_INSPECTION_FILEPATH = "resources/textures/temperatureInspectionButton.png";
    public final String BUTTON_EYE_INSPECTION_FILEPATH = "resources/textures/eyeInspectionButton.png";
    public final String BACKGROUND_FILEPATH = "resources/textures/background.png";

    public final float BODY_BUTTON_X = 1100;
    public final float TEMPERATURE_BUTTON_X = 800;
    public final float EYES_BUTTON_X = 900;

    public final float ACCEPT_BUTTON_X = 100;
    public final float DECLINE_BUTTON_X = 300;
    public final String ACCEPT_BUTTON_COLOR = "red-500";
    public final String DECLINE_BUTTON_COLOR = "green-500";

    public final float BUTTON_Y = 50;
    public final float BUTTON_SIZE = 100;
    public final String BUTTON_INSPECTION_COLOR = "sky-500";

    public final String NPC_COLOR = "orange-100";

    //background
    Rectangle background = new Rectangle(
            TEXTURE_X,
            TEXTURE_Y,
            TEXTURE_WIDTH,
            TEXTURE_HEIGHT,
            null,
            BACKGROUND_FILEPATH
    );

    //main table
    Rectangle mainTable = new Rectangle(
            TEXTURE_X,
            TEXTURE_Y,
            TEXTURE_WIDTH,
            TEXTURE_HEIGHT,
            null,
            MAIN_TABLE_FILEPATH
    );

    //inspect buttons
    Rectangle bodyInspectButton = new Rectangle(
            BODY_BUTTON_X,
            BUTTON_Y,
            BUTTON_SIZE,
            BUTTON_SIZE,
            BUTTON_INSPECTION_COLOR,
            null
    );
    Rectangle temperatureInspectButton = new Rectangle(
            TEXTURE_X,
            TEXTURE_Y,
            TEXTURE_WIDTH,
            TEXTURE_HEIGHT,
            BUTTON_INSPECTION_COLOR,
            BUTTON_TEMPERATURE_INSPECTION_FILEPATH
    );
    Rectangle eyesInspectButton = new Rectangle(
            TEXTURE_X,
            TEXTURE_Y,
            TEXTURE_WIDTH,
            TEXTURE_HEIGHT,
            BUTTON_INSPECTION_COLOR,
            BUTTON_EYE_INSPECTION_FILEPATH);

    //accept and decline buttons
    Rectangle acceptButton = new Rectangle(
            ACCEPT_BUTTON_X,
            BUTTON_Y,
            BUTTON_SIZE,
            BUTTON_SIZE,
            ACCEPT_BUTTON_COLOR,
            null
    );
    Rectangle declineButton = new Rectangle(
            DECLINE_BUTTON_X,
            BUTTON_Y,
            BUTTON_SIZE,
            BUTTON_SIZE,
            DECLINE_BUTTON_COLOR,
            null
    );

    //NPC
    NPCPosition NPCPosition = new NPCPosition(300, 100, 200, 400);
    NPCManager npcManager;
    NPC currentNPC;

    //inspection
    BodyInspection bodyInspection;
    EyesInspection eyesInspection;
    TemperatureInspection temperatureInspection;

    InterfaceStateMachine interfaceStateMachine;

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
        DMW.draw(new DrawingMainWindowContext(
                getWorldWidth(),
                getWorldHeight(),
                background,
                mainTable,
                bodyInspectButton,
                temperatureInspectButton,
                eyesInspectButton,
                acceptButton,
                declineButton,
                NPCPosition,
                currentNPC
        ));

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)) {
            //now, there is no functionality related to sorting people to accept or decline, only changing NPCs
            if (
                    (mouseX >= acceptButton.x && mouseX <= acceptButton.x + acceptButton.width) &&
                    (mouseY >= acceptButton.y && mouseY <= acceptButton.y + acceptButton.height)
            ){
                if (npcManager.changeCurrentNPCindex()) {
                    currentNPC = npcManager.getCurrentNPC();
                    bodyInspection.resetInspection();
                    temperatureInspection.resetInspection();
                    eyesInspection.resetInspection();
                }
            } else if (
                    (mouseX >= declineButton.x && mouseX <= declineButton.x + declineButton.width) &&
                    (mouseY >= declineButton.y && mouseY <= declineButton.y + declineButton.height)
            ){
                if (npcManager.changeCurrentNPCindex()) {
                    currentNPC = npcManager.getCurrentNPC();
                    bodyInspection.resetInspection();
                    temperatureInspection.resetInspection();
                    eyesInspection.resetInspection();
                }
                //inspection buttons
            } else if (
                    (mouseX >= bodyInspectButton.x && mouseX <= bodyInspectButton.x + bodyInspectButton.width) &&
                    (mouseY >= bodyInspectButton.y && mouseY <= bodyInspectButton.y + bodyInspectButton.height)
            ){
                interfaceStateMachine.openBodyInspection(bodyInspection, npcManager);
            }else if (
                    (mouseX >= TEMPERATURE_BUTTON_X && mouseX <= TEMPERATURE_BUTTON_X + BUTTON_SIZE) &&
                    (mouseY >= BUTTON_Y && mouseY <= BUTTON_Y + BUTTON_SIZE)
            ){
                interfaceStateMachine.openTemperatureInspection(temperatureInspection, npcManager);
            }else if (
                    (mouseX >= EYES_BUTTON_X && mouseX <= EYES_BUTTON_X + BUTTON_SIZE) &&
                    (mouseY >= BUTTON_Y && mouseY <= BUTTON_Y + BUTTON_SIZE)
            ){
                interfaceStateMachine.openEyesInspection(eyesInspection, npcManager);
            }
        }
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}