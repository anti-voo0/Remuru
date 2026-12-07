package androidx.room.util;

import androidx.annotation.c1;
import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UUIDUtil.jvmAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "bytes", "Ljava/util/UUID;", "a", "([B)Ljava/util/UUID;", "uuid", "b", "(Ljava/util/UUID;)[B", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "UUIDUtil")
public final class y {
    @qd.l
    public static final UUID a(@qd.l byte[] bytes) {
        Intrinsics.p(bytes, "bytes");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    @qd.l
    public static final byte[] b(@qd.l UUID uuid) {
        Intrinsics.p(uuid, "uuid");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        Intrinsics.o(bArrArray, "array(...)");
        return bArrArray;
    }
}