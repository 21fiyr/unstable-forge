package net.unstablegeneration;

import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("unstablegeneration")
public class UnstableGeneration {
    private static final double FAR_LANDS_X = 12_550_821.0;

    public UnstableGeneration() {
        MinecraftForge.EVENT_BUS.addListener(this::registerCommands);
    }

    private void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("farlands")
            .requires(source -> source.hasPermission(2))
            .then(Commands.literal("normal").executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                ServerLevel overworld = context.getSource().getServer().getLevel(Level.OVERWORLD);
                player.teleportTo(overworld, FAR_LANDS_X, Math.max(player.getY(), 200.0), 0.0,
                        player.getYRot(), player.getXRot());
                context.getSource().sendSuccess(
                        () -> Component.literal("Teleported to the Far Lands!"), false);
                return 1;
            })));
    }
}
