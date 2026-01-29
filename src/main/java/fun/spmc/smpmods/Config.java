package fun.spmc.smpmods;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = SMPMods.MODID)
@OnlyIn(Dist.DEDICATED_SERVER)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    private static final ModConfigSpec.ConfigValue<String> WEBHOOK_URL = BUILDER.comment("The webhook url.").define("webhookURL", "https://mc.spmc.fun");
    private static final ModConfigSpec.ConfigValue<String> BOT_TOKEN = BUILDER.comment("The token of discord.").define("token", "abcdefg");
    private static final ModConfigSpec.ConfigValue<String> MESSAGE_CHANNEL_ID = BUILDER.comment("The message channel ID.").define("messageChannelID", "12423425345");
    private static final ModConfigSpec.ConfigValue<String> GUILD_ID = BUILDER.comment("The guild ID.").define("guildID", "12423425345");

    static final ModConfigSpec SPEC = BUILDER.build();

    public static String webhookURL;
    public static String token;
    public static String messageChannelID;
    public static String guildID;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        webhookURL = WEBHOOK_URL.get();
        token = BOT_TOKEN.get();
        messageChannelID = MESSAGE_CHANNEL_ID.get();
        guildID = GUILD_ID.get();
    }
}
