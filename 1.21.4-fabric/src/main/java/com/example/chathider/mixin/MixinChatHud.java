package com.example.chathider.mixin;

import com.example.chathider.ChatHiderMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public class MixinChatHud {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void onRenderChat(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (ChatHiderMod.isChatHidden && !(client.currentScreen instanceof ChatScreen)) {
            ci.cancel();
        }
    }
}