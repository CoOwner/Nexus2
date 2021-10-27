package com.hyzeria.hub;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.hyzeria.hub.cosmetics.CosmeticManager;
import com.hyzeria.hub.cosmetics.pet.PetManager;
import com.hyzeria.hub.listener.PlayerListener;
import com.hyzeria.hub.manager.ItemManager;
import com.hyzeria.hub.manager.ServerSelectorManager;
import com.hyzeria.hub.scoreboard.HubScoreboardConfiguration;
import com.hyzeria.hub.scoreboard.adapters.ScoreAdapter;
import lombok.Getter;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.messaging.PluginMessageListener;
import rip.mine.spartan.command.FrozenCommandHandler;
import rip.mine.spartan.scoreboard.FrozenScoreboardHandler;
import rip.mine.spartan.scoreboard.ScoreboardConfiguration;

@Getter
public class Hub extends JavaPlugin implements PluginMessageListener {

    @Getter
    private static Hub instance;

    private ItemManager itemManager;
    private ServerSelectorManager serverSelectorManager;
    private PetManager petManager;
    private CosmeticManager cosmeticManager;

    private int globalCount;

    @Override
    public void onEnable() {
        instance = this;

        this.serverSelectorManager = new ServerSelectorManager(this);
        this.itemManager = new ItemManager(this);
        this.petManager = new PetManager(this);
        this.cosmeticManager = new CosmeticManager(this);

        this.getServer().getPluginManager().registerEvents(new PlayerListener(this), this);

//        ImmutableList.of(
//                SettingsCommand.class,
//                CosmeticsCommand.class
//        ).forEach(Spartan.getInstance().getCommandHandler()::registerClass);

        FrozenCommandHandler.registerAll(this);

        this.getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
        this.getServer().getMessenger().registerIncomingPluginChannel(this, "BungeeCord", this);

        FrozenScoreboardHandler.setConfiguration(HubScoreboardConfiguration.create());
    }

    @Override
    public void onDisable() {
        this.petManager.getSpawnedPets().values().forEach(Entity::remove);
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] bytes) {
        if(channel.equals("BungeeCord")) {
            ByteArrayDataInput in = ByteStreams.newDataInput(bytes);

            if(in.readUTF().equals("PlayerCount") && in.readUTF().equalsIgnoreCase("ALL")) {
                this.globalCount = in.readInt();
            }
        }
    }
}
