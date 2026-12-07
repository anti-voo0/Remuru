package com.hivemq.client.internal.mqtt.codec.encoder.mqtt5;

import com.hivemq.client.internal.mqtt.datatypes.MqttBinaryData;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PayloadFormatIndicator;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class Mqtt5MessageEncoderUtil {
    private Mqtt5MessageEncoderUtil() {
    }

    static int booleanPropertyEncodedLength(boolean z10, boolean z11) {
        return z10 == z11 ? 0 : 2;
    }

    static void encodeBooleanProperty(int i10, boolean z10, boolean z11, @NotNull ByteBuf byteBuf) {
        if (z10 != z11) {
            byteBuf.writeByte(i10);
            byteBuf.writeByte(z10 ? 1 : 0);
        }
    }

    static void encodeIntProperty(int i10, long j10, long j11, @NotNull ByteBuf byteBuf) {
        if (j10 != j11) {
            byteBuf.writeByte(i10);
            byteBuf.writeInt((int) j10);
        }
    }

    static void encodeNullableProperty(int i10, @Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull ByteBuf byteBuf) {
        if (mqttUtf8StringImpl != null) {
            encodeProperty(i10, mqttUtf8StringImpl, byteBuf);
        }
    }

    static void encodeProperty(int i10, @NotNull MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull ByteBuf byteBuf) {
        byteBuf.writeByte(i10);
        mqttUtf8StringImpl.encode(byteBuf);
    }

    static void encodeShortProperty(int i10, int i11, int i12, @NotNull ByteBuf byteBuf) {
        if (i11 != i12) {
            byteBuf.writeByte(i10);
            byteBuf.writeShort(i11);
        }
    }

    static void encodeVariableByteIntegerProperty(int i10, int i11, @NotNull ByteBuf byteBuf) {
        byteBuf.writeByte(i10);
        MqttVariableByteInteger.encode(i11, byteBuf);
    }

    static int intPropertyEncodedLength(long j10, long j11) {
        return j10 == j11 ? 0 : 5;
    }

    static int nullablePropertyEncodedLength(@Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator) {
        return mqtt5PayloadFormatIndicator == null ? 0 : 2;
    }

    static int propertyEncodedLength(@NotNull MqttUtf8StringImpl mqttUtf8StringImpl) {
        return mqttUtf8StringImpl.encodedLength() + 1;
    }

    static int shortPropertyEncodedLength(int i10, int i11) {
        return i10 == i11 ? 0 : 3;
    }

    static int variableByteIntegerPropertyEncodedLength(int i10) {
        return MqttVariableByteInteger.encodedLength(i10) + 1;
    }

    static void encodeNullableProperty(int i10, @Nullable ByteBuffer byteBuffer, @NotNull ByteBuf byteBuf) {
        if (byteBuffer != null) {
            byteBuf.writeByte(i10);
            MqttBinaryData.encode(byteBuffer, byteBuf);
        }
    }

    static int nullablePropertyEncodedLength(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl) {
        if (mqttUtf8StringImpl == null) {
            return 0;
        }
        return propertyEncodedLength(mqttUtf8StringImpl);
    }

    static int variableByteIntegerPropertyEncodedLength(int i10, int i11) {
        if (i10 == i11) {
            return 0;
        }
        return variableByteIntegerPropertyEncodedLength(i10);
    }

    static void encodeVariableByteIntegerProperty(int i10, int i11, long j10, @NotNull ByteBuf byteBuf) {
        if (i11 != j10) {
            encodeVariableByteIntegerProperty(i10, i11, byteBuf);
        }
    }

    static int nullablePropertyEncodedLength(@Nullable ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return 0;
        }
        return MqttBinaryData.encodedLength(byteBuffer) + 1;
    }

    static void encodeNullableProperty(int i10, @Nullable Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator, @NotNull ByteBuf byteBuf) {
        if (mqtt5PayloadFormatIndicator != null) {
            byteBuf.writeByte(i10);
            byteBuf.writeByte(mqtt5PayloadFormatIndicator.getCode());
        }
    }
}