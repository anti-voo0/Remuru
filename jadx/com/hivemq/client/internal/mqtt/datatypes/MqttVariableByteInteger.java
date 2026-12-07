package com.hivemq.client.internal.mqtt.datatypes;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttVariableByteInteger {
    private static final int CONTINUATION_BIT_MASK = 128;
    public static final int FOUR_BYTES_MAX_VALUE = 268435455;
    public static final int MAXIMUM_PACKET_SIZE_LIMIT = 268435460;
    private static final int MAX_SHIFT = 21;
    public static final int NOT_ENOUGH_BYTES = -1;
    public static final int NOT_MINIMUM_BYTES = -3;
    private static final int ONE_BYTE_MAX_VALUE = 127;
    private static final int THREE_BYTES_MAX_VALUE = 2097151;
    public static final int TOO_LARGE = -2;
    private static final int TWO_BYTES_MAX_VALUE = 16383;
    private static final byte VALUE_BITS = 7;
    private static final int VALUE_MASK = 127;

    private MqttVariableByteInteger() {
    }

    public static int decode(@NotNull ByteBuf byteBuf) {
        byte b10 = 0;
        int i10 = 0;
        while (b10 <= 21) {
            if (!byteBuf.isReadable()) {
                return -1;
            }
            byte b11 = byteBuf.readByte();
            i10 += (b11 & 127) << b10;
            b10 = (byte) (b10 + 7);
            if ((b11 & 128) == 0) {
                if (b10 <= 7 || b11 != 0) {
                    return i10;
                }
                return -3;
            }
        }
        return -2;
    }

    public static void encode(int i10, @NotNull ByteBuf byteBuf) {
        do {
            int i11 = i10 & 127;
            i10 >>>= 7;
            if (i10 > 0) {
                i11 |= 128;
            }
            byteBuf.writeByte(i11);
        } while (i10 > 0);
    }

    public static int encodedLength(int i10) {
        if (i10 <= 127) {
            return 1;
        }
        if (i10 > TWO_BYTES_MAX_VALUE) {
            return i10 > THREE_BYTES_MAX_VALUE ? 4 : 3;
        }
        return 2;
    }

    public static boolean isInRange(int i10) {
        return i10 >= 0 && i10 <= 268435455;
    }
}