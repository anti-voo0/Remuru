package com.hivemq.client.internal.mqtt.codec.encoder;

import android.support.v4.media.b;
import com.hivemq.client.internal.mqtt.datatypes.MqttBinaryData;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.exceptions.MqttEncodeException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttMessageEncoderUtil {
    private MqttMessageEncoderUtil() {
    }

    public static void encodeNullable(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull ByteBuf byteBuf) {
        if (mqttUtf8StringImpl != null) {
            mqttUtf8StringImpl.encode(byteBuf);
        }
    }

    public static void encodeOrEmpty(@Nullable ByteBuffer byteBuffer, @NotNull ByteBuf byteBuf) {
        if (byteBuffer != null) {
            MqttBinaryData.encode(byteBuffer, byteBuf);
        } else {
            MqttBinaryData.encodeEmpty(byteBuf);
        }
    }

    public static int encodedLengthWithHeader(int i10) {
        return MqttVariableByteInteger.encodedLength(i10) + i10;
    }

    public static int encodedOrEmptyLength(@Nullable ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return 2;
        }
        return MqttBinaryData.encodedLength(byteBuffer);
    }

    public static int encodedPacketLength(int i10) {
        return encodedLengthWithHeader(i10) + 1;
    }

    @NotNull
    public static MqttEncodeException maximumPacketSizeExceeded(@NotNull MqttMessage mqttMessage, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mqttMessage.getType());
        sb2.append(" exceeded maximum packet size, minimal possible encoded length: ");
        sb2.append(i10);
        sb2.append(", maximum: ");
        return new MqttEncodeException(b.a(sb2, i11, "."));
    }

    public static int nullableEncodedLength(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl) {
        if (mqttUtf8StringImpl == null) {
            return 0;
        }
        return mqttUtf8StringImpl.encodedLength();
    }

    public static void encodeNullable(@Nullable ByteBuffer byteBuffer, @NotNull ByteBuf byteBuf) {
        if (byteBuffer != null) {
            MqttBinaryData.encode(byteBuffer, byteBuf);
        }
    }

    public static int nullableEncodedLength(@Nullable ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return 0;
        }
        return MqttBinaryData.encodedLength(byteBuffer);
    }
}