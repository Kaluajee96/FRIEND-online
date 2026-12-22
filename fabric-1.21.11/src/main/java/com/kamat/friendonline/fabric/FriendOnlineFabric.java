package com.kamat.friendonline.fabric;

import com.kamat.friendonline.ServiceClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FriendOnlineFabric implements ClientModInitializer {
    public static final ServiceClient SERVICE = new ServiceClient(
        System.getProperty("friendonline.url", "https://YOUR-FRIEND-ONLINE-SERVER.example"));

    @Override public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof TitleScreen) {
                screen.addDrawableChild(ButtonWidget.builder(Text.literal("FRIEND online"),
                    button -> client.setScreen(new FriendsScreen(screen)))
                    .dimensions(scaledWidth / 2 - 100, scaledHeight / 4 + 96, 200, 20).build());
            }
        });
    }

    private static final class FriendsScreen extends Screen {
        private final Screen parent;
        private String status = "Refresh to load friends";
        private FriendsScreen(Screen parent) { super(Text.literal("FRIEND online")); this.parent = parent; }

        @Override protected void init() {
            int cx = width / 2;
            addDrawableChild(ButtonWidget.builder(Text.literal("Refresh"), b -> {
                status = "Connecting...";
                SERVICE.getFriends().whenComplete((body, error) ->
                    status = error == null ? body : "Service unavailable: configure backend URL");
            }).dimensions(cx - 100, height / 2 - 10, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Back"),
                b -> client.setScreen(parent)).dimensions(cx - 100, height / 2 + 20, 200, 20).build());
        }

        @Override public void render(net.minecraft.client.gui.DrawContext context,
                int mouseX, int mouseY, float delta) {
            renderBackground(context, mouseX, mouseY, delta);
            context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 40, 0xFFFFFF);
            String shown = status.length() > 90 ? status.substring(0, 90) : status;
            context.drawCenteredTextWithShadow(textRenderer, Text.literal(shown),
                    width / 2, height / 2 - 35, 0xAADDFF);
            super.render(context, mouseX, mouseY, delta);
        }
    }
}
