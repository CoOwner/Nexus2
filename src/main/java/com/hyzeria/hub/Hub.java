package com.hyzeria.hub;

import com.google.common.collect.ImmutableList;
import com.hyzeria.hub.command.CosmeticsCommand;
import com.hyzeria.hub.command.SettingsCommand;
import com.hyzeria.hub.cosmetics.CosmeticManager;
import com.hyzeria.hub.listener.PlayerListener;
import com.hyzeria.hub.manager.ItemManager;
import com.hyzeria.hub.manager.ServerSelectorManager;
import com.hyzeria.hub.scoreboard.HubScoreGetter;
import com.hyzeria.nucleus.Nucleus;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class Hub extends JavaPlugin {

    @Getter
    private static Hub instance;

    private ItemManager itemManager;
    private ServerSelectorManager serverSelectorManager;
    private CosmeticManager cosmeticManager;

    @Override
    public void onEnable() {
        instance = this;

        this.serverSelectorManager = new ServerSelectorManager(this);
        this.itemManager = new ItemManager(this);
        this.cosmeticManager = new CosmeticManager(this);

        this.getServer().getPluginManager().registerEvents(new PlayerListener(this), this);

        ImmutableList.of(
                SettingsCommand.class,
                CosmeticsCommand.class
        ).forEach(Nucleus.getInstance().getCommandHandler()::registerClass);

        HubScoreGetter.init();
    }

    @Override
    public void onDisable() {

    }
}
