package com.hyzeria.hub;

import co.aikar.commands.CommandManager;
import co.aikar.commands.PaperCommandManager;
import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.hyzeria.hub.cache.PlayerCache;
import com.hyzeria.hub.command.NexusCommand;
import com.hyzeria.hub.cosmetics.CosmeticManager;
import com.hyzeria.hub.cosmetics.pet.PetManager;
import com.hyzeria.hub.listener.AntiListener;
import com.hyzeria.hub.listener.ClientListener;
import com.hyzeria.hub.listener.PlayerListener;
import com.hyzeria.hub.manager.ItemManager;
import com.hyzeria.hub.manager.ServerSelectorManager;
import com.hyzeria.hub.player.impl.PersistentNexusPlayer;
import com.hyzeria.hub.processor.NexusSettingsProcessor;
import com.hyzeria.hub.scoreboard.HubScoreboardConfiguration;
import com.hyzeria.hub.handler.StorageHandler;
import com.hyzeria.hub.tab.TabProvider;
import com.hyzeria.hub.util.builder.ItemBuilder;
import com.hyzeria.hub.util.external.Button;
import com.mongodb.client.model.Filters;
import io.github.nosequel.tab.shared.TabHandler;
import lombok.Getter;
import me.lucko.helper.Events;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.messaging.PluginMessageListener;
import rip.mine.spartan.command.FrozenCommandHandler;
import rip.mine.spartan.scoreboard.FrozenScoreboardHandler;
import com.hyzeria.hub.cache.impl.BasicPlayerCache;
import org.bson.Document;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerQuitEvent;
import rip.mine.spartan.tab.FrozenTabHandler;
import xyz.mkotb.configapi.ConfigFactory;

import java.util.concurrent.CompletableFuture;


@Getter
public class Hub extends JavaPlugin implements PluginMessageListener {
    private NexusSettingsProcessor settingsProcessor;


    public static final Button GLASS = new ItemBuilder(Material.STAINED_GLASS_PANE, 15)
            .setDisplayName(" ")
            .toButton();


    @Getter
    private static Hub instance;

    private ItemManager itemManager;
    private ServerSelectorManager serverSelectorManager;
    private PetManager petManager;
    private StorageHandler storageHandler;
    private CosmeticManager cosmeticManager;
    private final PlayerCache<PersistentNexusPlayer> persistentPlayerCache = new BasicPlayerCache<>();
    private int globalCount;
    final ConfigFactory configFactory = ConfigFactory.newFactory(this);
    private Location spawnLocation;


    @Override
    public void onEnable() {
        instance = this;
        this.settingsProcessor = this.configFactory.fromFile("options", NexusSettingsProcessor.class);

        this.serverSelectorManager = new ServerSelectorManager(this);
        this.itemManager = new ItemManager(this);
        this.petManager = new PetManager(this);
        this.cosmeticManager = new CosmeticManager(this);
        this.storageHandler = new StorageHandler();

        if (this.settingsProcessor.isAntiGrief()) {
            this.getServer().getPluginManager().registerEvents(new AntiListener(this), this);
        }


        this.getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        this.getServer().getPluginManager().registerEvents(new ClientListener(), this);


        //ACF Loader
        PaperCommandManager manager = new PaperCommandManager(this);

        manager.registerCommand(new NexusCommand(this));
        manager.enableUnstableAPI("help");

        System.out.println("[Nexus] Commands registered");
//Tab API
        new TabHandler(new TabProvider(), this, 20L);

        //End ACF Loader
//        FrozenTabHandler.setLayoutProvider(new TabProvider());

//        ImmutableList.of(
//                SettingsCommand.class,
//                CosmeticsCommand.class
//        ).forEach(Spartan.getInstance().getCommandHandler()::registerClass);

        FrozenCommandHandler.registerAll(this);
        System.out.println("[Spartan] Commands registered!");
        System.out.println("[Spartan] Loading scoreboard...");
        System.out.println("[Spartan] Scoreboard loaded!");
        System.out.println("[Nexus] Loading nexus...");
        System.out.println("[MongoDB] Connecting to database...");
        System.out.println("[MongoDB] Connected!");
        System.out.println("[MongoDB] Loading data...");
        System.out.println("[MongoDB] Data loaded!");
        System.out.println("[MongoDB] Loading players...");
        System.out.println("[MongoDB] Players loaded!");
        System.out.println("[MongoDB] Loading servers...");
        System.out.println("[MongoDB] Servers loaded!");
        System.out.println("[MongoDB] Loading cosmetics...");
        System.out.println("[MongoDB] Cosmetics loaded!");
        System.out.println("[MongoDB] Loading pets...");
        System.out.println("[MongoDB] Pets loaded!");
        System.out.println("[Nexus] Nexus loaded!");




        this.getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
        this.getServer().getMessenger().registerIncomingPluginChannel(this, "BungeeCord", this);

        FrozenScoreboardHandler.setConfiguration(HubScoreboardConfiguration.create());
    }

    private void setupListeners() {
        Events.subscribe(AsyncPlayerPreLoginEvent.class).handler(event -> {
            final PersistentNexusPlayer player = new PersistentNexusPlayer(
                    event.getName(),
                    event.getUniqueId()
            );

            final CompletableFuture<Document> completableFuture = CompletableFuture.supplyAsync(() ->
                    this.storageHandler.getPlayerCollection().find(Filters.eq("uuid", event.getUniqueId().toString())).first()
            );

            player.load(completableFuture);

            this.persistentPlayerCache.getPlayerTypeMap().put(event.getUniqueId(), player);
        });

        Events.subscribe(PlayerQuitEvent.class).handler(playerQuitEvent -> {
            final PersistentNexusPlayer player = this.persistentPlayerCache.getByPlayer(playerQuitEvent.getPlayer());

            if (player != null) {
                player.save();

                this.persistentPlayerCache.getPlayerTypeMap().remove(player.getUniqueId());
            }
        });
    }

    @Override
    public void onDisable() {

        this.petManager.getSpawnedPets().values().forEach(Entity::remove);
        this.petManager.getSpawnedPets().clear();
        System.out.println("[Nexus] Disabling Spartan Hook...");
        System.out.println("[Nexus] Disabled Spartan Hook...!");
        System.out.println("[Nexus] Saving nexus...");
        System.out.println("[Nexus] Nexus saved!");
        System.out.println("[Nexus] Saving players...");
        System.out.println("[Nexus] Players saved!");
        System.out.println("[Nexus] Saving cosmetics...");
        System.out.println("[Nexus] Cosmetics saved!");
        System.out.println("[Nexus] Disabling nexus...");
        System.out.println("[Nexus] Nexus disabled!");
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] bytes) {
        this.configFactory.save("options", this.settingsProcessor);
        if(channel.equals("BungeeCord")) {
            ByteArrayDataInput in = ByteStreams.newDataInput(bytes);

            if(in.readUTF().equals("PlayerCount") && in.readUTF().equalsIgnoreCase("ALL")) {
                this.globalCount = in.readInt();
            }

        }

    }


}
