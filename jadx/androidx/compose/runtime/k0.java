package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: CompositeKeyHashCode.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\u001a\u001c\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0001H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a \u0010\u0007\u001a\u00020\u0006*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a\u0018\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a(\u0010\u000e\u001a\u00020\u0000*\u00060\u0000j\u0002`\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a(\u0010\u0010\u001a\u00020\u0000*\u00060\u0000j\u0002`\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\u0010\u0010\u000f\u001a(\u0010\u0011\u001a\u00020\u0000*\u00060\u0000j\u0002`\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\u0011\u0010\u000f\u001a,\u0010\u0012\u001a\u00020\u0000*\u00060\u0000j\u0002`\u00012\n\u0010\f\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\r\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016*\n\u0010\u0018\"\u00020\u00002\u00020\u0000¨\u0006\u0019"}, d2 = {"", "Landroidx/compose/runtime/CompositeKeyHashCode;", "e", "(J)J", "", "radix", "", "f", "(JI)Ljava/lang/String;", "initial", "a", "(I)J", "segment", "shift", "d", "(JII)J", "g", "b", "c", "(JJI)J", "I", "CompositeKeyHashSizeBits", "J", "EmptyCompositeKeyHashCode", "CompositeKeyHashCode", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "CompositeKeyHashCode_jvmKt")
@SourceDebugExtension({"SMAP\nCompositeKeyHashCode.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositeKeyHashCode.jvmAndAndroid.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 2 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n*L\n1#1,50:1\n35#2:51\n27#2:52\n35#2:53\n35#2:54\n*S KotlinDebug\n*F\n+ 1 CompositeKeyHashCode.jvmAndAndroid.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n*L\n34#1:51\n37#1:52\n40#1:53\n45#1:54\n*E\n"})
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f30820a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f30821b = 0;

    public static final long a(int i10) {
        return i10;
    }

    public static final long b(long j10, int i10, int i11) {
        return j10 ^ Long.rotateLeft(i10, i11);
    }

    public static final long c(long j10, long j11, int i10) {
        return j10 ^ Long.rotateLeft(j11, i10);
    }

    public static final long d(long j10, int i10, int i11) {
        return Long.rotateLeft(j10, i11) ^ ((long) i10);
    }

    public static final long e(long j10) {
        return j10;
    }

    @qd.l
    public static final String f(long j10, int i10) {
        CharsKt.a(i10);
        String string = Long.toString(j10, i10);
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public static final long g(long j10, int i10, int i11) {
        return Long.rotateRight(j10 ^ ((long) i10), i11);
    }
}