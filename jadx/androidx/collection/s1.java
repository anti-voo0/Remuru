package androidx.collection;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b*\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b \u0010\u0005J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0018\u0010#\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b%\u0010$J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\nJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0018J\u0015\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b(\u0010\u0016J\u0018\u0010)\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b)\u0010\u001cJ\u0018\u0010*\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b*\u0010\u001aJ\u0017\u0010+\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\f2\b\b\u0001\u0010-\u001a\u00020\u00022\b\b\u0001\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b1\u0010\u0018J\u0015\u00102\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b2\u0010\u0016J\"\u00103\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u001eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u001eR\u0012\u0010!\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Landroidx/collection/s1;", "Landroidx/collection/w;", "", "initialCapacity", "<init>", "(I)V", "", "element", "", "b0", "(F)Z", "index", "", "a0", "(IF)V", "", "elements", "d0", "(I[F)Z", "c0", "(ILandroidx/collection/w;)Z", "e0", "(Landroidx/collection/w;)Z", "f0", "([F)Z", "n0", "(Landroidx/collection/w;)V", "o0", "([F)V", "g0", "()V", "minCapacity", "z0", "capacity", "h0", "m0", "(F)V", "j0", "p0", "r0", "q0", "l0", "k0", "s0", "(I)F", "start", "end", "t0", "(II)V", "v0", "u0", "w0", "(IF)F", "x0", "y0", "i0", "()I", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n+ 2 FloatList.kt\nandroidx/collection/FloatList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,976:1\n559#1:978\n365#2:977\n70#2:979\n237#2,6:982\n70#2:988\n70#2:989\n70#2:996\n13344#3,2:980\n1687#3,6:990\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n695#1:978\n631#1:977\n755#1:979\n768#1:982,6\n782#1:988\n828#1:989\n845#1:996\n763#1:980,2\n830#1:990,6\n*E\n"})
public final class s1 extends w {
    public s1() {
        this(0, 1, null);
    }

    public static /* synthetic */ void A0(s1 s1Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = s1Var.f6270b;
        }
        s1Var.z0(i10);
    }

    public final void a0(@androidx.annotation.g0(from = 0) int i10, float f10) {
        int i11;
        if (i10 < 0 || i10 > (i11 = this.f6270b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        h0(i11 + 1);
        float[] fArr = this.f6269a;
        int i12 = this.f6270b;
        if (i10 != i12) {
            ArraysKt.y0(fArr, fArr, i10 + 1, i10, i12);
        }
        fArr[i10] = f10;
        this.f6270b++;
    }

    public final boolean b0(float f10) {
        h0(this.f6270b + 1);
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        fArr[i10] = f10;
        this.f6270b = i10 + 1;
        return true;
    }

    public final boolean c0(@androidx.annotation.g0(from = 0) int i10, @qd.l w elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6270b)) {
            r.f.e("");
            throw null;
        }
        int i12 = elements.f6270b;
        if (i12 == 0) {
            return false;
        }
        h0(i11 + i12);
        float[] fArr = this.f6269a;
        int i13 = this.f6270b;
        if (i10 != i13) {
            ArraysKt.y0(fArr, fArr, elements.f6270b + i10, i10, i13);
        }
        ArraysKt.y0(elements.f6269a, fArr, i10, 0, elements.f6270b);
        this.f6270b += elements.f6270b;
        return true;
    }

    public final boolean d0(@androidx.annotation.g0(from = 0) int i10, @qd.l float[] elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6270b)) {
            r.f.e("");
            throw null;
        }
        if (elements.length == 0) {
            return false;
        }
        h0(i11 + elements.length);
        float[] fArr = this.f6269a;
        int i12 = this.f6270b;
        if (i10 != i12) {
            ArraysKt.y0(fArr, fArr, elements.length + i10, i10, i12);
        }
        ArraysKt.H0(elements, fArr, i10, 0, 0, 12, null);
        this.f6270b += elements.length;
        return true;
    }

    public final boolean e0(@qd.l w elements) {
        Intrinsics.p(elements, "elements");
        return c0(this.f6270b, elements);
    }

    public final boolean f0(@qd.l float[] elements) {
        Intrinsics.p(elements, "elements");
        return d0(this.f6270b, elements);
    }

    public final void g0() {
        this.f6270b = 0;
    }

    public final void h0(int i10) {
        float[] fArr = this.f6269a;
        if (fArr.length < i10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Math.max(i10, (fArr.length * 3) / 2));
            Intrinsics.o(fArrCopyOf, "copyOf(...)");
            this.f6269a = fArrCopyOf;
        }
    }

    public final int i0() {
        return this.f6269a.length;
    }

    public final void j0(float f10) {
        p0(f10);
    }

    public final void k0(@qd.l w elements) {
        Intrinsics.p(elements, "elements");
        float[] fArr = elements.f6269a;
        int i10 = elements.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            p0(fArr[i11]);
        }
    }

    public final void l0(@qd.l float[] elements) {
        Intrinsics.p(elements, "elements");
        for (float f10 : elements) {
            p0(f10);
        }
    }

    public final void m0(float f10) {
        b0(f10);
    }

    public final void n0(@qd.l w elements) {
        Intrinsics.p(elements, "elements");
        c0(this.f6270b, elements);
    }

    public final void o0(@qd.l float[] elements) {
        Intrinsics.p(elements, "elements");
        d0(this.f6270b, elements);
    }

    public final boolean p0(float f10) {
        int iC = C(f10);
        if (iC < 0) {
            return false;
        }
        s0(iC);
        return true;
    }

    public final boolean q0(@qd.l w elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6270b;
        int i11 = elements.f6270b - 1;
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
        return i10 != this.f6270b;
    }

    public final boolean r0(@qd.l float[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6270b;
        for (float f10 : elements) {
            p0(f10);
        }
        return i10 != this.f6270b;
    }

    public final float s0(@androidx.annotation.g0(from = 0) int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f6270b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        float[] fArr = this.f6269a;
        float f10 = fArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.y0(fArr, fArr, i10, i10 + 1, i11);
        }
        this.f6270b--;
        return f10;
    }

    public final void t0(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f6270b) || i11 < 0 || i11 > i12) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        if (i11 < i10) {
            r.f.c("The end index must be < start index");
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                float[] fArr = this.f6269a;
                ArraysKt.y0(fArr, fArr, i10, i11, i12);
            }
            this.f6270b -= i11 - i10;
        }
    }

    public final boolean u0(@qd.l w elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6270b;
        float[] fArr = this.f6269a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!elements.g(fArr[i11])) {
                s0(i11);
            }
        }
        return i10 != this.f6270b;
    }

    public final boolean v0(@qd.l float[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6270b;
        float[] fArr = this.f6269a;
        int i11 = i10 - 1;
        while (true) {
            int i12 = 0;
            int i13 = -1;
            if (-1 >= i11) {
                break;
            }
            float f10 = fArr[i11];
            int length = elements.length;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (elements[i12] == f10) {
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
        return i10 != this.f6270b;
    }

    public final float w0(@androidx.annotation.g0(from = 0) int i10, float f10) {
        if (i10 < 0 || i10 >= this.f6270b) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        float[] fArr = this.f6269a;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    public final void x0() {
        int i10 = this.f6270b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.N3(this.f6269a, 0, i10);
    }

    public final void y0() {
        int i10 = this.f6270b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.Qu(this.f6269a, 0, i10);
    }

    public final void z0(int i10) {
        int iMax = Math.max(i10, this.f6270b);
        float[] fArr = this.f6269a;
        if (fArr.length > iMax) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, iMax);
            Intrinsics.o(fArrCopyOf, "copyOf(...)");
            this.f6269a = fArrCopyOf;
        }
    }

    public s1(int i10) {
        super(i10, null);
    }

    public s1(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        super((i11 & 1) != 0 ? 16 : i10, null);
    }
}