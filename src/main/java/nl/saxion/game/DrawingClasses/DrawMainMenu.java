package nl.saxion.game.DrawingClasses;

import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.gameapp.GameApp;

public class DrawMainMenu extends DrawTemplate<DrawingMenuContext> {
  public void draw(DrawingMenuContext context){
        layerOne(context);
        layerTwo(context);
        layerThree(context);
    }

    private void layerOne(DrawingMenuContext context){
        GameApp.clearScreen("black");

        GameApp.enableTransparency();

        GameApp.startShapeRenderingFilled();

        GameApp.drawRect(context.startButton.x, context.startButton.y, context.startButton.width, context.startButton.height, context.startButton.color);
        GameApp.drawRect(context.settingsButton.x, context.settingsButton.y, context.settingsButton.width, context.settingsButton.height, context.settingsButton.color);
        GameApp.drawRect(context.exitButton.x, context.exitButton.y, context.exitButton.width, context.exitButton.height, context.exitButton.color);

        GameApp.endShapeRendering();
    }
    private void layerTwo(DrawingMenuContext context){
        GameApp.startSpriteRendering();

        GameApp.drawTextCentered(context.font, "Shadow of Chakhotka", context.worldWidth/2, context.worldHeight - 200, "red-800");
        GameApp.drawTextCentered(context.font, "Start game", context.worldWidth/2,  context.worldHeight - 300, "white");
        GameApp.drawTextCentered(context.font, "Settings", context.worldWidth/2, context.worldHeight - 400, "white");
        GameApp.drawTextCentered(context.font, "Exit", context.worldWidth/2, context.worldHeight - 500, "white");

        GameApp.endSpriteRendering();
    }
    private void layerThree(DrawingMenuContext context){

    }
}
