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

    // В 1.21.x метод render обычно принимает DrawContext (или MatrixStack) и тик
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void onRenderChat(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        // Если чат скрыт и мы НЕ вводим сообщение (не открыт ChatScreen) — отменяем рендер
        if (ChatHiderMod.isChatHidden && !(client.currentScreen instanceof ChatScreen)) {
            ci.cancel();
        }
    }
}