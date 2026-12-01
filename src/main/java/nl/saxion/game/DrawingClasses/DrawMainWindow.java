package nl.saxion.game.DrawingClasses;


import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.gameapp.GameApp;

public class DrawMainWindow extends DrawTemplate<DrawingMainWindowContext> {
    public void draw(DrawingMainWindowContext context){
        layerOne(context);
        layerTwo(context);
        layerThree(context);
    }

    private void layerOne(DrawingMainWindowContext context){
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.NPPosition.x, context.NPPosition.y, context.NPPosition.width, context.NPPosition.height, context.NPPosition.color);
        GameApp.endShapeRendering();
    }



    private void layerTwo(DrawingMainWindowContext context){
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.mainTable.x, context.mainTable.y, context.mainTable.width, context.mainTable.height, context.mainTable.color);
        GameApp.endShapeRendering();
    }



    private void layerThree(DrawingMainWindowContext context){
        GameApp.startShapeRenderingFilled();
        //inspect buttons
        GameApp.drawRect(context.bodyInspectButton.x, context.bodyInspectButton.y, context.bodyInspectButton.width, context.bodyInspectButton.height, context.bodyInspectButton.color);
        GameApp.drawRect(context.temperatureInspectButton.x, context.temperatureInspectButton.y, context.temperatureInspectButton.width, context.temperatureInspectButton.height, context.temperatureInspectButton.color);
        GameApp.drawRect(context.eyesInspectButton.x, context.eyesInspectButton.y, context.eyesInspectButton.width, context.eyesInspectButton.height, context.eyesInspectButton.color);

        //accept and decline buttons
        GameApp.drawRect(context.acceptButton.x, context.acceptButton.y, context.acceptButton.width, context.acceptButton.height, context.acceptButton.color);
        GameApp.drawRect(context.declineButton.x, context.declineButton.y, context.declineButton.width, context.declineButton.height, context.declineButton.color);

        GameApp.endShapeRendering();
    }
}
