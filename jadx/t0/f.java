package t0;

import androidx.compose.runtime.internal.y0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PointerIdArray.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0010J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0086\b¢\u0006\u0004\b\u001a\u0010\u0010J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0011H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u0003J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0086\b¢\u0006\u0004\b \u0010\u0010J\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\u0010R$\u0010%\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0012\u0010)\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b(\u0010$¨\u0006*"}, d2 = {"Lt0/f;", "", "<init>", "()V", "", "minSize", "", "m", "(I)[J", "index", "Landroidx/compose/ui/input/pointer/e0;", "f", "(I)J", "pointerId", "", "k", "(J)Z", "", "pointerIdValue", "j", "l", "(I)Z", "i", "()Z", "value", "a", "b", "", "n", "(IJ)V", "o", "c", "e", "d", "I", "h", "()I", "size", "[J", "internalArray", "g", "lastIndex", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f118587c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f118588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private long[] f118589b = new long[2];

    private final long[] m(int i10) {
        long[] jArr = this.f118589b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, jArr.length * 2));
        Intrinsics.o(jArrCopyOf, "copyOf(...)");
        this.f118589b = jArrCopyOf;
        return jArrCopyOf;
    }

    public final boolean a(long j10) {
        if (d(j10)) {
            return false;
        }
        n(this.f118588a, j10);
        return true;
    }

    public final boolean b(long j10) {
        return a(j10);
    }

    public final void c() {
        this.f118588a = 0;
    }

    public final boolean d(long j10) {
        int i10 = this.f118588a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f118589b[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(long j10) {
        return d(j10);
    }

    public final long f(int i10) {
        return this.f118589b[i10];
    }

    public final int g() {
        return this.f118588a - 1;
    }

    public final int h() {
        return this.f118588a;
    }

    public final boolean i() {
        return this.f118588a == 0;
    }

    public final boolean j(long j10) {
        int i10 = this.f118588a;
        int i11 = 0;
        while (i11 < i10) {
            if (j10 == this.f118589b[i11]) {
                int i12 = this.f118588a - 1;
                while (i11 < i12) {
                    long[] jArr = this.f118589b;
                    int i13 = i11 + 1;
                    jArr[i11] = jArr[i13];
                    i11 = i13;
                }
                this.f118588a--;
                return true;
            }
            i11++;
        }
        return false;
    }

    public final boolean k(long j10) {
        return j(j10);
    }

    public final boolean l(int i10) {
        int i11 = this.f118588a;
        if (i10 >= i11) {
            return false;
        }
        int i12 = i11 - 1;
        while (i10 < i12) {
            long[] jArr = this.f118589b;
            int i13 = i10 + 1;
            jArr[i10] = jArr[i13];
            i10 = i13;
        }
        this.f118588a--;
        return true;
    }

    public final void n(int i10, long j10) {
        long[] jArrM = this.f118589b;
        if (i10 >= jArrM.length) {
            jArrM = m(i10 + 1);
        }
        jArrM[i10] = j10;
        if (i10 >= this.f118588a) {
            this.f118588a = i10 + 1;
        }
    }

    public final void o(int i10, long j10) {
        n(i10, j10);
    }
}