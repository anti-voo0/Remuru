package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.mqtt.codec.encoder.MqttEncoderContext;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.message.auth.MqttEnhancedAuth;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictions;
import com.hivemq.client.internal.mqtt.message.connect.MqttStatefulConnect;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.exceptions.MqttEncodeException;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt5ConnectEncoder extends MqttMessageEncoder<MqttStatefulConnect> {
    private static final int FIXED_HEADER = Mqtt5MessageType.CONNECT.getCode() << 4;
    private static final byte PROTOCOL_VERSION = 5;
    private static final int VARIABLE_HEADER_FIXED_LENGTH = 10;

    @NotNull
    private final Mqtt5PublishEncoder publishEncoder;

    @Inject
    Mqtt5ConnectEncoder(@NotNull Mqtt5PublishEncoder mqtt5PublishEncoder) {
        this.publishEncoder = mqtt5PublishEncoder;
    }

    private void encodeFixedHeader(@NotNull ByteBuf byteBuf, int i10) {
        byteBuf.writeByte(FIXED_HEADER);
        MqttVariableByteInteger.encode(i10, byteBuf);
    }

    private void encodePayload(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf, int i10) {
        MqttConnect mqttConnectStateless = mqttStatefulConnect.stateless();
        mqttStatefulConnect.getClientIdentifier().encode(byteBuf);
        encodeWillPublish(mqttConnectStateless, byteBuf, i10);
        MqttSimpleAuth rawSimpleAuth = mqttConnectStateless.getRawSimpleAuth();
        if (rawSimpleAuth != null) {
            MqttMessageEncoderUtil.encodeNullable(rawSimpleAuth.getRawUsername(), byteBuf);
            MqttMessageEncoderUtil.encodeNullable(rawSimpleAuth.getRawPassword(), byteBuf);
        }
    }

    private void encodeProperties(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf, int i10, int i11) {
        MqttConnect mqttConnectStateless = mqttStatefulConnect.stateless();
        MqttVariableByteInteger.encode(i10, byteBuf);
        Mqtt5MessageEncoderUtil.encodeIntProperty(17, mqttConnectStateless.getSessionExpiryInterval(), 0L, byteBuf);
        MqttEnhancedAuth enhancedAuth = mqttStatefulConnect.getEnhancedAuth();
        if (enhancedAuth != null) {
            Mqtt5MessageEncoderUtil.encodeProperty(21, enhancedAuth.getMethod(), byteBuf);
            Mqtt5MessageEncoderUtil.encodeNullableProperty(22, enhancedAuth.getRawData(), byteBuf);
        }
        MqttConnectRestrictions restrictions = mqttConnectStateless.getRestrictions();
        if (restrictions != MqttConnectRestrictions.DEFAULT) {
            Mqtt5MessageEncoderUtil.encodeShortProperty(33, restrictions.getReceiveMaximum(), 65535, byteBuf);
            Mqtt5MessageEncoderUtil.encodeIntProperty(39, restrictions.getMaximumPacketSize(), 268435460L, byteBuf);
            Mqtt5MessageEncoderUtil.encodeShortProperty(34, restrictions.getTopicAliasMaximum(), 0, byteBuf);
            Mqtt5MessageEncoderUtil.encodeBooleanProperty(25, restrictions.isRequestResponseInformation(), false, byteBuf);
            Mqtt5MessageEncoderUtil.encodeBooleanProperty(23, restrictions.isRequestProblemInformation(), true, byteBuf);
        }
        if (i11 == 0) {
            mqttStatefulConnect.getUserProperties().encode(byteBuf);
        }
    }

    private void encodeVariableHeader(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf, int i10, int i11) {
        MqttConnect mqttConnectStateless = mqttStatefulConnect.stateless();
        MqttUtf8StringImpl.PROTOCOL_NAME.encode(byteBuf);
        byteBuf.writeByte(5);
        MqttSimpleAuth rawSimpleAuth = mqttConnectStateless.getRawSimpleAuth();
        if (rawSimpleAuth != null) {
            code = rawSimpleAuth.getRawUsername() != null ? 128 : 0;
            if (rawSimpleAuth.getRawPassword() != null) {
                code |= 64;
            }
        }
        MqttWillPublish rawWillPublish = mqttConnectStateless.getRawWillPublish();
        if (rawWillPublish != null) {
            if (rawWillPublish.isRetain()) {
                code |= 32;
            }
            code = (rawWillPublish.getQos().getCode() << 3) | code | 4;
        }
        if (mqttConnectStateless.isCleanStart()) {
            code |= 2;
        }
        byteBuf.writeByte(code);
        byteBuf.writeShort(mqttConnectStateless.getKeepAlive());
        encodeProperties(mqttStatefulConnect, byteBuf, i10, i11);
    }

    private void encodeWillPublish(@NotNull MqttConnect mqttConnect, @NotNull ByteBuf byteBuf, int i10) {
        MqttWillPublish rawWillPublish = mqttConnect.getRawWillPublish();
        if (rawWillPublish != null) {
            MqttVariableByteInteger.encode(i10, byteBuf);
            this.publishEncoder.encodeFixedProperties(rawWillPublish, byteBuf);
            rawWillPublish.getUserProperties().encode(byteBuf);
            Mqtt5MessageEncoderUtil.encodeIntProperty(24, rawWillPublish.getDelayInterval(), 0L, byteBuf);
            rawWillPublish.getTopic().encode(byteBuf);
            MqttMessageEncoderUtil.encodeOrEmpty(rawWillPublish.getRawPayload(), byteBuf);
        }
    }

    private int propertyLength(@NotNull MqttStatefulConnect mqttStatefulConnect) {
        MqttConnect mqttConnectStateless = mqttStatefulConnect.stateless();
        int iIntPropertyEncodedLength = Mqtt5MessageEncoderUtil.intPropertyEncodedLength(mqttConnectStateless.getSessionExpiryInterval(), 0L);
        MqttConnectRestrictions restrictions = mqttConnectStateless.getRestrictions();
        if (restrictions != MqttConnectRestrictions.DEFAULT) {
            iIntPropertyEncodedLength = iIntPropertyEncodedLength + Mqtt5MessageEncoderUtil.shortPropertyEncodedLength(restrictions.getReceiveMaximum(), 65535) + Mqtt5MessageEncoderUtil.intPropertyEncodedLength(restrictions.getMaximumPacketSize(), 268435460L) + Mqtt5MessageEncoderUtil.shortPropertyEncodedLength(restrictions.getTopicAliasMaximum(), 0) + Mqtt5MessageEncoderUtil.booleanPropertyEncodedLength(restrictions.isRequestResponseInformation(), false) + Mqtt5MessageEncoderUtil.booleanPropertyEncodedLength(restrictions.isRequestProblemInformation(), true);
        }
        int iEncodedLength = mqttStatefulConnect.getUserProperties().encodedLength() + iIntPropertyEncodedLength;
        MqttEnhancedAuth enhancedAuth = mqttStatefulConnect.getEnhancedAuth();
        return enhancedAuth != null ? iEncodedLength + Mqtt5MessageEncoderUtil.propertyEncodedLength(enhancedAuth.getMethod()) + Mqtt5MessageEncoderUtil.nullablePropertyEncodedLength(enhancedAuth.getRawData()) : iEncodedLength;
    }

    private int remainingLength(int i10, int i11, int i12) {
        return MqttMessageEncoderUtil.encodedLengthWithHeader(i11) + i10 + (i12 == -1 ? 0 : MqttMessageEncoderUtil.encodedLengthWithHeader(i12));
    }

    private int remainingLengthWithoutProperties(@NotNull MqttStatefulConnect mqttStatefulConnect) {
        MqttConnect mqttConnectStateless = mqttStatefulConnect.stateless();
        int iEncodedLength = mqttStatefulConnect.getClientIdentifier().encodedLength() + 10;
        MqttSimpleAuth rawSimpleAuth = mqttConnectStateless.getRawSimpleAuth();
        if (rawSimpleAuth != null) {
            iEncodedLength = MqttMessageEncoderUtil.nullableEncodedLength(rawSimpleAuth.getRawPassword()) + MqttMessageEncoderUtil.nullableEncodedLength(rawSimpleAuth.getRawUsername()) + iEncodedLength;
        }
        MqttWillPublish rawWillPublish = mqttConnectStateless.getRawWillPublish();
        if (rawWillPublish == null) {
            return iEncodedLength;
        }
        return MqttMessageEncoderUtil.encodedOrEmptyLength(rawWillPublish.getRawPayload()) + rawWillPublish.getTopic().encodedLength() + iEncodedLength;
    }

    private int willPropertyLength(@NotNull MqttStatefulConnect mqttStatefulConnect) {
        MqttWillPublish rawWillPublish = mqttStatefulConnect.stateless().getRawWillPublish();
        if (rawWillPublish == null) {
            return -1;
        }
        int iEncodedLength = rawWillPublish.getUserProperties().encodedLength() + this.publishEncoder.fixedPropertyLength(rawWillPublish) + Mqtt5MessageEncoderUtil.intPropertyEncodedLength(rawWillPublish.getDelayInterval(), 0L);
        if (MqttVariableByteInteger.isInRange(iEncodedLength)) {
            return iEncodedLength;
        }
        throw new MqttEncodeException("Will properties exceeded maximum length.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoder
    @NotNull
    public ByteBuf encode(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull MqttEncoderContext mqttEncoderContext) {
        int iPropertyLength = propertyLength(mqttStatefulConnect);
        int iWillPropertyLength = willPropertyLength(mqttStatefulConnect);
        int iRemainingLengthWithoutProperties = remainingLengthWithoutProperties(mqttStatefulConnect);
        int iRemainingLength = remainingLength(iRemainingLengthWithoutProperties, iPropertyLength, iWillPropertyLength);
        int iPropertyLength2 = iPropertyLength;
        int iRemainingLength2 = iRemainingLength;
        int i10 = 0;
        int iEncodedPacketLength = MqttMessageEncoderUtil.encodedPacketLength(iRemainingLength);
        while (iEncodedPacketLength > mqttEncoderContext.getMaximumPacketSize()) {
            i10++;
            iPropertyLength2 = propertyLength(mqttStatefulConnect, iPropertyLength2, i10);
            if (iPropertyLength2 < 0) {
                throw MqttMessageEncoderUtil.maximumPacketSizeExceeded(mqttStatefulConnect, iEncodedPacketLength, mqttEncoderContext.getMaximumPacketSize());
            }
            iRemainingLength2 = remainingLength(iRemainingLengthWithoutProperties, iPropertyLength2, iWillPropertyLength);
            iEncodedPacketLength = MqttMessageEncoderUtil.encodedPacketLength(iRemainingLength2);
        }
        return encode(mqttStatefulConnect, mqttEncoderContext, iEncodedPacketLength, iRemainingLength2, iPropertyLength2, iWillPropertyLength, i10);
    }

    @NotNull
    private ByteBuf encode(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull MqttEncoderContext mqttEncoderContext, int i10, int i11, int i12, int i13, int i14) {
        ByteBuf byteBufIoBuffer = mqttEncoderContext.getAllocator().ioBuffer(i10, i10);
        encode(mqttStatefulConnect, byteBufIoBuffer, i11, i12, i13, i14);
        return byteBufIoBuffer;
    }

    private int propertyLength(@NotNull MqttStatefulConnect mqttStatefulConnect, int i10, int i11) {
        if (i11 == 0) {
            return i10;
        }
        if (i11 != 1) {
            return -1;
        }
        return i10 - mqttStatefulConnect.getUserProperties().encodedLength();
    }

    private void encode(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf, int i10, int i11, int i12, int i13) {
        encodeFixedHeader(byteBuf, i10);
        encodeVariableHeader(mqttStatefulConnect, byteBuf, i11, i13);
        encodePayload(mqttStatefulConnect, byteBuf, i12);
    }
}