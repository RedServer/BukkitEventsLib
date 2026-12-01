package theandrey.bukkit.event;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import theandrey.bukkit.event.listener.WorldEventHooks;
import theandrey.bukkit.event.util.asm.ASMAccessor;
import theandrey.bukkit.event.util.asm.CraftBukkitAccessor;

public class ServerProxy implements ISidedProxy {

	@Override
	public void init(FMLInitializationEvent event) {
		MinecraftForge.EVENT_BUS.register(new WorldEventHooks());

		try {
			Class<? extends CraftBukkitAccessor> clazz = ASMAccessor.makeAccessorClass();
			BukkitEventUtils.craftBukkitAccessor = clazz.newInstance();
			ModMain.logger.info("Class successfully created.");
		} catch (Exception e) {
			ModMain.logger.error("Unable to initialize CraftBukkitAccessor!", e);
			ModMain.logger.error("Is this a Bukkit compatible server?");
		}
	}
}
