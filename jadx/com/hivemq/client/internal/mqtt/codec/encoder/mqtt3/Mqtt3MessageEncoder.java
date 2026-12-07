package com.hivemq.client.internal.mqtt.codec.encoder.mqtt3;

import com.hivemq.client.internal.mqtt.codec.encoder.MqttEncoderContext;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoderUtil;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
abstract class Mqtt3MessageEncoder<M extends MqttMessage> extends MqttMessageEncoder<M> {

    static abstract class Mqtt3MessageWithIdEncoder<M extends MqttMessage.WithId> extends MqttMessageEncoder<M> {
        private static final int ENCODED_LENGTH = 4;
        private static final int REMAINING_LENGTH = 2;

        Mqtt3MessageWithIdEncoder() {
        }

        private void encodeFixedHeader(@NotNull ByteBuf byteBuf) {
            byteBuf.writeByte(getFixedHeader());
            byteBuf.writeByte(2);
        }

        private void encodeVariableHeader(@NotNull M m10, @NotNull ByteBuf byteBuf) {
            byteBuf.writeShort(m10.getPacketIdentifier());
        }

        abstract int getFixedHeader();

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder
        @NotNull
        public ByteBuf encode(@NotNull M m10, @NotNull MqttEncoderContext mqttEncoderContext) {
            if (4 > mqttEncoderContext.getMaximumPacketSize()) {
                throw MqttMessageEncoderUtil.maximumPacketSizeExceeded(m10, 4, mqttEncoderContext.getMaximumPacketSize());
            }
            ByteBuf byteBufIoBuffer = mqttEncoderContext.getAllocator().ioBuffer(4, 4);
            encode(m10, byteBufIoBuffer);
            return byteBufIoBuffer;
        }

        private void encode(@NotNull M m10, @NotNull ByteBuf byteBuf) {
            encodeFixedHeader(byteBuf);
            encodeVariableHeader(m10, byteBuf);
        }
    }

    Mqtt3MessageEncoder() {
    }

    @Override // com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder
    @NotNull
    protected ByteBuf encode(@NotNull M m10, @NotNull MqttEncoderContext mqttEncoderContext) {
        int iRemainingLength = remainingLength(m10);
        int iEncodedPacketLength = MqttMessageEncoderUtil.encodedPacketLength(iRemainingLength);
        if (iEncodedPacketLength <= mqttEncoderContext.getMaximumPacketSize()) {
            return encode(m10, mqttEncoderContext, iEncodedPacketLength, iRemainingLength);
        }
        throw MqttMessageEncoderUtil.maximumPacketSizeExceeded(m10, iEncodedPacketLength, mqttEncoderContext.getMaximumPacketSize());
    }

    abstract void encode(@NotNull M m10, @NotNull ByteBuf byteBuf, int i10);

    abstract int remainingLength(@NotNull M m10);

    @NotNull
    ByteBuf encode(@NotNull M m10, @NotNull MqttEncoderContext mqttEncoderContext, int i10, int i11) {
        ByteBuf byteBufIoBuffer = mqttEncoderContext.getAllocator().ioBuffer(i10, i10);
        encode(m10, byteBufIoBuffer, i11);
        return byteBufIoBuffer;
    }
}