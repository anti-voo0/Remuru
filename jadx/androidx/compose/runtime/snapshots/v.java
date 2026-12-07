package androidx.compose.runtime.snapshots;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapshotId.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0018\u001a$\u0010\u0004\u001a\u00020\u0003*\u00060\u0000j\u0002`\u00012\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\n¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0006\u001a\u00020\u0003*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080\n¢\u0006\u0004\b\u0006\u0010\u0007\u001a$\u0010\b\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080\n¢\u0006\u0004\b\b\u0010\t\u001a(\u0010\n\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0080\n¢\u0006\u0004\b\n\u0010\u000b\u001a$\u0010\f\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080\n¢\u0006\u0004\b\f\u0010\t\u001a$\u0010\r\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080\n¢\u0006\u0004\b\r\u0010\t\u001a$\u0010\u000e\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080\n¢\u0006\u0004\b\u000e\u0010\t\u001a\u0018\u0010\u000f\u001a\u00020\u0003*\u00060\u0000j\u0002`\u0001H\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0018\u0010\u0011\u001a\u00020\u0000*\u00060\u0000j\u0002`\u0001H\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0013\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a$\u0010\u0019\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0080\n¢\u0006\u0004\b\u0019\u0010\u001a\u001a,\u0010\u001d\u001a\u00020\u001c*\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u00032\n\u0010\u001b\u001a\u00060\u0000j\u0002`\u0001H\u0080\n¢\u0006\u0004\b\u001d\u0010\u001e\u001a$\u0010\u001f\u001a\u00020\u001c*\u00060\u0014j\u0002`\u00152\n\u0010\u0002\u001a\u00060\u0014j\u0002`\u0015H\u0080\b¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010!\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0014j\u0002`\u0015H\u0080\b¢\u0006\u0004\b!\u0010\"\u001a#\u0010$\u001a\u00020\u0003*\u00060\u0014j\u0002`\u00152\n\u0010#\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b$\u0010%\u001a0\u0010(\u001a\u00020\u001c*\u00060\u0014j\u0002`\u00152\u0016\u0010'\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0001\u0012\u0004\u0012\u00020\u001c0&H\u0080\b¢\u0006\u0004\b(\u0010)\u001a/\u0010*\u001a\u00060\u0014j\u0002`\u0015*\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u00032\n\u0010#\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b*\u0010+\u001a'\u0010,\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015*\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0000¢\u0006\u0004\b,\u0010-\u001a \u0010.\u001a\u00060\u0014j\u0002`\u00152\n\u0010#\u001a\u00060\u0000j\u0002`\u0001H\u0080\b¢\u0006\u0004\b.\u0010/\u001a\u0017\u00100\u001a\u00060\u0000j\u0002`\u0001*\u00020\u0003H\u0000¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u00060\u0000j\u0002`\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b2\u0010\u0012\"\u0018\u00104\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u00103\"\u0018\u00105\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0006\u00103\"\u0014\u00107\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0004\u00106\"\u0018\u00108\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001f\u00103\"\u001d\u0010;\u001a\u00020\u0003*\u00060\u0014j\u0002`\u00158À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:*\n\u0010<\"\u00020\u00002\u00020\u0000*\n\u0010=\"\u00020\u00142\u00020\u0014¨\u0006>"}, d2 = {"", "Landroidx/compose/runtime/snapshots/SnapshotId;", "other", "", "c", "(JJ)I", "b", "(JI)I", "l", "(JI)J", "k", "(JJ)J", "j", "e", "p", "q", "(J)I", "r", "(J)J", "capacity", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "o", "(I)[J", "index", "h", "([JI)J", "value", "", "m", "([JIJ)V", "d", "([J[J)V", "f", "([J)J", "id", "a", "([JJ)I", "Lkotlin/Function1;", "block", "g", "([JLkotlin/jvm/functions/Function1;)V", "u", "([JIJ)[J", "v", "([JI)[J", "n", "(J)[J", "s", "(I)J", "t", "J", "SnapshotIdZero", "SnapshotIdMax", "I", "SnapshotIdSize", "SnapshotIdInvalidValue", "i", "([J)I", "size", "SnapshotId", "SnapshotIdArray", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "SnapshotId_jvmKt")
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f31335a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f31336b = Long.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31337c = 64;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f31338d = -1;

    public static final int a(@qd.l long[] jArr, long j10) {
        int length = jArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            long j11 = jArr[i11];
            if (j10 > j11) {
                i10 = i11 + 1;
            } else {
                if (j10 >= j11) {
                    return i11;
                }
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int b(long j10, int i10) {
        return Intrinsics.u(j10, i10);
    }

    public static final int c(long j10, long j11) {
        return Intrinsics.u(j10, j11);
    }

    public static final void d(@qd.l long[] jArr, @qd.l long[] jArr2) {
        ArraysKt.J0(jArr, jArr2, 0, 0, 0, 12, null);
    }

    public static final long e(long j10, int i10) {
        return j10 / ((long) i10);
    }

    public static final long f(@qd.l long[] jArr) {
        return jArr[0];
    }

    public static final void g(@qd.l long[] jArr, @qd.l Function1<? super Long, Unit> function1) {
        for (long j10 : jArr) {
            function1.invoke(Long.valueOf(j10));
        }
    }

    public static final long h(@qd.l long[] jArr, int i10) {
        return jArr[i10];
    }

    public static final int i(@qd.l long[] jArr) {
        return jArr.length;
    }

    public static final long j(long j10, int i10) {
        return j10 - ((long) i10);
    }

    public static final long k(long j10, long j11) {
        return j10 - j11;
    }

    public static final long l(long j10, int i10) {
        return j10 + ((long) i10);
    }

    public static final void m(@qd.l long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    @qd.l
    public static final long[] n(long j10) {
        return new long[]{j10};
    }

    @qd.l
    public static final long[] o(int i10) {
        return new long[i10];
    }

    public static final long p(long j10, int i10) {
        return j10 * ((long) i10);
    }

    public static final int q(long j10) {
        return (int) j10;
    }

    public static final long r(long j10) {
        return j10;
    }

    public static final long s(int i10) {
        return i10;
    }

    public static final long t(long j10) {
        return j10;
    }

    @qd.l
    public static final long[] u(@qd.l long[] jArr, int i10, long j10) {
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        ArraysKt.A0(jArr, jArr2, 0, 0, i10);
        ArraysKt.A0(jArr, jArr2, i10 + 1, i10, length);
        jArr2[i10] = j10;
        return jArr2;
    }

    @qd.m
    public static final long[] v(@qd.l long[] jArr, int i10) {
        int length = jArr.length;
        int i11 = length - 1;
        if (i11 == 0) {
            return null;
        }
        long[] jArr2 = new long[i11];
        if (i10 > 0) {
            ArraysKt.A0(jArr, jArr2, 0, 0, i10);
        }
        if (i10 < i11) {
            ArraysKt.A0(jArr, jArr2, i10, i10 + 1, length);
        }
        return jArr2;
    }
}