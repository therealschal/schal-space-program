package de.schal.spaceprogram.network;

import de.schal.spaceprogram.SchalSpaceProgram;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** Client-to-server request for SchalOS account creation or login. */
public record SchalOsAccountPayload(String action, String username, String password) implements CustomPayload {
    public static final Id<SchalOsAccountPayload> ID =
            new Id<>(Identifier.of(SchalSpaceProgram.MOD_ID, "account_request"));

    public static final PacketCodec<RegistryByteBuf, SchalOsAccountPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.STRING, SchalOsAccountPayload::action,
            PacketCodecs.STRING, SchalOsAccountPayload::username,
            PacketCodecs.STRING, SchalOsAccountPayload::password,
            SchalOsAccountPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
