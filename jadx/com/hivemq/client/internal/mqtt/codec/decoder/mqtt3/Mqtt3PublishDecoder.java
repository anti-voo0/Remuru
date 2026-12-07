package com.hivemq.client.internal.mqtt.codec.decoder.mqtt3;

import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderContext;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderException;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.mqtt.message.publish.MqttStatefulPublish;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishView;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.ByteBufferUtil;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt3PublishDecoder implements MqttMessageDecoder {
    private static final int MIN_REMAINING_LENGTH = 2;

    @Inject
    Mqtt3PublishDecoder() {
    }

    @Override // com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoder
    @NotNull
    public MqttStatefulPublish decode(int i10, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        ByteBuffer byteBufferAllocate;
        boolean z10 = (i10 & 8) != 0;
        MqttQos mqttQosDecodePublishQos = MqttMessageDecoderUtil.decodePublishQos(i10, z10);
        boolean z11 = (i10 & 1) != 0;
        if (byteBuf.readableBytes() < 2) {
            throw MqttMessageDecoderUtil.remainingLengthTooShort();
        }
        MqttTopicImpl mqttTopicImplDecode = MqttTopicImpl.decode(byteBuf);
        if (mqttTopicImplDecode == null) {
            throw MqttMessageDecoderUtil.malformedTopic();
        }
        int iDecodePublishPacketIdentifier = MqttMessageDecoderUtil.decodePublishPacketIdentifier(mqttQosDecodePublishQos, byteBuf);
        int i11 = byteBuf.readableBytes();
        if (i11 > 0) {
            byteBufferAllocate = ByteBufferUtil.allocate(i11, mqttDecoderContext.useDirectBufferPayload());
            byteBuf.readBytes(byteBufferAllocate);
            byteBufferAllocate.position(0);
        } else {
            byteBufferAllocate = null;
        }
        return Mqtt3PublishView.statefulDelegate(Mqtt3PublishView.delegate(mqttTopicImplDecode, byteBufferAllocate, mqttQosDecodePublishQos, z11), iDecodePublishPacketIdentifier, z10);
    }
}