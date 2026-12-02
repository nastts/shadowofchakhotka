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

        GameApp.drawRect(context.start_button.x, context.start_button.y, context.start_button.width, context.start_button.height, context.start_button.color);
        GameApp.drawRect(context.settings_button.x, context.settings_button.y, context.settings_button.width, context.settings_button.height, context.settings_button.color);
        GameApp.drawRect(context.exit_button.x, context.exit_button.y, context.exit_button.width, context.exit_button.height, context.exit_button.color);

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
