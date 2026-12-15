package nl.saxion.game.DrawingClasses;


import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.Screens.Inspect.BodyInspection;
import nl.saxion.game.Screens.Inspect.EyesInspection;
import nl.saxion.game.Screens.Inspect.TemperatureInspection;
import nl.saxion.gameapp.GameApp;

public class DrawMainWindow extends DrawTemplate<DrawingMainWindowContext> {
    BodyInspection bodyInspection;
    TemperatureInspection temperatureInspection;
    EyesInspection eyesInspection;

    public DrawMainWindow(BodyInspection bodyInspection, TemperatureInspection temperatureInspection, EyesInspection eyesInspection) {
        this.bodyInspection = bodyInspection;
        this.temperatureInspection = temperatureInspection;
        this.eyesInspection = eyesInspection;

    }

    public void draw(DrawingMainWindowContext context) {
        backgroundLayer(context);
        NPCLayer(context);
        tableLayer(context);
        buttonLayer(context);
    }


    private void backgroundLayer(DrawingMainWindowContext context) {
        GameApp.startSpriteRendering();
        GameApp.drawTexture("background", context.background.x, context.background.y, context.background.width, context.background.height);
        GameApp.endSpriteRendering();
    }

    private void NPCLayer(DrawingMainWindowContext context) {
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.NPPosition.x, context.NPPosition.y, context.NPPosition.width, context.NPPosition.height, context.NPPosition.color);
        GameApp.endShapeRendering();
    }


    private void tableLayer(DrawingMainWindowContext context) {
        GameApp.startSpriteRendering();
        GameApp.drawTexture("mainWindow", context.mainTable.x, context.mainTable.y, context.mainTable.width, context.mainTable.height);
        GameApp.endSpriteRendering();
    }

    private void buttonLayer(DrawingMainWindowContext context) {
        //inspect buttons
        if (!bodyInspection.isUsed) {
            GameApp.startShapeRenderingFilled();
            GameApp.drawRect(context.bodyInspectButton.x, context.bodyInspectButton.y, context.bodyInspectButton.width, context.bodyInspectButton.height, context.bodyInspectButton.color);
            GameApp.endShapeRendering();
        }
        if (!temperatureInspection.isUsed) {
            GameApp.startSpriteRendering();
            GameApp.drawTexture("temperatureButton", context.temperatureInspectButton.x, context.temperatureInspectButton.y, context.temperatureInspectButton.width, context.temperatureInspectButton.height);
            GameApp.endSpriteRendering();
        }
        if (!eyesInspection.isUsed) {
            GameApp.startSpriteRendering();
            GameApp.drawTexture("eyeButton", context.eyesInspectButton.x, context.eyesInspectButton.y, context.eyesInspectButton.width, context.eyesInspectButton.height);
            GameApp.endSpriteRendering();
        }
        GameApp.startShapeRenderingFilled();
        //accept and decline buttons
        GameApp.drawRect(context.acceptButton.x, context.acceptButton.y, context.acceptButton.width, context.acceptButton.height, context.acceptButton.color);
        GameApp.drawRect(context.declineButton.x, context.declineButton.y, context.declineButton.width, context.declineButton.height, context.declineButton.color);
        GameApp.endShapeRendering();
    }
}
