package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderContext;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderException;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertyImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.subscribe.suback.MqttSubAck;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAckReasonCode;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt5SubAckDecoder implements MqttMessageDecoder {
    private static final int FLAGS = 0;
    private static final int MIN_REMAINING_LENGTH = 3;

    @Inject
    Mqtt5SubAckDecoder() {
    }

    @Override // com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder
    @NotNull
    public MqttSubAck decode(int i10, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        MqttMessageDecoderUtil.checkFixedHeaderFlags(0, i10);
        if (byteBuf.readableBytes() < 3) {
            throw MqttMessageDecoderUtil.remainingLengthTooShort();
        }
        int unsignedShort = byteBuf.readUnsignedShort();
        int iDecodePropertyLength = Mqtt5MessageDecoderUtil.decodePropertyLength(byteBuf);
        int i11 = byteBuf.readerIndex();
        MqttUtf8StringImpl mqttUtf8StringImplDecodeReasonStringIfRequested = null;
        ImmutableList.Builder<MqttUserPropertyImpl> builderDecodeUserPropertyIfRequested = null;
        while (true) {
            int i12 = byteBuf.readerIndex() - i11;
            if (i12 >= iDecodePropertyLength) {
                if (i12 != iDecodePropertyLength) {
                    throw Mqtt5MessageDecoderUtil.malformedPropertyLength();
                }
                int i13 = byteBuf.readableBytes();
                if (i13 == 0) {
                    throw Mqtt5MessageDecoderUtil.noReasonCodes();
                }
                ImmutableList.Builder builder = ImmutableList.builder(i13);
                for (int i14 = 0; i14 < i13; i14++) {
                    Mqtt5SubAckReasonCode mqtt5SubAckReasonCodeFromCode = Mqtt5SubAckReasonCode.fromCode(byteBuf.readUnsignedByte());
                    if (mqtt5SubAckReasonCodeFromCode == null) {
                        throw Mqtt5MessageDecoderUtil.wrongReasonCode();
                    }
                    builder.add(mqtt5SubAckReasonCodeFromCode);
                }
                return new MqttSubAck(unsignedShort, builder.build(), mqttUtf8StringImplDecodeReasonStringIfRequested, MqttUserPropertiesImpl.build(builderDecodeUserPropertyIfRequested));
            }
            int iDecodePropertyIdentifier = Mqtt5MessageDecoderUtil.decodePropertyIdentifier(byteBuf);
            if (iDecodePropertyIdentifier == 31) {
                mqttUtf8StringImplDecodeReasonStringIfRequested = Mqtt5MessageDecoderUtil.decodeReasonStringIfRequested(mqttUtf8StringImplDecodeReasonStringIfRequested, byteBuf, mqttDecoderContext);
            } else {
                if (iDecodePropertyIdentifier != 38) {
                    throw Mqtt5MessageDecoderUtil.wrongProperty(iDecodePropertyIdentifier);
                }
                builderDecodeUserPropertyIfRequested = Mqtt5MessageDecoderUtil.decodeUserPropertyIfRequested(builderDecodeUserPropertyIfRequested, byteBuf, mqttDecoderContext);
            }
        }
    }
}