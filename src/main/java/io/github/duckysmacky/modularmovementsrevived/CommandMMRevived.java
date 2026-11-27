package io.github.duckysmacky.modularmovementsrevived;

import io.github.duckysmacky.modularmovementsrevived.tactical.network.TacticalHandler;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;

public class CommandMMRevived extends CommandBase {

    private static final String RELOAD_CONFIG = "reload_config";

    @Override
    public String getName() {
        return "mmrevived";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/mmrevived " + RELOAD_CONFIG;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length != 1 || !args[0].equals(RELOAD_CONFIG)) {
            throw new WrongUsageException(getUsage(sender));
        }

        try {
            ModularMovementsRevived.CONFIG = ModConfig.load(ModularMovementsRevived.CONFIG_FILE);
        } catch (Exception e) {
            ModularMovementsRevived.LOGGER.error("Failed to reload {}", ModularMovementsRevived.CONFIG_FILE, e);
            throw new CommandException("Failed to reload config: " + e.getMessage());
        }

        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            TacticalHandler.sendClientConfig(player);
        }

        sender.sendMessage(new TextComponentString("Config reloaded"));
    }

    @Override
    public List<String> getTabCompletions(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        return args.length == 1 ? getListOfStringsMatchingLastWord(args, RELOAD_CONFIG) : Collections.emptyList();
    }
}
