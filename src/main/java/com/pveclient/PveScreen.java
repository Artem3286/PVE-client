package com.pveclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PveScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 180;

    public PveScreen() {
        super(Text.literal("PVE Client"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Тёмный полупрозрачный фон
        context.fill(0, 0, this.width, this.height, 0xAA000000);

        int x = (this.width - PANEL_WIDTH) / 2;
        int y = (this.height - PANEL_HEIGHT) / 2;

        // Панель
        context.fill(x, y, x + PANEL_WIDTH, y + PANEL_HEIGHT, 0xDD111111);

        // Обводка
        context.fill(x, y, x + PANEL_WIDTH, y + 1, PveClient.outlineColor);
        context.fill(x, y + PANEL_HEIGHT - 1, x + PANEL_WIDTH, y + PANEL_HEIGHT, PveClient.outlineColor);
        context.fill(x, y, x + 1, y + PANEL_HEIGHT, PveClient.outlineColor);
        context.fill(x + PANEL_WIDTH - 1, y, x + PANEL_WIDTH, y + PANEL_HEIGHT, PveClient.outlineColor);

        // Заголовок
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, y + 8, 0xFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    protected void init() {
        int x = (this.width - PANEL_WIDTH) / 2;
        int y = (this.height - PANEL_HEIGHT) / 2;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), button -> this.close())
                .dimensions(x + 60, y + PANEL_HEIGHT - 30, 100, 20)
                .build());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
