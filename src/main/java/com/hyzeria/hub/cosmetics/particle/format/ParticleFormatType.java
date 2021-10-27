package com.hyzeria.hub.cosmetics.particle.format;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public abstract class ParticleFormatType {

    protected final ParticleFormat owner;

    public abstract void start(UUID uuid);

    public boolean shouldCancel(Player player) {
        if(player == null || !player.isOnline()) {
            return true;
        }

        CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

        return cosmeticPlayer == null
                || cosmeticPlayer.getParticleType() == null
                || cosmeticPlayer.getParticleFormat() == null
                || !cosmeticPlayer.getParticleFormat().name().equals(this.owner.name());
    }
}
