package com.hivemq.client.internal.mqtt.codec.decoder.mqtt5;

import android.support.v4.media.a;
import androidx.camera.camera2.internal.q2;
import androidx.camera.core.k;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderContext;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoderException;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoderUtil;
import com.hivemq.client.internal.mqtt.datatypes.MqttBinaryData;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertyImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttVariableByteInteger;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class Mqtt5MessageDecoderUtil {
    private Mqtt5MessageDecoderUtil() {
    }

    static boolean booleanOnlyOnce(boolean z10, @NotNull String str, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        if (z10) {
            throw moreThanOnce(str);
        }
        if (byteBuf.readableBytes() < 1) {
            throw malformedPropertyLength();
        }
        byte b10 = byteBuf.readByte();
        if (b10 == 0) {
            return false;
        }
        if (b10 == 1) {
            return true;
        }
        throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, q2.a("malformed boolean for ", str));
    }

    private static void checkProblemInformationRequested(@NotNull String str, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        if (!mqttDecoderContext.isProblemInformationRequested()) {
            throw new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, k.a(str, " must not be included if problem information is not requested"));
        }
    }

    static void checkPropertyLengthNoPayload(@NotNull ByteBuf byteBuf) throws MqttDecoderException {
        int iDecode = MqttVariableByteInteger.decode(byteBuf);
        if (iDecode < 0) {
            throw malformedPropertyLength();
        }
        if (byteBuf.readableBytes() != iDecode) {
            if (byteBuf.readableBytes() >= iDecode) {
                throw new MqttDecoderException("must not have a payload");
            }
            throw MqttMessageDecoderUtil.remainingLengthTooShort();
        }
    }

    @NotNull
    static ByteBuffer decodeAuthData(@Nullable ByteBuffer byteBuffer, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        return decodeBinaryDataOnlyOnce(byteBuffer, "auth data", byteBuf, mqttDecoderContext.useDirectBufferAuth());
    }

    @NotNull
    static MqttUtf8StringImpl decodeAuthMethod(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        return decodeUTF8StringOnlyOnce(mqttUtf8StringImpl, "auth method", byteBuf);
    }

    @NotNull
    static ByteBuffer decodeBinaryDataOnlyOnce(@Nullable ByteBuffer byteBuffer, @NotNull String str, @NotNull ByteBuf byteBuf, boolean z10) throws MqttDecoderException {
        if (byteBuffer != null) {
            throw moreThanOnce(str);
        }
        ByteBuffer byteBufferDecode = MqttBinaryData.decode(byteBuf, z10);
        if (byteBufferDecode != null) {
            return byteBufferDecode;
        }
        throw new MqttDecoderException(q2.a("malformed binary data for ", str));
    }

    static int decodePropertyIdentifier(@NotNull ByteBuf byteBuf) throws MqttDecoderException {
        int iDecode = MqttVariableByteInteger.decode(byteBuf);
        if (iDecode >= 0) {
            return iDecode;
        }
        throw new MqttDecoderException("malformed property identifier");
    }

    static int decodePropertyLength(@NotNull ByteBuf byteBuf) throws MqttDecoderException {
        int iDecode = MqttVariableByteInteger.decode(byteBuf);
        if (iDecode < 0) {
            throw malformedPropertyLength();
        }
        if (byteBuf.readableBytes() >= iDecode) {
            return iDecode;
        }
        throw MqttMessageDecoderUtil.remainingLengthTooShort();
    }

    @NotNull
    static MqttUtf8StringImpl decodeReasonString(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        return decodeUTF8StringOnlyOnce(mqttUtf8StringImpl, "reason string", byteBuf);
    }

    @NotNull
    static MqttUtf8StringImpl decodeReasonStringIfRequested(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        checkProblemInformationRequested("reason string", mqttDecoderContext);
        return decodeReasonString(mqttUtf8StringImpl, byteBuf);
    }

    @NotNull
    static MqttUtf8StringImpl decodeServerReference(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        return decodeUTF8StringOnlyOnce(mqttUtf8StringImpl, "server reference", byteBuf);
    }

    static long decodeSessionExpiryInterval(long j10, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        return unsignedIntOnlyOnce(j10, -1L, "session expiry interval", byteBuf);
    }

    @NotNull
    static MqttUtf8StringImpl decodeUTF8StringOnlyOnce(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @NotNull String str, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        if (mqttUtf8StringImpl != null) {
            throw moreThanOnce(str);
        }
        MqttUtf8StringImpl mqttUtf8StringImplDecode = MqttUtf8StringImpl.decode(byteBuf);
        if (mqttUtf8StringImplDecode != null) {
            return mqttUtf8StringImplDecode;
        }
        throw MqttMessageDecoderUtil.malformedUTF8String(str);
    }

    @NotNull
    static ImmutableList.Builder<MqttUserPropertyImpl> decodeUserProperty(@Nullable ImmutableList.Builder<MqttUserPropertyImpl> builder, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        MqttUserPropertyImpl mqttUserPropertyImplDecode = MqttUserPropertyImpl.decode(byteBuf);
        if (mqttUserPropertyImplDecode == null) {
            throw new MqttDecoderException("malformed user property");
        }
        if (builder == null) {
            builder = ImmutableList.builder();
        }
        builder.add(mqttUserPropertyImplDecode);
        return builder;
    }

    @NotNull
    static ImmutableList.Builder<MqttUserPropertyImpl> decodeUserPropertyIfRequested(@Nullable ImmutableList.Builder<MqttUserPropertyImpl> builder, @NotNull ByteBuf byteBuf, @NotNull MqttDecoderContext mqttDecoderContext) throws MqttDecoderException {
        checkProblemInformationRequested("user property", mqttDecoderContext);
        return decodeUserProperty(builder, byteBuf);
    }

    @NotNull
    static MqttDecoderException malformedPropertyLength() {
        return new MqttDecoderException("malformed properties length");
    }

    @NotNull
    static MqttDecoderException moreThanOnce(@NotNull String str) {
        return new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, k.a(str, " must not be included more than once"));
    }

    @NotNull
    static MqttDecoderException noReasonCodes() {
        return new MqttDecoderException(Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "must contain at least one reason code");
    }

    static short unsignedByteOnlyOnce(boolean z10, @NotNull String str, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        if (z10) {
            throw moreThanOnce(str);
        }
        if (byteBuf.readableBytes() >= 1) {
            return byteBuf.readUnsignedByte();
        }
        throw malformedPropertyLength();
    }

    static long unsignedIntOnlyOnce(boolean z10, @NotNull String str, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        if (z10) {
            throw moreThanOnce(str);
        }
        if (byteBuf.readableBytes() >= 4) {
            return byteBuf.readUnsignedInt();
        }
        throw malformedPropertyLength();
    }

    static int unsignedShortOnlyOnce(boolean z10, @NotNull String str, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        if (z10) {
            throw moreThanOnce(str);
        }
        if (byteBuf.readableBytes() >= 2) {
            return byteBuf.readUnsignedShort();
        }
        throw malformedPropertyLength();
    }

    @NotNull
    static MqttDecoderException wrongProperty(int i10) {
        return new MqttDecoderException(a.a("wrong property with identifier ", i10));
    }

    @NotNull
    static MqttDecoderException wrongReasonCode() {
        return new MqttDecoderException("wrong reason code");
    }

    static long unsignedIntOnlyOnce(long j10, long j11, @NotNull String str, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        return unsignedIntOnlyOnce(j10 != j11, str, byteBuf);
    }

    static int unsignedShortOnlyOnce(int i10, int i11, @NotNull String str, @NotNull ByteBuf byteBuf) throws MqttDecoderException {
        return unsignedShortOnlyOnce(i10 != i11, str, byteBuf);
    }
}