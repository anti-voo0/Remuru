package com.hivemq.client.internal.util;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
public final class ByteBufferUtil {
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    private ByteBufferUtil() {
    }

    @NotNull
    public static ByteBuffer allocate(int i10, boolean z10) {
        return z10 ? ByteBuffer.allocateDirect(i10) : ByteBuffer.allocate(i10);
    }

    public static byte[] copyBytes(@Nullable ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.duplicate().get(bArr);
        return bArr;
    }

    public static byte[] getBytes(@NotNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            byte[] bArrArray = byteBuffer.array();
            if (byteBuffer.arrayOffset() == 0 && bArrArray.length == byteBuffer.remaining()) {
                return bArrArray;
            }
        }
        return copyBytes(byteBuffer);
    }

    @NotNull
    public static Optional<ByteBuffer> optionalReadOnly(@Nullable ByteBuffer byteBuffer) {
        return byteBuffer == null ? Optional.empty() : Optional.of(byteBuffer.asReadOnlyBuffer());
    }

    @Nullable
    public static ByteBuffer slice(@Nullable ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.slice();
    }

    @Nullable
    public static ByteBuffer wrap(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return ByteBuffer.wrap(bArr);
    }
}