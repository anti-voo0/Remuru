package com.hivemq.client.internal.mqtt.codec.decoder;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictions;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.ByteToMessageDecoder;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.exceptions.MqttDecodeException;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
public class MqttDecoder extends ByteToMessageDecoder {
    private static final int MIN_FIXED_HEADER_LENGTH = 2;

    @NotNull
    public static final String NAME = "decoder";

    @NotNull
    private final MqttDecoderContext context;

    @NotNull
    private final MqttMessageDecoders decoders;

    @Inject
    MqttDecoder(@NotNull MqttMessageDecoders mqttMessageDecoders, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttConnect mqttConnect) {
        this.decoders = mqttMessageDecoders;
        MqttConnectRestrictions restrictions = mqttConnect.getRestrictions();
        this.context = new MqttDecoderContext(restrictions.getMaximumPacketSize(), restrictions.getTopicAliasMaximum(), restrictions.isRequestProblemInformation(), restrictions.isRequestResponseInformation(), mqttClientConfig.getAdvancedConfig().isValidatePayloadFormat(), false, false, false);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.ByteToMessageDecoder
    protected void decode(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull ByteBuf byteBuf, @NotNull List<Object> list) {
        if (byteBuf.readableBytes() < 2) {
            return;
        }
        int i10 = byteBuf.readerIndex();
        short unsignedByte = byteBuf.readUnsignedByte();
        int i11 = unsignedByte >> 4;
        int i12 = unsignedByte & 15;
        int iDecode = MqttVariableByteInteger.decode(byteBuf);
        try {
            if (iDecode < 0) {
                if (iDecode != -1) {
                    throw new MqttDecoderException("malformed remaining length");
                }
                byteBuf.readerIndex(i10);
                return;
            }
            int i13 = byteBuf.readerIndex();
            if ((i13 - i10) + iDecode > this.context.getMaximumPacketSize()) {
                throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PACKET_TOO_LARGE, "incoming packet exceeded maximum packet size");
            }
            int iWriterIndex = byteBuf.writerIndex();
            int i14 = i13 + iDecode;
            if (iWriterIndex < i14) {
                byteBuf.readerIndex(i10);
                return;
            }
            MqttMessageDecoder mqttMessageDecoder = this.decoders.get(i11);
            if (mqttMessageDecoder == null) {
                throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "must not receive this packet type");
            }
            byteBuf.writerIndex(i14);
            list.add(mqttMessageDecoder.decode(i12, byteBuf, this.context));
            byteBuf.writerIndex(iWriterIndex);
        } catch (MqttDecoderException e10) {
            byteBuf.clear();
            Object objFromCode = Mqtt5MessageType.fromCode(i11);
            StringBuilder sb2 = new StringBuilder("Exception while decoding ");
            if (objFromCode == null) {
                objFromCode = "UNKNOWN";
            }
            sb2.append(objFromCode);
            sb2.append(": ");
            sb2.append(e10.getMessage());
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), e10.getReasonCode(), new MqttDecodeException(sb2.toString()));
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }
}