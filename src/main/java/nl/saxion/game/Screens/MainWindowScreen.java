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
    Rectangle mainTable = new Rectangle(MAIN_TABLE_X, MAIN_TABLE_Y, MAIN_TABLE_WIDTH, MAIN_TABLE_HEIGHT, MAIN_TABLE_COLOR);

    //inspect buttons
    Rectangle bodyInspectRectangle = new Rectangle(BODY_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, BUTTON_INSPECTION_COLOR);
    Rectangle temperatureInspectRectangle = new Rectangle(TEMPERATURE_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, BUTTON_INSPECTION_COLOR);
    Rectangle eyesInspectRectangle = new Rectangle(EYES_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, BUTTON_INSPECTION_COLOR);

    //accept and decline buttons
    Rectangle acceptRectangle = new Rectangle(ACCEPT_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, ACCEPT_BUTTON_COLOR);
    Rectangle declineRectangle = new Rectangle(DECLINE_BUTTON_X, BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE, DECLINE_BUTTON_COLOR);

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
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight(), mainTable, bodyInspectRectangle, temperatureInspectRectangle, eyesInspectRectangle, acceptRectangle, declineRectangle, NPCPosition, currentNPC));

        GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", npcManager.getCurrentNPC().getName(), getWorldWidth()/2, getWorldHeight() - 200, "white");
        GameApp.drawTextCentered("basic", npcManager.getCurrentNPC().getGender(), getWorldWidth()/2, getWorldHeight() - 300, "white");
        GameApp.endSpriteRendering();

        //check if the cursor is hovering
        if ((mouseX >= bodyInspectRectangle.x && mouseX <= bodyInspectRectangle.x + bodyInspectRectangle.width) && (mouseY >= bodyInspectRectangle.y && mouseY <= bodyInspectRectangle.y + bodyInspectRectangle.height)) {
            bodyInspectRectangle.color = BUTTON_INSPECTION_COLOR_HOVERED;
        } else if ((mouseX >= temperatureInspectRectangle.x && mouseX <= temperatureInspectRectangle.x + temperatureInspectRectangle.width) && (mouseY >= temperatureInspectRectangle.y && mouseY <= temperatureInspectRectangle.y + temperatureInspectRectangle.height)) {
            temperatureInspectRectangle.color = BUTTON_INSPECTION_COLOR_HOVERED;
        } else if ((mouseX >= eyesInspectRectangle.x && mouseX <= eyesInspectRectangle.x + eyesInspectRectangle.width) && (mouseY >= eyesInspectRectangle.y && mouseY <= eyesInspectRectangle.y + eyesInspectRectangle.height)) {
            eyesInspectRectangle.color = BUTTON_INSPECTION_COLOR_HOVERED;
        } else if ((mouseX >= acceptRectangle.x && mouseX <= acceptRectangle.x + acceptRectangle.width) && (mouseY >= acceptRectangle.y && mouseY <= acceptRectangle.y + acceptRectangle.height)) {
            acceptRectangle.color = ACCEPT_BUTTON_COLOR_HOVERED;
        } else if ((mouseX >= declineRectangle.x && mouseX <= declineRectangle.x + declineRectangle.width) && (mouseY >= declineRectangle.y && mouseY <= declineRectangle.y + declineRectangle.height)) {
            declineRectangle.color = DECLINE_BUTTON_COLOR_HOVERED;
        } else {
            bodyInspectRectangle.color = BUTTON_INSPECTION_COLOR;
            temperatureInspectRectangle.color = BUTTON_INSPECTION_COLOR;
            eyesInspectRectangle.color = BUTTON_INSPECTION_COLOR;
            acceptRectangle.color = ACCEPT_BUTTON_COLOR;
            declineRectangle.color = DECLINE_BUTTON_COLOR;
        }

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)) {
            //now, there is no functionality related to sorting people to accept or decline, only changing NPCs
            if ((mouseX >= acceptRectangle.x && mouseX <= acceptRectangle.x + acceptRectangle.width) && (mouseY >= acceptRectangle.y && mouseY <= acceptRectangle.y + acceptRectangle.height)) {
                if (npcManager.changeCurrentNPCindex()) {
                    currentNPC = npcManager.getCurrentNPC();

                    bodyInspection.resetInspection();
                    temperatureInspection.resetInspection();
                    eyesInspection.resetInspection();

                    npcManager.show();
                }
            } else if ((mouseX >= declineRectangle.x && mouseX <= declineRectangle.x + declineRectangle.width) && (mouseY >= declineRectangle.y && mouseY <= declineRectangle.y + declineRectangle.height)) {
                if (npcManager.changeCurrentNPCindex()) {

                    currentNPC = npcManager.getCurrentNPC();

                    bodyInspection.resetInspection();
                    temperatureInspection.resetInspection();
                    eyesInspection.resetInspection();

                    npcManager.show();
                }
                //inspection buttons
            } else if ((mouseX >= bodyInspectRectangle.x && mouseX <= bodyInspectRectangle.x + bodyInspectRectangle.width) && (mouseY >= bodyInspectRectangle.y && mouseY <= bodyInspectRectangle.y + bodyInspectRectangle.height)) {
                bodyInspection.startBodyInspection();
            }else if ((mouseX >= temperatureInspectRectangle.x && mouseX <= temperatureInspectRectangle.x + temperatureInspectRectangle.width) && (mouseY >= temperatureInspectRectangle.y && mouseY <= temperatureInspectRectangle.y + temperatureInspectRectangle.height)) {
                temperatureInspection.startTemperatureInspection(npcManager);
            }else if ((mouseX >= eyesInspectRectangle.x && mouseX <= eyesInspectRectangle.x + eyesInspectRectangle.width) && (mouseY >= eyesInspectRectangle.y && mouseY <= eyesInspectRectangle.y + eyesInspectRectangle.height)) {
                eyesInspection.startEyesInspection();
            }
        }
    }


    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}