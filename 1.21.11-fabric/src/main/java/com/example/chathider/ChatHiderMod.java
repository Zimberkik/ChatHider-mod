package com.example.chathider;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

public class ChatHiderMod implements ClientModInitializer {

    public static boolean isChatHidden = false;
    private static KeyBinding toggleKey;
    private static final Properties properties = new Properties();
    private static File configFile;

    @Override
    public void onInitializeClient() {
        // Путь к конфигу: .minecraft/config/chathider.properties
        configFile = FabricLoader.getInstance().getConfigDir().resolve("chathider.properties").toFile();
        loadConfig();

        // Создаем категорию для биндов
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("chathider", "main"));

        // Регистрируем клавишу J
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.chathider.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_J,
                category
        ));

        // Слушаем нажатия каждый тик
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                isChatHidden = !isChatHidden;
                saveConfig(); // Сохраняем при нажатии
            }
        });
    }

    private static void loadConfig() {
        if (configFile.exists()) {
            try (InputStream input = new FileInputStream(configFile)) {
                properties.load(input);
                isChatHidden = Boolean.parseBoolean(properties.getProperty("isChatHidden", "false"));
            } catch (IOException e) {
                System.err.println("[ChatHider] Failed to load config!");
            }
        }
    }

    private static void saveConfig() {
        try (OutputStream output = new FileOutputStream(configFile)) {
            properties.setProperty("isChatHidden", String.valueOf(isChatHidden));
            properties.store(output, "ChatHider Config");
        } catch (IOException e) {
            System.err.println("[ChatHider] Failed to save config!");
        }
    }
}