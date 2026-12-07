package com.hivemq.client.internal.mqtt.codec.encoder.mqtt3;

import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttStatefulConnect;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class Mqtt3ConnectEncoder extends Mqtt3MessageEncoder<MqttStatefulConnect> {
    private static final int FIXED_HEADER = Mqtt3MessageType.CONNECT.getCode() << 4;
    private static final byte PROTOCOL_VERSION = 4;
    private static final int VARIABLE_HEADER_FIXED_LENGTH = 10;

    @Inject
    Mqtt3ConnectEncoder() {
    }

    private void encodeFixedHeader(@NotNull ByteBuf byteBuf, int i10) {
        byteBuf.writeByte(FIXED_HEADER);
        MqttVariableByteInteger.encode(i10, byteBuf);
    }

    private void encodePayload(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf) {
        mqttStatefulConnect.getClientIdentifier().encode(byteBuf);
        encodeWillPublish(mqttStatefulConnect, byteBuf);
        MqttSimpleAuth rawSimpleAuth = mqttStatefulConnect.stateless().getRawSimpleAuth();
        if (rawSimpleAuth != null) {
            MqttMessageEncoderUtil.encodeNullable(rawSimpleAuth.getRawUsername(), byteBuf);
            MqttMessageEncoderUtil.encodeNullable(rawSimpleAuth.getRawPassword(), byteBuf);
        }
    }

    private void encodeVariableHeader(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf) {
        MqttConnect mqttConnectStateless = mqttStatefulConnect.stateless();
        MqttUtf8StringImpl.PROTOCOL_NAME.encode(byteBuf);
        byteBuf.writeByte(4);
        MqttSimpleAuth rawSimpleAuth = mqttConnectStateless.getRawSimpleAuth();
        if (rawSimpleAuth != null) {
            code = rawSimpleAuth.getRawUsername() != null ? 128 : 0;
            if (rawSimpleAuth.getRawPassword() != null) {
                code |= 64;
            }
        }
        MqttWillPublish rawWillPublish = mqttConnectStateless.getRawWillPublish();
        if (rawWillPublish != null) {
            code = code | 4 | (rawWillPublish.getQos().getCode() << 3);
            if (rawWillPublish.isRetain()) {
                code |= 32;
            }
        }
        if (mqttConnectStateless.isCleanStart()) {
            code |= 2;
        }
        byteBuf.writeByte(code);
        byteBuf.writeShort(mqttConnectStateless.getKeepAlive());
    }

    private void encodeWillPublish(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf) {
        MqttWillPublish rawWillPublish = mqttStatefulConnect.stateless().getRawWillPublish();
        if (rawWillPublish != null) {
            rawWillPublish.getTopic().encode(byteBuf);
            MqttMessageEncoderUtil.encodeNullable(rawWillPublish.getRawPayload(), byteBuf);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt3.Mqtt3MessageEncoder
    public void encode(@NotNull MqttStatefulConnect mqttStatefulConnect, @NotNull ByteBuf byteBuf, int i10) {
        encodeFixedHeader(byteBuf, i10);
        encodeVariableHeader(mqttStatefulConnect, byteBuf);
        encodePayload(mqttStatefulConnect, byteBuf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.hivemq.client.internal.mqtt.codec.encoder.mqtt3.Mqtt3MessageEncoder
    public int remainingLength(@NotNull MqttStatefulConnect mqttStatefulConnect) {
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
}