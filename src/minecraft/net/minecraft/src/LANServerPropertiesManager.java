package net.minecraft.src;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;

import net.minecraft.client.Minecraft;

public class LANServerPropertiesManager {
    private static Properties props = new Properties();
    public static Process activeServerProcess = null;
    
    private static File getPropsFile() {
        return new File(new File(Minecraft.getMinecraftDir(), "saves"), "server.properties");
    }

    public static void load() {
        try {
            File f = getPropsFile();
            if (f.exists()) {
                FileInputStream in = new FileInputStream(f);
                props.load(in);
                in.close();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static String get(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }

    public static void set(String key, String value) {
        props.setProperty(key, value);
    }

    public static void save() {
        try {
            props.setProperty("online-mode", "false");
            props.setProperty("server-ip", "");
            addOp(ModdedAudioInit.mc_static.session.username);
            
            FileOutputStream out = new FileOutputStream(getPropsFile());
            props.store(out, "Minecraft Alpha DEV 021 Server Properties");
            out.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    private static Set<String> operators = new HashSet<>();

    public static void loadOps() {
        operators.clear();
        File opsFile = new File(new File(Minecraft.getMinecraftDir(), "saves"), "ops.txt");
        if (!opsFile.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(opsFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String name = line.trim().toLowerCase();
                if (!name.isEmpty()) operators.add(name);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static boolean isOp(String username) {
        return operators.contains(username.toLowerCase());
    }

    public static void addOp(String username) {
        operators.add(username.toLowerCase());
        saveOps();
    }

    private static void saveOps() {
        File opsFile = new File(new File(Minecraft.getMinecraftDir(), "saves"), "ops.txt");
        try (PrintWriter writer = new PrintWriter(new FileWriter(opsFile))) {
            for (String op : operators) {
                writer.println(op);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}