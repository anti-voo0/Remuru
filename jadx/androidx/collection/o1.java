package androidx.collection;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DoubleList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b*\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b \u0010\u0005J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0018\u0010#\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b%\u0010$J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\nJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0018J\u0015\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b(\u0010\u0016J\u0018\u0010)\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b)\u0010\u001cJ\u0018\u0010*\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b*\u0010\u001aJ\u0017\u0010+\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\f2\b\b\u0001\u0010-\u001a\u00020\u00022\b\b\u0001\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b1\u0010\u0018J\u0015\u00102\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b2\u0010\u0016J\"\u00103\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u001eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u001eR\u0012\u0010!\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Landroidx/collection/o1;", "Landroidx/collection/l;", "", "initialCapacity", "<init>", "(I)V", "", "element", "", "b0", "(D)Z", "index", "", "a0", "(ID)V", "", "elements", "d0", "(I[D)Z", "c0", "(ILandroidx/collection/l;)Z", "e0", "(Landroidx/collection/l;)Z", "f0", "([D)Z", "n0", "(Landroidx/collection/l;)V", "o0", "([D)V", "g0", "()V", "minCapacity", "z0", "capacity", "h0", "m0", "(D)V", "j0", "p0", "r0", "q0", "l0", "k0", "s0", "(I)D", "start", "end", "t0", "(II)V", "v0", "u0", "w0", "(ID)D", "x0", "y0", "i0", "()I", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoubleList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleList.kt\nandroidx/collection/MutableDoubleList\n+ 2 DoubleList.kt\nandroidx/collection/DoubleList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,983:1\n562#1:985\n367#2:984\n72#2:986\n239#2,6:989\n72#2:995\n72#2:996\n72#2:1003\n13351#3,2:987\n1699#3,6:997\n*S KotlinDebug\n*F\n+ 1 DoubleList.kt\nandroidx/collection/MutableDoubleList\n*L\n698#1:985\n634#1:984\n758#1:986\n771#1:989,6\n785#1:995\n831#1:996\n848#1:1003\n766#1:987,2\n833#1:997,6\n*E\n"})
public final class o1 extends l {
    public o1() {
        this(0, 1, null);
    }

    public static /* synthetic */ void A0(o1 o1Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = o1Var.f6044b;
        }
        o1Var.z0(i10);
    }

    public final void a0(@androidx.annotation.g0(from = 0) int i10, double d10) {
        int i11;
        if (i10 < 0 || i10 > (i11 = this.f6044b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        h0(i11 + 1);
        double[] dArr = this.f6043a;
        int i12 = this.f6044b;
        if (i10 != i12) {
            ArraysKt.x0(dArr, dArr, i10 + 1, i10, i12);
        }
        dArr[i10] = d10;
        this.f6044b++;
    }

    public final boolean b0(double d10) {
        h0(this.f6044b + 1);
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        dArr[i10] = d10;
        this.f6044b = i10 + 1;
        return true;
    }

    public final boolean c0(@androidx.annotation.g0(from = 0) int i10, @qd.l l elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6044b)) {
            r.f.e("");
            throw null;
        }
        int i12 = elements.f6044b;
        if (i12 == 0) {
            return false;
        }
        h0(i11 + i12);
        double[] dArr = this.f6043a;
        int i13 = this.f6044b;
        if (i10 != i13) {
            ArraysKt.x0(dArr, dArr, elements.f6044b + i10, i10, i13);
        }
        ArraysKt.x0(elements.f6043a, dArr, i10, 0, elements.f6044b);
        this.f6044b += elements.f6044b;
        return true;
    }

    public final boolean d0(@androidx.annotation.g0(from = 0) int i10, @qd.l double[] elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6044b)) {
            r.f.e("");
            throw null;
        }
        if (elements.length == 0) {
            return false;
        }
        h0(i11 + elements.length);
        double[] dArr = this.f6043a;
        int i12 = this.f6044b;
        if (i10 != i12) {
            ArraysKt.x0(dArr, dArr, elements.length + i10, i10, i12);
        }
        ArraysKt.G0(elements, dArr, i10, 0, 0, 12, null);
        this.f6044b += elements.length;
        return true;
    }

    public final boolean e0(@qd.l l elements) {
        Intrinsics.p(elements, "elements");
        return c0(this.f6044b, elements);
    }

    public final boolean f0(@qd.l double[] elements) {
        Intrinsics.p(elements, "elements");
        return d0(this.f6044b, elements);
    }

    public final void g0() {
        this.f6044b = 0;
    }

    public final void h0(int i10) {
        double[] dArr = this.f6043a;
        if (dArr.length < i10) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, Math.max(i10, (dArr.length * 3) / 2));
            Intrinsics.o(dArrCopyOf, "copyOf(...)");
            this.f6043a = dArrCopyOf;
        }
    }

    public final int i0() {
        return this.f6043a.length;
    }

    public final void j0(double d10) {
        p0(d10);
    }

    public final void k0(@qd.l l elements) {
        Intrinsics.p(elements, "elements");
        double[] dArr = elements.f6043a;
        int i10 = elements.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            p0(dArr[i11]);
        }
    }

    public final void l0(@qd.l double[] elements) {
        Intrinsics.p(elements, "elements");
        for (double d10 : elements) {
            p0(d10);
        }
    }

    public final void m0(double d10) {
        b0(d10);
    }

    public final void n0(@qd.l l elements) {
        Intrinsics.p(elements, "elements");
        c0(this.f6044b, elements);
    }

    public final void o0(@qd.l double[] elements) {
        Intrinsics.p(elements, "elements");
        d0(this.f6044b, elements);
    }

    public final boolean p0(double d10) {
        int iC = C(d10);
        if (iC < 0) {
            return false;
        }
        s0(iC);
        return true;
    }

    public final boolean q0(@qd.l l elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6044b;
        int i11 = elements.f6044b - 1;
        if (i11 >= 0) {
            int i12 = 0;
            while (true) {
                p0(elements.w(i12));
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
        }
        return i10 != this.f6044b;
    }

    public final boolean r0(@qd.l double[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6044b;
        for (double d10 : elements) {
            p0(d10);
        }
        return i10 != this.f6044b;
    }

    public final double s0(@androidx.annotation.g0(from = 0) int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f6044b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        double[] dArr = this.f6043a;
        double d10 = dArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.x0(dArr, dArr, i10, i10 + 1, i11);
        }
        this.f6044b--;
        return d10;
    }

    public final void t0(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f6044b) || i11 < 0 || i11 > i12) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        if (i11 < i10) {
            r.f.c("The end index must be < start index");
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                double[] dArr = this.f6043a;
                ArraysKt.x0(dArr, dArr, i10, i11, i12);
            }
            this.f6044b -= i11 - i10;
        }
    }

    public final boolean u0(@qd.l l elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6044b;
        double[] dArr = this.f6043a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!elements.g(dArr[i11])) {
                s0(i11);
            }
        }
        return i10 != this.f6044b;
    }

    public final boolean v0(@qd.l double[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6044b;
        double[] dArr = this.f6043a;
        int i11 = i10 - 1;
        while (true) {
            int i12 = 0;
            int i13 = -1;
            if (-1 >= i11) {
                break;
            }
            double d10 = dArr[i11];
            int length = elements.length;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (elements[i12] == d10) {
                    i13 = i12;
                    break;
                }
                i12++;
            }
            if (i13 < 0) {
                s0(i11);
            }
            i11--;
        }
        return i10 != this.f6044b;
    }

    public final double w0(@androidx.annotation.g0(from = 0) int i10, double d10) {
        if (i10 < 0 || i10 >= this.f6044b) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        double[] dArr = this.f6043a;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    public final void x0() {
        int i10 = this.f6044b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.L3(this.f6043a, 0, i10);
    }

    public final void y0() {
        int i10 = this.f6044b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.Ou(this.f6043a, 0, i10);
    }

    public final void z0(int i10) {
        int iMax = Math.max(i10, this.f6044b);
        double[] dArr = this.f6043a;
        if (dArr.length > iMax) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, iMax);
            Intrinsics.o(dArrCopyOf, "copyOf(...)");
            this.f6043a = dArrCopyOf;
        }
    }

    public o1(int i10) {
        super(i10, null);
    }

    public o1(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        super((i11 & 1) != 0 ? 16 : i10, null);
    }
}