package kotlin.uuid;

import androidx.camera.camera2.internal.o3;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: UuidJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u0012\u001a\u00020\u0011*\u00020\n2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\u0011*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u0014\u0010\u001e\u001a\u00020\u0000*\u00020\u001dH\u0087\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0014\u0010 \u001a\u00020\u001d*\u00020\u0000H\u0087\b¢\u0006\u0004\b \u0010!\u001a\u0013\u0010#\u001a\u00020\u0000*\u00020\"H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001b\u0010%\u001a\u00020\u0000*\u00020\"2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010'\u001a\u00020\"*\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b'\u0010(\u001a#\u0010)\u001a\u00020\"*\u00020\"2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b)\u0010*\u001a\u0014\u0010+\u001a\u00020\n*\u00020\nH\u0080\b¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lkotlin/uuid/Uuid;", "h", "()Lkotlin/uuid/Uuid;", "uuid", "", "i", "(Lkotlin/uuid/Uuid;)Ljava/lang/Object;", "", "", "index", "", "b", "([BI)J", "dst", "dstOffset", "startIndex", "endIndex", "", "a", "(J[BIII)V", "value", "j", "([BIJ)V", "", "hexDashString", "n", "(Ljava/lang/String;)Lkotlin/uuid/Uuid;", "hexString", "m", "Ljava/util/UUID;", "l", "(Ljava/util/UUID;)Lkotlin/uuid/Uuid;", "k", "(Lkotlin/uuid/Uuid;)Ljava/util/UUID;", "Ljava/nio/ByteBuffer;", "c", "(Ljava/nio/ByteBuffer;)Lkotlin/uuid/Uuid;", "d", "(Ljava/nio/ByteBuffer;I)Lkotlin/uuid/Uuid;", "f", "(Ljava/nio/ByteBuffer;Lkotlin/uuid/Uuid;)Ljava/nio/ByteBuffer;", "e", "(Ljava/nio/ByteBuffer;ILkotlin/uuid/Uuid;)Ljava/nio/ByteBuffer;", "g", "(J)J", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
@SourceDebugExtension({"SMAP\nUuidJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n1#1,277:1\n277#1:278\n277#1:279\n277#1:280\n277#1:281\n277#1:282\n277#1:283\n277#1:284\n277#1:285\n*S KotlinDebug\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n139#1:278\n140#1:279\n184#1:280\n185#1:281\n224#1:282\n225#1:283\n271#1:284\n272#1:285\n*E\n"})
class b {
    @ExperimentalUuidApi
    public static final void a(long j10, @l byte[] dst, int i10, int i11, int i12) {
        Intrinsics.p(dst, "dst");
        c.r(j10, dst, i10, i11, i12);
    }

    @ExperimentalUuidApi
    public static final long b(@l byte[] bArr, int i10) {
        Intrinsics.p(bArr, "<this>");
        return c.s(bArr, i10);
    }

    @SinceKotlin(version = "2.0")
    @l
    @ExperimentalUuidApi
    public static final Uuid c(@l ByteBuffer byteBuffer) {
        Intrinsics.p(byteBuffer, "<this>");
        if (byteBuffer.position() + 15 >= byteBuffer.limit()) {
            throw new BufferUnderflowException();
        }
        long jReverseBytes = byteBuffer.getLong();
        long jReverseBytes2 = byteBuffer.getLong();
        if (Intrinsics.g(byteBuffer.order(), ByteOrder.LITTLE_ENDIAN)) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
        }
        return Uuid.f108917c.b(jReverseBytes, jReverseBytes2);
    }

    @SinceKotlin(version = "2.0")
    @l
    @ExperimentalUuidApi
    public static final Uuid d(@l ByteBuffer byteBuffer, int i10) {
        Intrinsics.p(byteBuffer, "<this>");
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(android.support.v4.media.a.a("Negative index: ", i10));
        }
        if (i10 + 15 >= byteBuffer.limit()) {
            StringBuilder sbA = o3.a("Not enough bytes to read a uuid at index: ", i10, ", with limit: ");
            sbA.append(byteBuffer.limit());
            sbA.append(' ');
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        long jReverseBytes = byteBuffer.getLong(i10);
        long jReverseBytes2 = byteBuffer.getLong(i10 + 8);
        if (Intrinsics.g(byteBuffer.order(), ByteOrder.LITTLE_ENDIAN)) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
        }
        return Uuid.f108917c.b(jReverseBytes, jReverseBytes2);
    }

    @SinceKotlin(version = "2.0")
    @l
    @ExperimentalUuidApi
    public static final ByteBuffer e(@l ByteBuffer byteBuffer, int i10, @l Uuid uuid) {
        ByteBuffer byteBufferPutLong;
        Intrinsics.p(byteBuffer, "<this>");
        Intrinsics.p(uuid, "uuid");
        long jE = uuid.e();
        long jC = uuid.c();
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(android.support.v4.media.a.a("Negative index: ", i10));
        }
        if (i10 + 15 >= byteBuffer.limit()) {
            StringBuilder sbA = o3.a("Not enough capacity to write a uuid at index: ", i10, ", with limit: ");
            sbA.append(byteBuffer.limit());
            sbA.append(' ');
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (Intrinsics.g(byteBuffer.order(), ByteOrder.BIG_ENDIAN)) {
            byteBuffer.putLong(i10, jE);
            byteBufferPutLong = byteBuffer.putLong(i10 + 8, jC);
        } else {
            byteBuffer.putLong(i10, Long.reverseBytes(jE));
            byteBufferPutLong = byteBuffer.putLong(i10 + 8, Long.reverseBytes(jC));
        }
        Intrinsics.o(byteBufferPutLong, "toLongs(...)");
        return byteBufferPutLong;
    }

    @SinceKotlin(version = "2.0")
    @l
    @ExperimentalUuidApi
    public static final ByteBuffer f(@l ByteBuffer byteBuffer, @l Uuid uuid) {
        ByteBuffer byteBufferPutLong;
        Intrinsics.p(byteBuffer, "<this>");
        Intrinsics.p(uuid, "uuid");
        long jE = uuid.e();
        long jC = uuid.c();
        if (byteBuffer.position() + 15 >= byteBuffer.limit()) {
            throw new BufferOverflowException();
        }
        if (Intrinsics.g(byteBuffer.order(), ByteOrder.BIG_ENDIAN)) {
            byteBuffer.putLong(jE);
            byteBufferPutLong = byteBuffer.putLong(jC);
        } else {
            byteBuffer.putLong(Long.reverseBytes(jE));
            byteBufferPutLong = byteBuffer.putLong(Long.reverseBytes(jC));
        }
        Intrinsics.o(byteBufferPutLong, "toLongs(...)");
        return byteBufferPutLong;
    }

    public static final long g(long j10) {
        return Long.reverseBytes(j10);
    }

    @l
    @ExperimentalUuidApi
    public static final Uuid h() {
        byte[] bArr = new byte[16];
        a.f108927a.a().nextBytes(bArr);
        return c.w(bArr);
    }

    @l
    @ExperimentalUuidApi
    public static final Object i(@l Uuid uuid) {
        Intrinsics.p(uuid, "uuid");
        return new UuidSerialized(uuid.e(), uuid.c());
    }

    @ExperimentalUuidApi
    public static final void j(@l byte[] bArr, int i10, long j10) {
        Intrinsics.p(bArr, "<this>");
        c.t(bArr, i10, j10);
    }

    @SinceKotlin(version = "2.0")
    @l
    @ExperimentalUuidApi
    public static final UUID k(@l Uuid uuid) {
        Intrinsics.p(uuid, "<this>");
        return new UUID(uuid.e(), uuid.c());
    }

    @SinceKotlin(version = "2.0")
    @l
    @ExperimentalUuidApi
    public static final Uuid l(@l UUID uuid) {
        Intrinsics.p(uuid, "<this>");
        return Uuid.f108917c.b(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }

    @l
    @ExperimentalUuidApi
    public static final Uuid m(@l String hexString) {
        Intrinsics.p(hexString, "hexString");
        return c.x(hexString);
    }

    @l
    @ExperimentalUuidApi
    public static final Uuid n(@l String hexDashString) {
        Intrinsics.p(hexDashString, "hexDashString");
        return c.y(hexDashString);
    }
}