package androidx.collection;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b*\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b \u0010\u0005J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0018\u0010#\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b%\u0010$J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\nJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0018J\u0015\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b(\u0010\u0016J\u0018\u0010)\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b)\u0010\u001cJ\u0018\u0010*\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b*\u0010\u001aJ\u0017\u0010+\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\f2\b\b\u0001\u0010-\u001a\u00020\u00022\b\b\u0001\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b1\u0010\u0018J\u0015\u00102\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b2\u0010\u0016J\"\u00103\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u001eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u001eR\u0012\u0010!\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Landroidx/collection/f2;", "Landroidx/collection/z0;", "", "initialCapacity", "<init>", "(I)V", "", "element", "", "b0", "(J)Z", "index", "", "a0", "(IJ)V", "", "elements", "d0", "(I[J)Z", "c0", "(ILandroidx/collection/z0;)Z", "e0", "(Landroidx/collection/z0;)Z", "f0", "([J)Z", "n0", "(Landroidx/collection/z0;)V", "o0", "([J)V", "g0", "()V", "minCapacity", "z0", "capacity", "h0", "m0", "(J)V", "j0", "p0", "r0", "q0", "l0", "k0", "s0", "(I)J", "start", "end", "t0", "(II)V", "v0", "u0", "w0", "(IJ)J", "x0", "y0", "i0", "()I", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongList.kt\nandroidx/collection/MutableLongList\n+ 2 LongList.kt\nandroidx/collection/LongList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,972:1\n557#1:974\n364#2:973\n70#2:975\n237#2,6:978\n70#2:984\n70#2:985\n70#2:992\n13337#3,2:976\n1675#3,6:986\n*S KotlinDebug\n*F\n+ 1 LongList.kt\nandroidx/collection/MutableLongList\n*L\n693#1:974\n629#1:973\n751#1:975\n764#1:978,6\n778#1:984\n824#1:985\n841#1:992\n759#1:976,2\n826#1:986,6\n*E\n"})
public final class f2 extends z0 {
    public f2() {
        this(0, 1, null);
    }

    public static /* synthetic */ void A0(f2 f2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = f2Var.f6295b;
        }
        f2Var.z0(i10);
    }

    public final void a0(@androidx.annotation.g0(from = 0) int i10, long j10) {
        int i11;
        if (i10 < 0 || i10 > (i11 = this.f6295b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        h0(i11 + 1);
        long[] jArr = this.f6294a;
        int i12 = this.f6295b;
        if (i10 != i12) {
            ArraysKt.A0(jArr, jArr, i10 + 1, i10, i12);
        }
        jArr[i10] = j10;
        this.f6295b++;
    }

    public final boolean b0(long j10) {
        h0(this.f6295b + 1);
        long[] jArr = this.f6294a;
        int i10 = this.f6295b;
        jArr[i10] = j10;
        this.f6295b = i10 + 1;
        return true;
    }

    public final boolean c0(@androidx.annotation.g0(from = 0) int i10, @qd.l z0 elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6295b)) {
            r.f.e("");
            throw null;
        }
        int i12 = elements.f6295b;
        if (i12 == 0) {
            return false;
        }
        h0(i11 + i12);
        long[] jArr = this.f6294a;
        int i13 = this.f6295b;
        if (i10 != i13) {
            ArraysKt.A0(jArr, jArr, elements.f6295b + i10, i10, i13);
        }
        ArraysKt.A0(elements.f6294a, jArr, i10, 0, elements.f6295b);
        this.f6295b += elements.f6295b;
        return true;
    }

    public final boolean d0(@androidx.annotation.g0(from = 0) int i10, @qd.l long[] elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6295b)) {
            r.f.e("");
            throw null;
        }
        if (elements.length == 0) {
            return false;
        }
        h0(i11 + elements.length);
        long[] jArr = this.f6294a;
        int i12 = this.f6295b;
        if (i10 != i12) {
            ArraysKt.A0(jArr, jArr, elements.length + i10, i10, i12);
        }
        ArraysKt.J0(elements, jArr, i10, 0, 0, 12, null);
        this.f6295b += elements.length;
        return true;
    }

    public final boolean e0(@qd.l z0 elements) {
        Intrinsics.p(elements, "elements");
        return c0(this.f6295b, elements);
    }

    public final boolean f0(@qd.l long[] elements) {
        Intrinsics.p(elements, "elements");
        return d0(this.f6295b, elements);
    }

    public final void g0() {
        this.f6295b = 0;
    }

    public final void h0(int i10) {
        long[] jArr = this.f6294a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, (jArr.length * 3) / 2));
            Intrinsics.o(jArrCopyOf, "copyOf(...)");
            this.f6294a = jArrCopyOf;
        }
    }

    public final int i0() {
        return this.f6294a.length;
    }

    public final void j0(long j10) {
        p0(j10);
    }

    public final void k0(@qd.l z0 elements) {
        Intrinsics.p(elements, "elements");
        long[] jArr = elements.f6294a;
        int i10 = elements.f6295b;
        for (int i11 = 0; i11 < i10; i11++) {
            p0(jArr[i11]);
        }
    }

    public final void l0(@qd.l long[] elements) {
        Intrinsics.p(elements, "elements");
        for (long j10 : elements) {
            p0(j10);
        }
    }

    public final void m0(long j10) {
        b0(j10);
    }

    public final void n0(@qd.l z0 elements) {
        Intrinsics.p(elements, "elements");
        c0(this.f6295b, elements);
    }

    public final void o0(@qd.l long[] elements) {
        Intrinsics.p(elements, "elements");
        d0(this.f6295b, elements);
    }

    public final boolean p0(long j10) {
        int iC = C(j10);
        if (iC < 0) {
            return false;
        }
        s0(iC);
        return true;
    }

    public final boolean q0(@qd.l z0 elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6295b;
        int i11 = elements.f6295b - 1;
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
        return i10 != this.f6295b;
    }

    public final boolean r0(@qd.l long[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6295b;
        for (long j10 : elements) {
            p0(j10);
        }
        return i10 != this.f6295b;
    }

    public final long s0(@androidx.annotation.g0(from = 0) int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f6295b)) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        long[] jArr = this.f6294a;
        long j10 = jArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.A0(jArr, jArr, i10, i10 + 1, i11);
        }
        this.f6295b--;
        return j10;
    }

    public final void t0(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f6295b) || i11 < 0 || i11 > i12) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        if (i11 < i10) {
            r.f.c("The end index must be < start index");
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                long[] jArr = this.f6294a;
                ArraysKt.A0(jArr, jArr, i10, i11, i12);
            }
            this.f6295b -= i11 - i10;
        }
    }

    public final boolean u0(@qd.l z0 elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6295b;
        long[] jArr = this.f6294a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!elements.g(jArr[i11])) {
                s0(i11);
            }
        }
        return i10 != this.f6295b;
    }

    public final boolean v0(@qd.l long[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6295b;
        long[] jArr = this.f6294a;
        int i11 = i10 - 1;
        while (true) {
            int i12 = 0;
            int i13 = -1;
            if (-1 >= i11) {
                break;
            }
            long j10 = jArr[i11];
            int length = elements.length;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (elements[i12] == j10) {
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
        return i10 != this.f6295b;
    }

    public final long w0(@androidx.annotation.g0(from = 0) int i10, long j10) {
        if (i10 < 0 || i10 >= this.f6295b) {
            r.f.e("Index must be between 0 and size");
            throw null;
        }
        long[] jArr = this.f6294a;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    public final void x0() {
        int i10 = this.f6295b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.R3(this.f6294a, 0, i10);
    }

    public final void y0() {
        int i10 = this.f6295b;
        if (i10 == 0) {
            return;
        }
        ArraysKt.Uu(this.f6294a, 0, i10);
    }

    public final void z0(int i10) {
        int iMax = Math.max(i10, this.f6295b);
        long[] jArr = this.f6294a;
        if (jArr.length > iMax) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Intrinsics.o(jArrCopyOf, "copyOf(...)");
            this.f6294a = jArrCopyOf;
        }
    }

    public f2(int i10) {
        super(i10, null);
    }

    public f2(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        super((i11 & 1) != 0 ? 16 : i10, null);
    }
}