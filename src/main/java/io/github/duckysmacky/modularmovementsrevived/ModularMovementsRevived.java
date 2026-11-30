package io.github.duckysmacky.modularmovementsrevived;

import io.github.duckysmacky.modularmovementsrevived.network.Handler;
import io.github.duckysmacky.modularmovementsrevived.tactical.client.ClientLitener;
import io.github.duckysmacky.modularmovementsrevived.tactical.client.MWFClientListener;
import io.github.duckysmacky.modularmovementsrevived.tactical.server.MWFServerListener;
import io.github.duckysmacky.modularmovementsrevived.tactical.server.ServerListener;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.network.FMLEventChannel;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Logger;

import java.io.File;

@Mod(modid = ModularMovementsRevived.MOD_ID, name = ModularMovementsRevived.MOD_NAME,
        version = ModularMovementsRevived.MOD_VERSION, dependencies = "after:aquaacrobatics;before:mobends")
public class ModularMovementsRevived {
    public static boolean enableTactical = true;

    @SideOnly(Side.CLIENT)
    public static ClientLitener TacticalClientListener;
    public static ServerListener TacticalServerListener = new ServerListener();
    public static FMLEventChannel channel;
    public static boolean mwfEnable=false;

    public static final String MOD_ID = "modularmovementsrevived";
    public static final String MOD_NAME = "Modular Movements Revived";
    public static final String MOD_VERSION = BuildVersion.VERSION;
    public static final String NETWORK_CHANNEL = "mmrevived";

    @Mod.Instance(MOD_ID)
    public static ModularMovementsRevived INSTANCE;

    public static File CONFIG_FILE;

    // Logger
    public static Logger LOGGER;

    public static ModConfig CONFIG;


    @EventHandler
    public void onPreInit(FMLPreInitializationEvent event) {
        LOGGER = event.getModLog();
        CONFIG_FILE = new File(event.getModConfigurationDirectory(), "modular_movement_config.toml");

        try {
            CONFIG = ModConfig.load(CONFIG_FILE);
        } catch (Exception e) {
            LOGGER.error("Failed to load {}, using defaults", CONFIG_FILE, e);
            CONFIG = new ModConfig();
        }
    }

    @EventHandler
    public void onServerStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandMMRevived());
    }

    @EventHandler
    public void onInit(FMLInitializationEvent event) {
        
        if(Loader.isModLoaded("modularwarfare")) {
            mwfEnable=true;
        }
        channel = NetworkRegistry.INSTANCE.newEventDrivenChannel(NETWORK_CHANNEL);
        channel.register(new Handler());
        if (enableTactical) {
            if (FMLCommonHandler.instance().getSide().isClient()) {
                TacticalClientListener = new ClientLitener();
                MinecraftForge.EVENT_BUS.register(TacticalClientListener);
                if(mwfEnable) {
                    MinecraftForge.EVENT_BUS.register(new MWFClientListener());
                }
                TacticalClientListener.onFMLInit(event);
            }
            TacticalServerListener.onFMLInit(event);
            MinecraftForge.EVENT_BUS.register(TacticalServerListener);
            if(mwfEnable) {
                MinecraftForge.EVENT_BUS.register(new MWFServerListener());
            }
        }
    }

    @EventHandler
    public void onInitPost(FMLPostInitializationEvent event) {
        if (enableTactical) {
            if (FMLCommonHandler.instance().getSide().isClient()) {
                TacticalClientListener.onFMLInitPost(event);
            }
        }
    }
}
