package androidx.compose.runtime.snapshots;

import androidx.camera.camera2.internal.o3;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotDoubleIndexHeap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u001f\u0010\u0016\u001a\u00060\u0013j\u0002`\u00142\f\b\u0002\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\n\u001a\u00020\u00042\n\u0010\u0018\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\n\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u0003J#\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\n\u0010\u0018\u001a\u00060\u0013j\u0002`\u0014H\u0007¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010 \u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u001a\u0010$\u001a\u00060!j\u0002`\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0016\u0010\u0005\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010&R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e¨\u0006)"}, d2 = {"Landroidx/compose/runtime/snapshots/r;", "", "<init>", "()V", "", "index", "", "j", "(I)V", "i", "a", "b", "k", "(II)V", "atLeast", "c", "()I", "handle", "d", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "default", "f", "(J)J", "value", "(J)I", "h", "l", "m", "(IJ)V", "I", "e", "size", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "[J", "values", "", "[I", "handles", "firstFreeHandle", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotDoubleIndexHeap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotDoubleIndexHeap.kt\nandroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap\n+ 2 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,201:1\n56#2:202\n59#2,2:203\n56#2:205\n32#2:206\n56#2:207\n56#2:208\n56#2:209\n56#2:210\n32#2:211\n56#2:212\n32#2:213\n56#2:214\n32#2:215\n56#2:216\n32#2:217\n56#2:218\n56#2,5:219\n59#2,2:224\n63#2:226\n66#2,2:227\n*S KotlinDebug\n*F\n+ 1 SnapshotDoubleIndexHeap.kt\nandroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap\n*L\n56#1:202\n66#1:203,2\n92#1:205\n92#1:206\n101#1:207\n102#1:208\n108#1:209\n112#1:210\n112#1:211\n132#1:212\n132#1:213\n133#1:214\n133#1:215\n137#1:216\n137#1:217\n153#1:218\n154#1:219,5\n155#1:224,2\n166#1:226\n171#1:227,2\n*E\n"})
public final class r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f31306f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f31307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private long[] f31308b = new long[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private int[] f31309c = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private int[] f31310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31311e;

    public r() {
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        this.f31310d = iArr;
    }

    private final int b() {
        int length = this.f31310d.length;
        if (this.f31311e >= length) {
            int i10 = length * 2;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                iArr[i11] = i12;
                i11 = i12;
            }
            ArraysKt.I0(this.f31310d, iArr, 0, 0, 0, 14, null);
            this.f31310d = iArr;
        }
        int i13 = this.f31311e;
        this.f31311e = this.f31310d[i13];
        return i13;
    }

    private final void c(int i10) {
        long[] jArr = this.f31308b;
        int length = jArr.length;
        if (i10 <= length) {
            return;
        }
        int i11 = length * 2;
        long[] jArr2 = new long[i11];
        int[] iArr = new int[i11];
        ArraysKt.J0(jArr, jArr2, 0, 0, 0, 12, null);
        ArraysKt.I0(this.f31309c, iArr, 0, 0, 0, 14, null);
        this.f31308b = jArr2;
        this.f31309c = iArr;
    }

    private final void d(int i10) {
        this.f31310d[i10] = this.f31311e;
        this.f31311e = i10;
    }

    public static /* synthetic */ long g(r rVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return rVar.f(j10);
    }

    private final void i(int i10) {
        long[] jArr = this.f31308b;
        int i11 = this.f31307a >> 1;
        while (i10 < i11) {
            int i12 = (i10 + 1) << 1;
            int i13 = i12 - 1;
            if (i12 >= this.f31307a || Intrinsics.u(jArr[i12], jArr[i13]) >= 0) {
                if (Intrinsics.u(jArr[i13], jArr[i10]) >= 0) {
                    return;
                }
                k(i13, i10);
                i10 = i13;
            } else {
                if (Intrinsics.u(jArr[i12], jArr[i10]) >= 0) {
                    return;
                }
                k(i12, i10);
                i10 = i12;
            }
        }
    }

    private final void j(int i10) {
        long[] jArr = this.f31308b;
        long j10 = jArr[i10];
        while (i10 > 0) {
            int i11 = ((i10 + 1) >> 1) - 1;
            if (Intrinsics.u(jArr[i11], j10) <= 0) {
                return;
            }
            k(i11, i10);
            i10 = i11;
        }
    }

    private final void k(int i10, int i11) {
        long[] jArr = this.f31308b;
        int[] iArr = this.f31309c;
        int[] iArr2 = this.f31310d;
        long j10 = jArr[i10];
        jArr[i10] = jArr[i11];
        jArr[i11] = j10;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        iArr[i10] = i13;
        iArr[i11] = i12;
        iArr2[i13] = i10;
        iArr2[i12] = i11;
    }

    public final int a(long j10) {
        c(this.f31307a + 1);
        int i10 = this.f31307a;
        this.f31307a = i10 + 1;
        int iB = b();
        this.f31308b[i10] = j10;
        this.f31309c[i10] = iB;
        this.f31310d[iB] = i10;
        j(i10);
        return iB;
    }

    public final int e() {
        return this.f31307a;
    }

    public final long f(long j10) {
        return this.f31307a > 0 ? this.f31308b[0] : j10;
    }

    public final void h(int i10) {
        int i11 = this.f31310d[i10];
        k(i11, this.f31307a - 1);
        this.f31307a--;
        j(i11);
        i(i11);
        d(i10);
    }

    @qd.p
    public final void l() {
        int i10 = this.f31307a;
        int i11 = 1;
        while (i11 < i10) {
            int i12 = i11 + 1;
            long[] jArr = this.f31308b;
            if (Intrinsics.u(jArr[(i12 >> 1) - 1], jArr[i11]) > 0) {
                throw new IllegalStateException(("Index " + i11 + " is out of place").toString());
            }
            i11 = i12;
        }
    }

    @qd.p
    public final void m(int i10, long j10) {
        int i11 = this.f31310d[i10];
        if (this.f31309c[i11] != i10) {
            throw new IllegalStateException(("Index for handle " + i10 + " is corrupted").toString());
        }
        if (this.f31308b[i11] == j10) {
            return;
        }
        StringBuilder sbA = o3.a("Value for handle ", i10, " was ");
        sbA.append(this.f31308b[i11]);
        sbA.append(" but was supposed to be ");
        sbA.append(j10);
        throw new IllegalStateException(sbA.toString().toString());
    }
}