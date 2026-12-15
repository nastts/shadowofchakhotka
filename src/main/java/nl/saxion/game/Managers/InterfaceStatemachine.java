package nl.saxion.game.Managers;

import com.badlogic.gdx.Input;
import nl.saxion.gameapp.GameApp;
import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.game.DrawingClasses.DrawMainMenu;
import nl.saxion.game.Objects.MainMenuButton;

import java.io.FileNotFoundException;

public class InterfaceStatemachine {
/*
    MainMenuButton start_button = new MainMenuButton();
    MainMenuButton settings_button = new MainMenuButton();
    MainMenuButton exit_button = new MainMenuButton();

    public static final int RECTANGLE_BUTTON_WIDTH = 475;
    public static final int RECTANGLE_BUTTON_HEIGHT = 80;
    public final float RECTANGLE_BUTTON_X = getWorldWidth()/2 - getWorldHeight()/3;

    start_button.width = RECTANGLE_BUTTON_WIDTH;
    start_button.height = RECTANGLE_BUTTON_HEIGHT;

    settings_button.width = RECTANGLE_BUTTON_WIDTH;
    settings_button.height = RECTANGLE_BUTTON_HEIGHT;

    exit_button.width = RECTANGLE_BUTTON_WIDTH;
    exit_button.height = RECTANGLE_BUTTON_HEIGHT;

    start_button.x = RECTANGLE_BUTTON_X;
    settings_button.x = RECTANGLE_BUTTON_X;
    exit_button.x = RECTANGLE_BUTTON_X;

    start_button.y = getWorldHeight() - 340;
    settings_button.y = getWorldHeight() - 440;
    exit_button.y = getWorldHeight() - 540;

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)){
        float mouseX = getMouseX();
        float mouseY = getMouseY();
        */
}

enum GameState{

    STARTGAME{
        public boolean startGame(){
            if(GameApp.getCurrentScreenName().equals("MainMenuScreen")) //&& //mouseX >= start_button.x && mouseX <= start_button.x + start_button.width) && (mouseY >= start_button.y && mouseY <= start_button.y + start_button.height))){
                GameApp.switchScreen("YourGameScreen");
                return true;
            }
            return false;
        }
    },

    PAUSEGAME{
        /*public boolean pauseGame(){
            if(GameApp.getCurrentScreenName().equals("YourGameScreen") && GameApp.isButtonPressed){
                GameApp.switchScreen("YourGameScreen");
                return true;
            }
            return false;
        }*/
        },

    EXITGAME{
        public void exitGame(){
            if({
            GameApp.quit();}
        }
    },

    EXITTOMENU{
      public boolean exitToMenu(){
          if(GameApp.getCurrentScreenName().equals("YourGameScreen") /* && GameApp.isKeyJustPressed()*/){
              GameApp.switchScreen("YourGameScreen");
          }
          return true;
      }
    },

    TALKTONPC{
        /*public boolean talkToNPC(){
            if(GameApp.getCurrentScreenName().equals("YourGameScreen") && GameApp.isButtonPressed){
                GameApp.switchScreen("YourGameScreen");
            }
            return true;
        }*/
    },

    INSPECTNPCTEMPERATURE{
        /*public boolean InspectNPCTEMPERATURE(){
            if(GameApp.getCurrentScreenName().equals("YourGameScreen") && GameApp.isButtonPressed){
                GameApp.switchScreen("YourGameScreen");
            }
            return true;
        }*/
    },

    INSPECTNPCEYES{
        /*public boolean InspectNPCEyes(){
            if(GameApp.getCurrentScreenName().equals("YourGameScreen") && GameApp.isButtonPressed){
                GameApp.switchScreen("YourGameScreen");
            }
            return true;
        }*/
    },

    INSPECTNPCNECK{
        /*public boolean InspectNPCNECK(){
            if(GameApp.getCurrentScreenName().equals("YourGameScreen") && GameApp.isButtonPressed){
                GameApp.switchScreen("YourGameScreen");
            }
            return true;
        }*/
    },

    CONTINUETONEXTDAY{

    },

    OPENSETTINGS{

    }





}
