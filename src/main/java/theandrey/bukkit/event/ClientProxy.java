package theandrey.bukkit.event;

import cpw.mods.fml.common.event.FMLInitializationEvent;

public class ClientProxy implements ISidedProxy {

	@Override
	public void init(FMLInitializationEvent event) {
		ModMain.logger.warn("=============================================================");
		ModMain.logger.warn("This mod is intended for server-side use only!");
		ModMain.logger.warn("Mod doesn't have any useful functionality on the client side.");
		ModMain.logger.warn("=============================================================");
	}
}
