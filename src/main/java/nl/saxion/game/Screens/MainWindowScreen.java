package nl.saxion.game.Screens;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Managers.RandomColorMananger;
import nl.saxion.game.Objects.Button;
import nl.saxion.game.Objects.MainTable;
import nl.saxion.game.Objects.NPC;
import nl.saxion.game.Objects.NPCPosition;
import nl.saxion.game.Screens.Inspect.BodyInspection;
import nl.saxion.game.Screens.Inspect.Inspect;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class MainWindowScreen extends ScalableGameScreen {

    public MainWindowScreen() throws FileNotFoundException {
        super(1280, 720);
    }

    //main table
    MainTable mainTable = new MainTable();

    public final float MAIN_TABLE_WIDTH = getWorldWidth();
    public final float MAIN_TABLE_HEIGHT = (float) (getWorldHeight()/2.5);
    public final float MAIN_TABLE_X = 0;
    public final float MAIN_TABLE_Y = 0;
    public final String MAIN_TABLE_COLOR = "gray-600"; //for placeholder

    //inspect buttons
    Button bodyInspectButton = new Button();
    Button temperatureInspectButton = new Button();
    Button eyesInspectButton = new Button();

    public final float BODY_BUTTON_X = 700;
    public final float TEMPERATURE_BUTTON_X = 900;
    public final float EYES_BUTTON_X = 1100;

    public final float ACCEPT_BUTTON_X = 100;
    public final float DECLINE_BUTTON_X = 300;

    //accept and decline buttons
    Button acceptButton = new Button();
    Button declineButton = new Button();

    public final float BUTTON_Y = 100;
    public final float BUTTON_SIZE = 100;
    public final String BUTTON_INSPECTION_COLOR = "sky-500";

    //NPC
    NPCPosition NPCPosition = new NPCPosition();
    NPCManager npcManager = new NPCManager();
    NPC currentNPC;
    RandomColorMananger RCM = new RandomColorMananger();

    //inspection
    BodyInspection bodyInspection = new BodyInspection();

    @Override
    public void show() {
        GameApp.addFont("basic", "fonts/basic.ttf", 100); //add fonts

        mainTable.x = MAIN_TABLE_X;
        mainTable.y = MAIN_TABLE_Y;
        mainTable.width = MAIN_TABLE_WIDTH;
        mainTable.height = MAIN_TABLE_HEIGHT;
        mainTable.color = MAIN_TABLE_COLOR;

        //inspect buttons
        bodyInspectButton.x = BODY_BUTTON_X;
        temperatureInspectButton.x = TEMPERATURE_BUTTON_X;
        eyesInspectButton.x = EYES_BUTTON_X;

        bodyInspectButton.y = BUTTON_Y;
        temperatureInspectButton.y = BUTTON_Y;
        eyesInspectButton.y = BUTTON_Y;

        bodyInspectButton.color = BUTTON_INSPECTION_COLOR;
        temperatureInspectButton.color = BUTTON_INSPECTION_COLOR;
        eyesInspectButton.color = BUTTON_INSPECTION_COLOR;

        bodyInspectButton.width = BUTTON_SIZE;
        temperatureInspectButton.width = BUTTON_SIZE;
        eyesInspectButton.width = BUTTON_SIZE;

        bodyInspectButton.height = BUTTON_SIZE;
        temperatureInspectButton.height = BUTTON_SIZE;
        eyesInspectButton.height = BUTTON_SIZE;

        //accept and decline buttons
        acceptButton.x = ACCEPT_BUTTON_X;
        declineButton.x = DECLINE_BUTTON_X;

        acceptButton.y = BUTTON_Y;
        declineButton.y = BUTTON_Y;

        acceptButton.color = "green-500";
        declineButton.color = "red-500";

        acceptButton.width = BUTTON_SIZE;
        declineButton.width = BUTTON_SIZE;

        acceptButton.height = BUTTON_SIZE;
        declineButton.height = BUTTON_SIZE;

        //NPC
        NPCPosition.x = 100;
        NPCPosition.y = 200;
        NPCPosition.width = 300;
        NPCPosition.height = 400;
        NPCPosition.color = RCM.getRandomColor();

        currentNPC = npcManager.getCurrentNPC();
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        /*if (GameApp.isKeyJustPressed(Input.Keys.ENTER)){ //now we can change npc only with ENTER
            if (npcManager.changeCurrentNPCindex()){
                NPCPosition.color = RCM.getRandomColor(); //color is used to show that npc is changed
                currentNPC = npcManager.getCurrentNPC();
                npcManager.show();
            }
        }*/

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)){
            float mouseX = getMouseX();
            float mouseY = getMouseY();
            System.out.println("mouse x-coordinate: " + mouseX);
            System.out.println("mouse y-coordinate: " + mouseY);


            //now, there is no functionality related to sorting people to accept or decline, only changing NPCs
            if ((mouseX >= acceptButton.x && mouseX <= acceptButton.x + acceptButton.width) && (mouseY >= acceptButton.y && mouseY <= acceptButton.y + acceptButton.height)){
                if (npcManager.changeCurrentNPCindex()){
                    NPCPosition.color = RCM.getRandomColor(); //color is used to show that npc is changed
                    currentNPC = npcManager.getCurrentNPC();
                    npcManager.show();
                }
            }else if ((mouseX >= declineButton.x && mouseX <= declineButton.x + declineButton.width) && (mouseY >= declineButton.y && mouseY <= declineButton.y + declineButton.height)){
                if (npcManager.changeCurrentNPCindex()){
                    NPCPosition.color = RCM.getRandomColor(); //color is used to show that npc is changed
                    currentNPC = npcManager.getCurrentNPC();
                    npcManager.show();
                }
                //inspection buttons
            }else if ((mouseX >= bodyInspectButton.x && mouseX <= bodyInspectButton.x + bodyInspectButton.width) && (mouseY >= bodyInspectButton.y && mouseY <= bodyInspectButton.y + bodyInspectButton.height)){
                System.out.println("body inspection is open");
                //bodyInspection.startBodyInspection();
            }else if ((mouseX >= temperatureInspectButton.x && mouseX <= temperatureInspectButton.x + temperatureInspectButton.width) && (mouseY >= temperatureInspectButton.y && mouseY <= temperatureInspectButton.y + temperatureInspectButton.height)){
                System.out.println("temperature inspection is open");
            }else if ((mouseX >= eyesInspectButton.x && mouseX <= eyesInspectButton.x + eyesInspectButton.width) && (mouseY >= eyesInspectButton.y && mouseY <= eyesInspectButton.y + eyesInspectButton.height)){
                System.out.println("eyes inspection is open");
            }

        }

        GameApp.clearScreen("black");
        DrawMainWindow DMW = new DrawMainWindow();
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight(), mainTable, bodyInspectButton, temperatureInspectButton, eyesInspectButton, acceptButton, declineButton, NPCPosition, currentNPC));
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
