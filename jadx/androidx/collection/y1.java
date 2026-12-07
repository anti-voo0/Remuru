package androidx.collection;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b(\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u0005J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\n¢\u0006\u0004\b\"\u0010\u0005J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\n¢\u0006\u0004\b#\u0010\u0005J\u0015\u0010$\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b$\u0010\tJ\u0015\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u0017J\u0015\u0010&\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b&\u0010\u0015J\u0018\u0010'\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b'\u0010\u001bJ\u0018\u0010(\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b(\u0010\u0019J\u0017\u0010)\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020\u00022\b\b\u0001\u0010,\u001a\u00020\u0002¢\u0006\u0004\b-\u0010\rJ\u0015\u0010.\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b.\u0010\u0017J\u0015\u0010/\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b/\u0010\u0015J\"\u00100\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000b¢\u0006\u0004\b2\u0010\u001dJ\r\u00103\u001a\u00020\u000b¢\u0006\u0004\b3\u0010\u001dR\u0012\u0010 \u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Landroidx/collection/y1;", "Landroidx/collection/m0;", "", "initialCapacity", "<init>", "(I)V", "element", "", "b0", "(I)Z", "index", "", "a0", "(II)V", "", "elements", "d0", "(I[I)Z", "c0", "(ILandroidx/collection/m0;)Z", "e0", "(Landroidx/collection/m0;)Z", "f0", "([I)Z", "n0", "(Landroidx/collection/m0;)V", "o0", "([I)V", "g0", "()V", "minCapacity", "z0", "capacity", "h0", "m0", "j0", "p0", "r0", "q0", "l0", "k0", "s0", "(I)I", "start", "end", "t0", "v0", "u0", "w0", "(II)I", "x0", "y0", "i0", "()I", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,968:1\n556#1:970\n363#2:969\n70#2:971\n237#2,6:974\n70#2:980\n70#2:981\n70#2:988\n13330#3,2:972\n1663#3,6:982\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n*L\n692#1:970\n628#1:969\n749#1:971\n762#1:974,6\n776#1:980\n822#1:981\n839#1:988\n757#1:972,2\n824#1:982,6\n*E\n"})
public final class y1 extends m0 {
    public y1() {
        this(0, 1, null);
    }

    public static /* synthetic */ void A0(y1 y1Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = y1Var.f6066b;
        }
        y1Var.z0(i10);
    }

    public final void a0(@androidx.annotation.g0(from = 0) int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f6066b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        h0(i12 + 1);
        int[] iArr = this.f6065a;
        int i13 = this.f6066b;
        if (i10 != i13) {
            ArraysKt.z0(iArr, iArr, i10 + 1, i10, i13);
        }
        iArr[i10] = i11;
        this.f6066b++;
    }

    public final boolean b0(int i10) {
        h0(this.f6066b + 1);
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        iArr[i11] = i10;
        this.f6066b = i11 + 1;
        return true;
    }

    public final boolean c0(@androidx.annotation.g0(from = 0) int i10, @qd.l m0 elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6066b)) {
            r.f.e("");
            throw null;
        }
        int i12 = elements.f6066b;
        if (i12 == 0) {
            return false;
        }
        h0(i11 + i12);
        int[] iArr = this.f6065a;
        int i13 = this.f6066b;
        if (i10 != i13) {
            ArraysKt.z0(iArr, iArr, elements.f6066b + i10, i10, i13);
        }
        ArraysKt.z0(elements.f6065a, iArr, i10, 0, elements.f6066b);
        this.f6066b += elements.f6066b;
        return true;
    }

    public final boolean d0(@androidx.annotation.g0(from = 0) int i10, @qd.l int[] elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6066b)) {
            r.f.e("");
            throw null;
        }
        if (elements.length == 0) {
            return false;
        }
        h0(i11 + elements.length);
        int[] iArr = this.f6065a;
        int i12 = this.f6066b;
        if (i10 != i12) {
            ArraysKt.z0(iArr, iArr, elements.length + i10, i10, i12);
        }
        ArraysKt.I0(elements, iArr, i10, 0, 0, 12, null);
        this.f6066b += elements.length;
        return true;
    }

    public final boolean e0(@qd.l m0 elements) {
        Intrinsics.p(elements, "elements");
        return c0(this.f6066b, elements);
    }

    public final boolean f0(@qd.l int[] elements) {
        Intrinsics.p(elements, "elements");
        return d0(this.f6066b, elements);
    }

    public final void g0() {
        this.f6066b = 0;
    }

    public final void h0(int i10) {
        int[] iArr = this.f6065a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f6065a = iArrCopyOf;
        }
    }

    public final int i0() {
        return this.f6065a.length;
    }

    public final void j0(int i10) {
        p0(i10);
    }

    public final void k0(@qd.l m0 elements) {
        Intrinsics.p(elements, "elements");
        int[] iArr = elements.f6065a;
        int i10 = elements.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            p0(iArr[i11]);
        }
    }

    public final void l0(@qd.l int[] elements) {
        Intrinsics.p(elements, "elements");
        for (int i10 : elements) {
            p0(i10);
        }
    }

    public final void m0(int i10) {
        b0(i10);
    }

    public final void n0(@qd.l m0 elements) {
        Intrinsics.p(elements, "elements");
        c0(this.f6066b, elements);
    }

    public final void o0(@qd.l int[] elements) {
        Intrinsics.p(elements, "elements");
        d0(this.f6066b, elements);
    }

    public final boolean p0(int i10) {
        int iC = C(i10);
        if (iC < 0) {
            return false;
        }
        s0(iC);
        return true;
    }

    public final boolean q0(@qd.l m0 elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6066b;
        int i11 = elements.f6066b - 1;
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
        return i10 != this.f6066b;
    }

    public final boolean r0(@qd.l int[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6066b;
        for (int i11 : elements) {
            p0(i11);
        }
        return i10 != this.f6066b;
    }

    public final int s0(@androidx.annotation.g0(from = 0) int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f6066b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f6065a;
        int i12 = iArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.z0(iArr, iArr, i10, i10 + 1, i11);
        }
        this.f6066b--;
        return i12;
    }

    public final void t0(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f6066b) || i11 < 0 || i11 > i12) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        if (i11 < i10) {
            r.f.c("The end index must be < start index");
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                int[] iArr = this.f6065a;
                ArraysKt.z0(iArr, iArr, i10, i11, i12);
            }
            this.f6066b -= i11 - i10;
        }
    }

    public final boolean u0(@qd.l m0 elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6066b;
        int[] iArr = this.f6065a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!elements.g(iArr[i11])) {
                s0(i11);
            }
        }
        return i10 != this.f6066b;
    }

    public final boolean v0(@qd.l int[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6066b;
        int[] iArr = this.f6065a;
        int i11 = i10 - 1;
        while (true) {
            int i12 = 0;
            int i13 = -1;
            if (-1 >= i11) {
                break;
            }
            int i14 = iArr[i11];
            int length = elements.length;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (elements[i12] == i14) {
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
        return i10 != this.f6066b;
    }

    public final int w0(@androidx.annotation.g0(from = 0) int i10, int i11) {
        if (i10 < 0 || i10 >= this.f6066b) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f6065a;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    public final void x0() {
        int i10 = this.f6066b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.P3(this.f6065a, 0, i10);
    }

    public final void y0() {
        int i10 = this.f6066b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.Su(this.f6065a, 0, i10);
    }

    public final void z0(int i10) {
        int iMax = Math.max(i10, this.f6066b);
        int[] iArr = this.f6065a;
        if (iArr.length > iMax) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f6065a = iArrCopyOf;
        }
    }

    public y1(int i10) {
        super(i10, null);
    }

    public y1(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        super((i11 & 1) != 0 ? 16 : i10, null);
    }
}