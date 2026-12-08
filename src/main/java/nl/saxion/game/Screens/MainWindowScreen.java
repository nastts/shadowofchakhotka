package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Objects.Button;
import nl.saxion.game.Objects.MainTable;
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

    public final float MAIN_TABLE_WIDTH = getWorldWidth();
    public final float MAIN_TABLE_HEIGHT = (float) (getWorldHeight()/2.5);
    public final float MAIN_TABLE_X = 0;
    public final float MAIN_TABLE_Y = 0;
    public final String MAIN_TABLE_COLOR = "gray-600"; //for placeholder

    public final float BODY_BUTTON_X = 700;
    public final float TEMPERATURE_BUTTON_X = 900;
    public final float EYES_BUTTON_X = 1100;

    public final float ACCEPT_BUTTON_X = 100;
    public final float DECLINE_BUTTON_X = 300;
    public final String ACCEPT_BUTTON_COLOR = "red-500";
    public final String ACCEPT_BUTTON_COLOR_HOVERED = "red-700";
    public final String DECLINE_BUTTON_COLOR = "green-500";
    public final String DECLINE_BUTTON_COLOR_HOVERED = "green-700";

    public final float BUTTON_Y = 100;
    public final float BUTTON_SIZE = 100;
    public final String BUTTON_INSPECTION_COLOR = "sky-500";
    public final String BUTTON_INSPECTION_COLOR_HOVERED = "blue-600";

    public final String NPC_COLOR = "orange-100";

    //main table
    MainTable mainTable = new MainTable(MAIN_TABLE_X, MAIN_TABLE_Y, MAIN_TABLE_WIDTH, MAIN_TABLE_HEIGHT, MAIN_TABLE_COLOR);

    //inspect buttons
    Button bodyInspectButton = new Button(BODY_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, BUTTON_INSPECTION_COLOR);
    Button temperatureInspectButton = new Button(TEMPERATURE_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, BUTTON_INSPECTION_COLOR);
    Button eyesInspectButton = new Button(EYES_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, BUTTON_INSPECTION_COLOR);

    //accept and decline buttons
    Button acceptButton = new Button(ACCEPT_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, ACCEPT_BUTTON_COLOR);
    Button declineButton = new Button(DECLINE_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, DECLINE_BUTTON_COLOR);

    //NPC
    NPCPosition NPCPosition = new NPCPosition(100, 200, 300, 400);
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

    }

    @Override
    public void render(float delta) {
        super.render(delta);
        float mouseX = getMouseX();
        float mouseY = getMouseY();
        GameApp.clearScreen("black");

        DrawMainWindow DMW = new DrawMainWindow(bodyInspection, temperatureInspection, eyesInspection);
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight(), mainTable, bodyInspectButton, temperatureInspectButton, eyesInspectButton, acceptButton, declineButton, NPCPosition, currentNPC));

        GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", npcManager.getCurrentNPC().getName(), getWorldWidth()/2, getWorldHeight() - 200, "white");
        GameApp.drawTextCentered("basic", npcManager.getCurrentNPC().getGender(), getWorldWidth()/2, getWorldHeight() - 300, "white");
        //GameApp.drawTextCentered("basic", String.valueOf(npcManager.getCurrentNPC().getTemperature()), getWorldWidth()/2, getWorldHeight() - 400, "white");

        GameApp.endSpriteRendering();
        //check if the cursor is hovering
        if ((mouseX >= bodyInspectButton.x && mouseX <= bodyInspectButton.x + bodyInspectButton.width) && (mouseY >= bodyInspectButton.y && mouseY <= bodyInspectButton.y + bodyInspectButton.height)) {
            bodyInspectButton.color = BUTTON_INSPECTION_COLOR_HOVERED;
        } else if ((mouseX >= temperatureInspectButton.x && mouseX <= temperatureInspectButton.x + temperatureInspectButton.width) && (mouseY >= temperatureInspectButton.y && mouseY <= temperatureInspectButton.y + temperatureInspectButton.height)) {
            temperatureInspectButton.color = BUTTON_INSPECTION_COLOR_HOVERED;
        } else if ((mouseX >= eyesInspectButton.x && mouseX <= eyesInspectButton.x + eyesInspectButton.width) && (mouseY >= eyesInspectButton.y && mouseY <= eyesInspectButton.y + eyesInspectButton.height)) {
            eyesInspectButton.color = BUTTON_INSPECTION_COLOR_HOVERED;
        } else if ((mouseX >= acceptButton.x && mouseX <= acceptButton.x + acceptButton.width) && (mouseY >= acceptButton.y && mouseY <= acceptButton.y + acceptButton.height)) {
            acceptButton.color = ACCEPT_BUTTON_COLOR_HOVERED;
        } else if ((mouseX >= declineButton.x && mouseX <= declineButton.x + declineButton.width) && (mouseY >= declineButton.y && mouseY <= declineButton.y + declineButton.height)) {
            declineButton.color = DECLINE_BUTTON_COLOR_HOVERED;
        } else {
            bodyInspectButton.color = BUTTON_INSPECTION_COLOR;
            temperatureInspectButton.color = BUTTON_INSPECTION_COLOR;
            eyesInspectButton.color = BUTTON_INSPECTION_COLOR;
            acceptButton.color = ACCEPT_BUTTON_COLOR;
            declineButton.color = DECLINE_BUTTON_COLOR;
        }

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
                temperatureInspection.startTemperatureInspection();
            }else if ((mouseX >= eyesInspectButton.x && mouseX <= eyesInspectButton.x + eyesInspectButton.width) && (mouseY >= eyesInspectButton.y && mouseY <= eyesInspectButton.y + eyesInspectButton.height)) {
                eyesInspection.startEyesInspection();
            }
        }

        //for temperature and eyes
        /*if (GameApp.isButtonPressed(Input.Buttons.LEFT)) {
            if ((mouseX >= temperatureInspectButton.x && mouseX <= temperatureInspectButton.x + temperatureInspectButton.width) && (mouseY >= temperatureInspectButton.y && mouseY <= temperatureInspectButton.y + temperatureInspectButton.height)) {
                temperatureInspectButton.x = mouseX - temperatureInspectButton.width / 2;
                temperatureInspectButton.y = mouseY - temperatureInspectButton.height / 2;
                if (temperatureInspectButton.y > getWorldHeight()/1.5) {
                    temperatureInspection.startTemperatureInspection(npcManager, temperatureInspectButton.x + temperatureInspectButton.width / 2, temperatureInspectButton.y + temperatureInspectButton.height / 2);
                }
            }
            if ((mouseX >= eyesInspectButton.x && mouseX <= eyesInspectButton.x + eyesInspectButton.width) && (mouseY >= eyesInspectButton.y && mouseY <= eyesInspectButton.y + eyesInspectButton.height)) {
                eyesInspectButton.x = mouseX - eyesInspectButton.width / 2;
                eyesInspectButton.y = mouseY - eyesInspectButton.height / 2;
                if (eyesInspectButton.y > getWorldHeight()/1.5){
                    eyesInspection.startEyesInspection(NPCPosition);
                }
            }
        }else {
            temperatureInspectButton.x = TEMPERATURE_BUTTON_X;
            temperatureInspectButton.y = BUTTON_Y;

            eyesInspectButton.x = EYES_BUTTON_X;
            eyesInspectButton.y = BUTTON_Y;
            NPCPosition.color = NPC_COLOR;
        }*/
    }


    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}