package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.mqtt.codec.encoder.MqttEncoderContext;
import com.hivemq.client.internal.mqtt.datatypes.MqttBinaryData;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttStatefulPublish;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableIntList;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt5PublishEncoder extends Mqtt5MessageWithUserPropertiesEncoder<MqttStatefulPublish> {
    private static final int FIXED_HEADER = Mqtt5MessageType.PUBLISH.getCode() << 4;

    @Inject
    Mqtt5PublishEncoder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void encodeFixedHeader(@NotNull MqttStatefulPublish mqttStatefulPublish, @NotNull ByteBuf byteBuf, int i10) {
        MqttPublish mqttPublish = (MqttPublish) mqttStatefulPublish.stateless();
        int code = (mqttStatefulPublish.isDup() ? 8 : 0) | (mqttPublish.getQos().getCode() << 1);
        if (mqttPublish.isRetain()) {
            code |= 1;
        }
        byteBuf.writeByte(code | FIXED_HEADER);
        MqttVariableByteInteger.encode(i10, byteBuf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void encodePayload(@NotNull MqttStatefulPublish mqttStatefulPublish, @NotNull ByteBuf byteBuf) {
        ByteBuffer rawPayload = ((MqttPublish) mqttStatefulPublish.stateless()).getRawPayload();
        if (rawPayload == null || rawPayload.isDirect()) {
            return;
        }
        byteBuf.writeBytes(rawPayload.duplicate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void encodeProperties(@NotNull MqttStatefulPublish mqttStatefulPublish, @NotNull ByteBuf byteBuf, int i10, int i11) {
        MqttVariableByteInteger.encode(i10, byteBuf);
        encodeFixedProperties((MqttPublish) mqttStatefulPublish.stateless(), byteBuf);
        encodeOmissibleProperties(mqttStatefulPublish, byteBuf, i11);
        Mqtt5MessageEncoderUtil.encodeShortProperty(35, mqttStatefulPublish.getTopicAlias(), 0, byteBuf);
        ImmutableIntList subscriptionIdentifiers = mqttStatefulPublish.getSubscriptionIdentifiers();
        for (int i12 = 0; i12 < subscriptionIdentifiers.size(); i12++) {
            Mqtt5MessageEncoderUtil.encodeVariableByteIntegerProperty(11, subscriptionIdentifiers.get(i12), byteBuf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void encodeVariableHeader(@NotNull MqttStatefulPublish mqttStatefulPublish, @NotNull ByteBuf byteBuf, int i10, int i11) {
        MqttPublish mqttPublish = (MqttPublish) mqttStatefulPublish.stateless();
        if (mqttStatefulPublish.getTopicAlias() == 0 || mqttStatefulPublish.isNewTopicAlias()) {
            mqttPublish.getTopic().encode(byteBuf);
        } else {
            MqttBinaryData.encodeEmpty(byteBuf);
        }
        if (mqttPublish.getQos() != MqttQos.AT_MOST_ONCE) {
            byteBuf.writeShort(mqttStatefulPublish.getPacketIdentifier());
        }
        encodeProperties(mqttStatefulPublish, byteBuf, i10, i11);
    }

    final void encodeFixedProperties(@NotNull MqttPublish mqttPublish, @NotNull ByteBuf byteBuf) {
        Mqtt5MessageEncoderUtil.encodeIntProperty(2, mqttPublish.getRawMessageExpiryInterval(), Long.MAX_VALUE, byteBuf);
        Mqtt5MessageEncoderUtil.encodeNullableProperty(1, mqttPublish.getRawPayloadFormatIndicator(), byteBuf);
        Mqtt5MessageEncoderUtil.encodeNullableProperty(3, mqttPublish.getRawContentType(), byteBuf);
        Mqtt5MessageEncoderUtil.encodeNullableProperty(8, mqttPublish.getRawResponseTopic(), byteBuf);
        Mqtt5MessageEncoderUtil.encodeNullableProperty(9, mqttPublish.getRawCorrelationData(), byteBuf);
    }

    final int fixedPropertyLength(@NotNull MqttPublish mqttPublish) {
        return Mqtt5MessageEncoderUtil.intPropertyEncodedLength(mqttPublish.getRawMessageExpiryInterval(), Long.MAX_VALUE) + Mqtt5MessageEncoderUtil.nullablePropertyEncodedLength(mqttPublish.getRawPayloadFormatIndicator()) + Mqtt5MessageEncoderUtil.nullablePropertyEncodedLength(mqttPublish.getRawContentType()) + Mqtt5MessageEncoderUtil.nullablePropertyEncodedLength(mqttPublish.getRawResponseTopic()) + Mqtt5MessageEncoderUtil.nullablePropertyEncodedLength(mqttPublish.getRawCorrelationData());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
    public int propertyLength(@NotNull MqttStatefulPublish mqttStatefulPublish) {
        int iFixedPropertyLength = fixedPropertyLength((MqttPublish) mqttStatefulPublish.stateless()) + omissiblePropertyLength(mqttStatefulPublish) + Mqtt5MessageEncoderUtil.shortPropertyEncodedLength(mqttStatefulPublish.getTopicAlias(), 0);
        ImmutableIntList subscriptionIdentifiers = mqttStatefulPublish.getSubscriptionIdentifiers();
        for (int i10 = 0; i10 < subscriptionIdentifiers.size(); i10++) {
            iFixedPropertyLength += Mqtt5MessageEncoderUtil.variableByteIntegerPropertyEncodedLength(subscriptionIdentifiers.get(i10));
        }
        return iFixedPropertyLength;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
    public int remainingLengthWithoutProperties(@NotNull MqttStatefulPublish mqttStatefulPublish) {
        MqttPublish mqttPublish = (MqttPublish) mqttStatefulPublish.stateless();
        int iEncodedLength = (mqttStatefulPublish.getTopicAlias() == 0 || mqttStatefulPublish.isNewTopicAlias()) ? mqttPublish.getTopic().encodedLength() : 2;
        if (mqttPublish.getQos() != MqttQos.AT_MOST_ONCE) {
            iEncodedLength += 2;
        }
        ByteBuffer rawPayload = mqttPublish.getRawPayload();
        return rawPayload != null ? rawPayload.remaining() + iEncodedLength : iEncodedLength;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
    @NotNull
    public ByteBuf encode(@NotNull MqttStatefulPublish mqttStatefulPublish, @NotNull MqttEncoderContext mqttEncoderContext, int i10, int i11, int i12, int i13) {
        ByteBuffer rawPayload = ((MqttPublish) mqttStatefulPublish.stateless()).getRawPayload();
        if (rawPayload != null && rawPayload.isDirect()) {
            int iRemaining = i10 - rawPayload.remaining();
            ByteBuf byteBufIoBuffer = mqttEncoderContext.getAllocator().ioBuffer(iRemaining, iRemaining);
            encode(mqttStatefulPublish, byteBufIoBuffer, i11, i12, i13);
            return Unpooled.wrappedUnmodifiableBuffer(byteBufIoBuffer, Unpooled.wrappedBuffer(rawPayload));
        }
        ByteBuf byteBufIoBuffer2 = mqttEncoderContext.getAllocator().ioBuffer(i10, i10);
        encode(mqttStatefulPublish, byteBufIoBuffer2, i11, i12, i13);
        return byteBufIoBuffer2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5MessageWithUserPropertiesEncoder
    public void encode(@NotNull MqttStatefulPublish mqttStatefulPublish, @NotNull ByteBuf byteBuf, int i10, int i11, int i12) {
        encodeFixedHeader(mqttStatefulPublish, byteBuf, i10);
        encodeVariableHeader(mqttStatefulPublish, byteBuf, i11, i12);
        encodePayload(mqttStatefulPublish, byteBuf);
    }
}