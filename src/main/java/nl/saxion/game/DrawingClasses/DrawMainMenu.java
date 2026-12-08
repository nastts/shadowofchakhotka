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

        GameApp.drawRect(context.start_rectangle.x, context.start_rectangle.y, context.start_rectangle.width, context.start_rectangle.height, context.start_rectangle.color);
        GameApp.drawRect(context.settings_rectangle.x, context.settings_rectangle.y, context.settings_rectangle.width, context.settings_rectangle.height, context.settings_rectangle.color);
        GameApp.drawRect(context.exit_rectangle.x, context.exit_rectangle.y, context.exit_rectangle.width, context.exit_rectangle.height, context.exit_rectangle.color);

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
