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
    public DrawMainWindow(BodyInspection bodyInspection, TemperatureInspection temperatureInspection, EyesInspection eyesInspection){
        this.bodyInspection = bodyInspection;
        this.temperatureInspection = temperatureInspection;
        this.eyesInspection = eyesInspection;

    }
    public void draw(DrawingMainWindowContext context){
        NPCLayer(context);
        tableLayer(context);
        buttonLayer(context);
    }

    private void NPCLayer(DrawingMainWindowContext context){
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.NPPosition.x, context.NPPosition.y, context.NPPosition.width, context.NPPosition.height, context.NPPosition.color);
        GameApp.endShapeRendering();
    }



    private void tableLayer(DrawingMainWindowContext context){
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.mainTable.x, context.mainTable.y, context.mainTable.width, context.mainTable.height, context.mainTable.color);
        GameApp.endShapeRendering();
    }

    private void buttonLayer(DrawingMainWindowContext context){
        GameApp.startShapeRenderingFilled();
        //inspect buttons
        if (!bodyInspection.isUsed){
            GameApp.drawRect(context.bodyInspectRectangle.x, context.bodyInspectRectangle.y, context.bodyInspectRectangle.width, context.bodyInspectRectangle.height, context.bodyInspectRectangle.color);
        }
        if (!temperatureInspection.isUsed){
            GameApp.drawRect(context.temperatureInspectRectangle.x, context.temperatureInspectRectangle.y, context.temperatureInspectRectangle.width, context.temperatureInspectRectangle.height, context.temperatureInspectRectangle.color);
        }
        if (!eyesInspection.isUsed){
            GameApp.drawRect(context.eyesInspectRectangle.x, context.eyesInspectRectangle.y, context.eyesInspectRectangle.width, context.eyesInspectRectangle.height, context.eyesInspectRectangle.color);
        }

        //accept and decline buttons
        GameApp.drawRect(context.acceptRectangle.x, context.acceptRectangle.y, context.acceptRectangle.width, context.acceptRectangle.height, context.acceptRectangle.color);
        GameApp.drawRect(context.declineRectangle.x, context.declineRectangle.y, context.declineRectangle.width, context.declineRectangle.height, context.declineRectangle.color);

        GameApp.endShapeRendering();
    }
}
