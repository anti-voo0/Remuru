package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ByteBufferUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttBinaryData {
    public static final int EMPTY_LENGTH = 2;
    public static final int MAX_LENGTH = 65535;

    private MqttBinaryData() {
    }

    public static byte[] decode(@NotNull ByteBuf byteBuf) {
        int unsignedShort;
        if (byteBuf.readableBytes() < 2 || byteBuf.readableBytes() < (unsignedShort = byteBuf.readUnsignedShort())) {
            return null;
        }
        byte[] bArr = new byte[unsignedShort];
        byteBuf.readBytes(bArr);
        return bArr;
    }

    public static void encode(byte[] bArr, @NotNull ByteBuf byteBuf) {
        byteBuf.writeShort(bArr.length);
        byteBuf.writeBytes(bArr);
    }

    public static void encodeEmpty(@NotNull ByteBuf byteBuf) {
        byteBuf.writeShort(0);
    }

    public static int encodedLength(byte[] bArr) {
        return bArr.length + 2;
    }

    public static boolean isInRange(byte[] bArr) {
        return bArr.length <= 65535;
    }

    public static int encodedLength(@NotNull ByteBuffer byteBuffer) {
        return byteBuffer.remaining() + 2;
    }

    public static boolean isInRange(@NotNull ByteBuffer byteBuffer) {
        return byteBuffer.remaining() <= 65535;
    }

    public static void encode(@NotNull ByteBuffer byteBuffer, @NotNull ByteBuf byteBuf) {
        byteBuf.writeShort(byteBuffer.remaining());
        byteBuf.writeBytes(byteBuffer.duplicate());
    }

    @Nullable
    public static ByteBuffer decode(@NotNull ByteBuf byteBuf, boolean z10) {
        int unsignedShort;
        if (byteBuf.readableBytes() < 2 || byteBuf.readableBytes() < (unsignedShort = byteBuf.readUnsignedShort())) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBufferUtil.allocate(unsignedShort, z10);
        byteBuf.readBytes(byteBufferAllocate);
        byteBufferAllocate.position(0);
        return byteBufferAllocate;
    }
}