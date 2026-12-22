package com.kamat.friendonline.forge;

import com.kamat.friendonline.ServiceClient;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

@Mod("friendonline")
public class FriendOnlineForge {
    public FriendOnlineForge() { MinecraftForge.EVENT_BUS.register(ClientEvents.class); }

    @Mod.EventBusSubscriber(modid = "friendonline", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ClientEvents {
        public static final ServiceClient SERVICE = new ServiceClient(
            System.getProperty("friendonline.url", "https://YOUR-FRIEND-ONLINE-SERVER.example"));
        @SubscribeEvent public static void onScreenInit(ScreenEvent.Init.Post event) {
            if (event.getScreen() instanceof TitleScreen) {
                Screen screen = event.getScreen();
                event.addListener(Button.builder(Component.literal("FRIEND online"), b ->
                    net.minecraft.client.Minecraft.getInstance().setScreen(new FriendsScreen(screen)))
                    .bounds(screen.width / 2 - 100, screen.height / 4 + 96, 200, 20).build());
            }
        }
    }
    private static class FriendsScreen extends Screen {
        private final Screen parent;
        private String status = "Refresh to load friends";
        protected FriendsScreen(Screen parent) { super(Component.literal("FRIEND online")); this.parent = parent; }
        @Override protected void init() {
            int cx = width / 2;
            addRenderableWidget(Button.builder(Component.literal("Refresh"), b -> {
                status = "Connecting...";
                ClientEvents.SERVICE.getFriends().whenComplete((body, error) ->
                    status = error == null ? body : "Service unavailable: configure backend URL");
            }).bounds(cx - 100, height / 2 - 10, 200, 20).build());
            addRenderableWidget(Button.builder(Component.literal("Back"), b ->
                net.minecraft.client.Minecraft.getInstance().setScreen(parent))
                .bounds(cx - 100, height / 2 + 20, 200, 20).build());
        }
        @Override public void render(net.minecraft.client.gui.GuiGraphics g, int mouseX, int mouseY, float partialTick) {
            renderBackground(g);
            g.drawCenteredString(font, title, width / 2, 40, 0xFFFFFF);
            String shown = status.length() > 90 ? status.substring(0, 90) : status;
            g.drawCenteredString(font, shown, width / 2, height / 2 - 35, 0xAADDFF);
            super.render(g, mouseX, mouseY, partialTick);
        }
    }
}
