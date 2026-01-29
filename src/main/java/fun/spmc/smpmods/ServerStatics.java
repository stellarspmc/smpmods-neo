package fun.spmc.smpmods;

import com.mojang.brigadier.Command;
import fun.spmc.smpmods.discord.EventHandler;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.MemberCachePolicy;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

@OnlyIn(Dist.DEDICATED_SERVER)
@EventBusSubscriber(value = Dist.DEDICATED_SERVER)
public class ServerStatics {

    public static JDA bot;
    public static TextChannel messageChannel;
    public static MinecraftServer minecraftServer;

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) throws InterruptedException {
        minecraftServer = event.getServer();
        bot = JDABuilder.createDefault(Config.token)
                .setMemberCachePolicy(MemberCachePolicy.ALL)
                .enableIntents(GatewayIntent.DIRECT_MESSAGE_TYPING, GatewayIntent.GUILD_MEMBERS, GatewayIntent.GUILD_MESSAGE_REACTIONS, GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_VOICE_STATES)
                .addEventListeners(new EventHandler())
                .build();
        bot.awaitReady();
        messageChannel = bot.getTextChannelById(Config.messageChannelID);
        bot.getPresence().setPresence(OnlineStatus.DO_NOT_DISTURB, Activity.playing("Minecraft"));
        messageChannel.sendMessage("Server has opened!").queue();
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        messageChannel.sendMessage("Server is stopping!").queue();
        bot.shutdownNow();
    }

    @SubscribeEvent
    public static void onRegisterCommands(final RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("surface")
                .executes(context -> {
                    Player player = context.getSource().getPlayerOrException();
                    Level world = player.level();

                    int x = (int) Math.floor(player.getX());
                    int z = (int) Math.floor(player.getZ());
                    int y = world.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);

                    player.teleportTo(x, y, z);
                    player.playSound(SoundEvents.WITHER_SHOOT, 10, 1);
                    return Command.SINGLE_SUCCESS;
                }));
    }
}
