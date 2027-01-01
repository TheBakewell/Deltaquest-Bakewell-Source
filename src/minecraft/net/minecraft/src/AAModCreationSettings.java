package net.minecraft.src;

public class AAModCreationSettings {
	public static boolean TeleportsRequirePower = false;
	public static boolean ColouredLightingEnable = false;
	public static boolean ColouredLightBlocking = false;
	public static boolean ColouredLightRay = false;
	public static boolean PassBeenEntered = false;
	public static float colourLightRad = 6.0F;
	public static boolean needPasswordToProceed = false;
	
	public static void ColouredLightingToggle(boolean toggle) {
		ColouredLightingEnable = toggle;
	}
	public static void ColouredLightingAdvToggle(boolean toggle) {
		ColouredLightBlocking = toggle;
		ColouredLightRay = toggle;
	}
	public static void ColouredLightingRadius(float newRad) {
		colourLightRad = newRad;
	}
}
