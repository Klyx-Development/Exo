package org.klyx.exo.paper.entity.viewer;

import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import org.bukkit.entity.Player;
import org.klyx.exo.Exo;
import org.klyx.exo.entity.ExoEntity;
import org.klyx.exo.paper.packet.impl.listener.PacketHandler;
import org.klyx.exo.paper.player.ExoPaperPlayer;
import org.klyx.exo.paper.packet.impl.Packets;
import org.klyx.exo.paper.packet.impl.listener.PacketListener;

import java.util.Collection;

public class ChunkLoadPacketListener implements PacketListener<ClientboundLevelChunkWithLightPacket> {

    public ChunkLoadPacketListener() {
        Packets.INSTANCE.registerListener(this);
    }

    @PacketHandler
    public ClientboundLevelChunkWithLightPacket processPacket(Player player, ClientboundLevelChunkWithLightPacket packet) {
        Collection<ExoEntity> entities = Exo.entityManager().getEntitiesInChunk(packet.x(), packet.z());
        if (entities.isEmpty()) return packet;

        ExoPaperPlayer exoPlayer = ExoPaperPlayer.of(player);
        entities.forEach(entity -> entity.getViewerManager().handleLoad(exoPlayer));
        return packet;
    }
}
