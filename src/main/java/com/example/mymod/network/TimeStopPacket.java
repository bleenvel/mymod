package com.example.mymod.network;

import com.example.mymod.MymodMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.network.CustomPayloadEvent;

public record TimeStopPacket() implements CustomPacketPayload {
    public static final Type<TimeStopPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MymodMod.MODID, "timestop"));
    
    // Вот здесь исправлено на RegistryFriendlyByteBuf
    public static final StreamCodec<RegistryFriendlyByteBuf, TimeStopPacket> STREAM_CODEC = StreamCodec.unit(new TimeStopPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(TimeStopPacket payload, CustomPayloadEvent.Context context) {
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null && player.getServer() != null) {
                player.getServer().getCommands().performPrefixedCommand(
                        player.createCommandSourceStack().withSuppressedOutput(), 
                        "tick freeze"
                );
            }
        });
        context.setPacketHandled(true);
    }
}