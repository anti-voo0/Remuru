package com.hivemq.client.internal.mqtt.codec.encoder;

import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
public class MqttEncoder extends ChannelDuplexHandler {

    @NotNull
    public static final String NAME = "encoder";

    @NotNull
    private final MqttMessageEncoders encoders;
    private boolean inRead = false;
    private boolean pendingFlush = false;

    @NotNull
    private final MqttEncoderContext context = new MqttEncoderContext(ByteBufAllocator.DEFAULT);

    @Inject
    MqttEncoder(@NotNull MqttMessageEncoders mqttMessageEncoders) {
        this.encoders = mqttMessageEncoders;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        this.inRead = true;
        channelHandlerContext.fireChannelRead(obj);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(@NotNull ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.fireChannelReadComplete();
        this.inRead = false;
        if (this.pendingFlush) {
            this.pendingFlush = false;
            channelHandlerContext.flush();
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    public void flush(@NotNull ChannelHandlerContext channelHandlerContext) {
        if (this.inRead) {
            this.pendingFlush = true;
        } else {
            channelHandlerContext.flush();
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }

    public void onConnected(@NotNull MqttClientConnectionConfig mqttClientConnectionConfig) {
        this.context.setMaximumPacketSize(mqttClientConnectionConfig.getSendMaximumPacketSize());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    public void write(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj, @NotNull ChannelPromise channelPromise) {
        if (!(obj instanceof MqttMessage)) {
            channelHandlerContext.write(obj, channelPromise);
            return;
        }
        MqttMessage mqttMessage = (MqttMessage) obj;
        MqttMessageEncoder<?> mqttMessageEncoder = this.encoders.get(mqttMessage.getType().getCode());
        if (mqttMessageEncoder == null) {
            throw new UnsupportedOperationException();
        }
        channelHandlerContext.write(mqttMessageEncoder.castAndEncode(mqttMessage, this.context), channelPromise);
    }
}