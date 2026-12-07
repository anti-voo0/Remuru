package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Stack.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0016H\u0086\b¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0003J\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0010R\u0016\u0010\u001d\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0016\u0010 \u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0012\u0010!\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\r¨\u0006\""}, d2 = {"Landroidx/compose/runtime/a3;", "", "<init>", "()V", "", "m", "()[I", "", "value", "", "l", "(I)V", "j", "()I", "default", "k", "(I)I", "i", "f", "h", "index", "g", "", "d", "()Z", "e", "a", "c", "[I", "slots", "b", "I", "tos", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class a3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f29553c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public int[] f29554a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public int f29555b;

    private final int[] m() {
        int[] iArr = this.f29554a;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
        Intrinsics.o(iArrCopyOf, "copyOf(...)");
        this.f29554a = iArrCopyOf;
        return iArrCopyOf;
    }

    public final void a() {
        this.f29555b = 0;
    }

    public final int b() {
        return this.f29555b;
    }

    public final int c(int i10) {
        int[] iArr = this.f29554a;
        int iMin = Math.min(iArr.length, this.f29555b);
        for (int i11 = 0; i11 < iMin; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public final boolean d() {
        return this.f29555b == 0;
    }

    public final boolean e() {
        return this.f29555b != 0;
    }

    public final int f() {
        return this.f29554a[this.f29555b - 1];
    }

    public final int g(int i10) {
        return this.f29554a[i10];
    }

    public final int h() {
        return this.f29554a[this.f29555b - 2];
    }

    public final int i(int i10) {
        int i11 = this.f29555b - 1;
        return i11 >= 0 ? this.f29554a[i11] : i10;
    }

    public final int j() {
        int[] iArr = this.f29554a;
        int i10 = this.f29555b - 1;
        this.f29555b = i10;
        return iArr[i10];
    }

    public final int k(int i10) {
        int i11 = this.f29555b;
        if (i11 <= 0) {
            return i10;
        }
        int[] iArr = this.f29554a;
        int i12 = i11 - 1;
        this.f29555b = i12;
        return iArr[i12];
    }

    public final void l(int i10) {
        int[] iArrM = this.f29554a;
        if (this.f29555b >= iArrM.length) {
            iArrM = m();
        }
        int i11 = this.f29555b;
        this.f29555b = i11 + 1;
        iArrM[i11] = i10;
    }
}