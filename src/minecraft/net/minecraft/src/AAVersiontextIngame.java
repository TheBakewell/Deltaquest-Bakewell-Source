package net.minecraft.src;

public class AAVersiontextIngame {
	static String VERSION_ORIGINAL = "Minecraft Delta vRPG Beta-1.0.0"; // "Minecraft Delta vRPG 1.0.0_DEV-v0.22"
	private static String VERSION_CURRENT = VERSION_ORIGINAL;
	private static int VERSION_COLOUR = 16777215;
	private static String MonitorText = "";
	private static int MonitorTextTimer= 0;
	
	public static String GetVersionText() {
		return VERSION_CURRENT;
	}
	
	public static void SetVersionText(String newver) {
		VERSION_CURRENT = newver;
	}
	
	public static int GetVersionColour() {
		return VERSION_COLOUR;
	}
	public static String DisplayMonitorText() {
		return MonitorText;
	}
	public static void ShowMonitorText(String var1) {
		MonitorText = var1;
		MonitorTextTimer = 80;
	}
	
	public static void Update() {
	    if (MonitorTextTimer > 0) {
	        MonitorTextTimer--;
	        if (MonitorTextTimer <= 0) {
	            MonitorText = ""; 
	        }
	    }
	}
}
