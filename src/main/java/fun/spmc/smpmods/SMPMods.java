package fun.spmc.smpmods;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SMPMods.MODID)
public class SMPMods {
    public static final String MODID = "smpmods";
    public static final Logger modLogger = LoggerFactory.getLogger("SMPMod");

    public SMPMods(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }
}
