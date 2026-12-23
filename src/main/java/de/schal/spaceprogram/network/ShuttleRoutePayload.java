package de.schal.spaceprogram.network;

import de.schal.spaceprogram.SchalSpaceProgram;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ShuttleRoutePayload(int entityId, String destination) implements CustomPayload {
    public static final Id<ShuttleRoutePayload> ID =
            new Id<>(Identifier.of(SchalSpaceProgram.MOD_ID, "shuttle_route"));
    public static final PacketCodec<RegistryByteBuf, ShuttleRoutePayload> CODEC = PacketCodec.tuple(
            PacketCodecs.VAR_INT, ShuttleRoutePayload::entityId,
            PacketCodecs.STRING, ShuttleRoutePayload::destination,
            ShuttleRoutePayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
