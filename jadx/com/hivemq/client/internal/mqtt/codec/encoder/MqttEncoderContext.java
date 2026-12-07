package com.hivemq.client.internal.mqtt.codec.encoder;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class MqttEncoderContext {

    @NotNull
    private final ByteBufAllocator allocator;
    private int maximumPacketSize = 268435460;

    MqttEncoderContext(@NotNull ByteBufAllocator byteBufAllocator) {
        this.allocator = byteBufAllocator;
    }

    @NotNull
    public ByteBufAllocator getAllocator() {
        return this.allocator;
    }

    public int getMaximumPacketSize() {
        return this.maximumPacketSize;
    }

    void setMaximumPacketSize(int i10) {
        this.maximumPacketSize = i10;
    }
}