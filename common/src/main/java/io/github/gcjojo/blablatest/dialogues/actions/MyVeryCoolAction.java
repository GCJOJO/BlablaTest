package io.github.gcjojo.blablatest.dialogues.actions;

import com.google.gson.JsonObject;
import io.github.gcjojo.blablalib.dialogues.DialogueAction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class MyVeryCoolAction extends DialogueAction {
    private int ticks = 0;
    private int counter;

    public MyVeryCoolAction() {
        this.counter = 0;
    }

    public MyVeryCoolAction(JsonObject object) {
        this.counter = 0;
        if(object.has("start"))
            this.counter = object.get("start").getAsInt();
    }

    @Override
    public void step() {
        this.ticks++;
        if(this.ticks >= 20) {
            this.counter++;
            this.ticks = 0;
        }
    }

    @Override
    public void draw(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
    {
        int x = (int)(screen.width / 2.0f);
        int y = (int)(screen.height / 2.0f);
        graphics.drawCenteredString(Minecraft.getInstance().font, "Counter : %s".formatted(counter), x, y, 0xFFFFFFFF);
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button) { }

    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) { screen.queueAdvanceDialogue(); }

    @Override
    public boolean isBlocking() { return true; }

    @Override
    public boolean isSkippable() { return false; }
}
