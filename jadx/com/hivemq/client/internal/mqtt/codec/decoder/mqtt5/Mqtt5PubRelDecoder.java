package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderContext;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderException;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertyImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.publish.pubrel.MqttPubRel;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelReasonCode;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt5PubRelDecoder implements MqttMessageDecoder {
    private static final int FLAGS = 2;
    private static final int MIN_REMAINING_LENGTH = 2;

    @Inject
    Mqtt5PubRelDecoder() {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f A[PHI: r0
      0x004f: PHI (r0v2 com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelReasonCode) = 
      (r0v1 com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelReasonCode)
      (r0v5 com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelReasonCode)
     binds: [B:5:0x0015, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MqttPubRel decode(int i10, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        MqttUtf8StringImpl mqttUtf8StringImpl;
        MqttMessageDecoderUtil.checkFixedHeaderFlags(2, i10);
        if (byteBuf.readableBytes() < 2) {
            throw MqttMessageDecoderUtil.remainingLengthTooShort();
        }
        int unsignedShort = byteBuf.readUnsignedShort();
        Mqtt5PubRelReasonCode mqtt5PubRelReasonCodeFromCode = MqttPubRel.DEFAULT_REASON_CODE;
        ImmutableList.Builder<MqttUserPropertyImpl> builder = null;
        MqttUtf8StringImpl mqttUtf8StringImplDecodeReasonStringIfRequested = null;
        if (byteBuf.isReadable()) {
            mqtt5PubRelReasonCodeFromCode = Mqtt5PubRelReasonCode.fromCode(byteBuf.readUnsignedByte());
            if (mqtt5PubRelReasonCodeFromCode == null) {
                throw Mqtt5MessageDecoderUtil.wrongReasonCode();
            }
            if (byteBuf.isReadable()) {
                Mqtt5MessageDecoderUtil.checkPropertyLengthNoPayload(byteBuf);
                ImmutableList.Builder<MqttUserPropertyImpl> builderDecodeUserPropertyIfRequested = null;
                while (byteBuf.isReadable()) {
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
                mqttUtf8StringImpl = mqttUtf8StringImplDecodeReasonStringIfRequested;
                builder = builderDecodeUserPropertyIfRequested;
            }
        } else {
            mqttUtf8StringImpl = null;
        }
        return new MqttPubRel(unsignedShort, mqtt5PubRelReasonCodeFromCode, mqttUtf8StringImpl, MqttUserPropertiesImpl.build(builder));
    }
}