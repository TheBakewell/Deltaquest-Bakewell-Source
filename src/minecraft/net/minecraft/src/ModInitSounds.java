package net.minecraft.src;

import net.minecraft.client.Minecraft;

public class ModInitSounds {
	
	public static void InitAll(Minecraft mc, boolean reinit) {
		if (reinit) {
			ModdedAudioInit.initModdedAudio();
		}
		InitAllSounds(mc, reinit);
		InitAllMusic(mc);
		if (reinit) {
			ModdedAudioInit.finalizeModdedAudio();
		}
	}
	
	public static void InitAllSounds(Minecraft mc, boolean reinit) {
		ModdedAudioInit.initSound(mc, "/mod_sounds/jbs.ogg", "resources/modded/jbs.ogg", "modded/jbs.ogg", reinit);
		ModdedAudioInit.initSound(mc, "/mod_sounds/orb.ogg", "resources/modded/orb.ogg", "modded/orb.ogg", reinit);
	}
	
	public static void InitAllMusic(Minecraft mc) {
		ModdedAudioInit.initMusic(mc, "/mod_sounds/calm4.ogg", "resources/music/calm4.ogg", "calm4.ogg");
		ModdedAudioInit.initMusic(mc, "/mod_sounds/calm3.ogg", "resources/music/calm3.ogg", "calm3.ogg");
		ModdedAudioInit.initMusic(mc, "/mod_sounds/calm2.ogg", "resources/music/calm2.ogg", "calm2.ogg");
	}
}
