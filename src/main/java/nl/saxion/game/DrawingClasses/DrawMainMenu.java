package nl.saxion.game.DrawingClasses;

import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.gameapp.GameApp;

public class DrawMainMenu extends DrawManager<DrawingMenuContext> {
  public void draw(DrawingMenuContext context){
        layerOne(context);
        layerTwo(context);
        layerThree(context);
    }

    private void layerOne(DrawingMenuContext context){
        /*GameApp.clearScreen("black");
        GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", "Start Game (press enter)", context.worldWidth/2, context.worldHeight/2, "amber-500");
        GameApp.endSpriteRendering();*/

        GameApp.clearScreen("black");

        GameApp.enableTransparency();

        GameApp.startShapeRenderingFilled();

        GameApp.drawRect(context.start_button.x, context.start_button.y, context.start_button.width, context.start_button.height, "invisibleColor");
        GameApp.drawRect(context.settings_button.x, context.settings_button.y, context.settings_button.width, context.settings_button.height, "invisibleColor");
        GameApp.drawRect(context.exit_button.x, context.exit_button.y, context.exit_button.width, context.exit_button.height, "invisibleColor");

        GameApp.endShapeRendering();
    }
    private void layerTwo(DrawingMenuContext context){
        GameApp.startSpriteRendering();

        GameApp.drawTextCentered("basic", "Shadow of Chakhotka", context.worldWidth/2, context.worldHeight - 200, "red-800");
        GameApp.drawTextCentered("basic", "Start game", context.worldWidth/2,  context.worldHeight - 300, "white");
        GameApp.drawTextCentered("basic", "Settings", context.worldWidth/2, context.worldHeight - 400, "white");
        GameApp.drawTextCentered("basic", "Exit", context.worldWidth/2, context.worldHeight - 500, "white");

        GameApp.endSpriteRendering();
    }
    private void layerThree(DrawingMenuContext context){

    }
}
