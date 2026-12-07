package androidx.collection;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CircularArray.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\tJ\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0006J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0006J\u0018\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010 R\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010 R\u0011\u0010%\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b$\u0010\u000fR\u0011\u0010'\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b&\u0010\u000f¨\u0006("}, d2 = {"Landroidx/collection/g;", "E", "", "", "minCapacity", "<init>", "(I)V", "", "d", "()V", "element", "a", "(Ljava/lang/Object;)V", "b", "i", "()Ljava/lang/Object;", "j", "c", "count", "l", "k", "index", "e", "(I)Ljava/lang/Object;", "m", "()I", "", "h", "()Z", "", "[Ljava/lang/Object;", "elements", "I", "head", "tail", "capacityBitmask", "f", "first", "g", "last", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCircularArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,266:1\n59#2,5:267\n59#2,5:272\n24#3:277\n24#3:278\n24#3:279\n24#3:280\n24#3:281\n24#3:282\n24#3:283\n*S KotlinDebug\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n*L\n38#1:267,5\n39#1:272,5\n104#1:277\n121#1:278\n148#1:279\n183#1:280\n217#1:281\n231#1:282\n245#1:283\n*E\n"})
public final class g<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private E[] f5978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5981d;

    @JvmOverloads
    public g() {
        this(0, 1, null);
    }

    private final void d() {
        E[] eArr = this.f5978a;
        int length = eArr.length;
        int i10 = this.f5979b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        E[] eArr2 = (E[]) new Object[i12];
        ArraysKt.B0(eArr, eArr2, 0, i10, length);
        ArraysKt.B0(this.f5978a, eArr2, i11, 0, this.f5979b);
        this.f5978a = eArr2;
        this.f5979b = 0;
        this.f5980c = length;
        this.f5981d = i12 - 1;
    }

    public final void a(E e10) {
        int i10 = (this.f5979b - 1) & this.f5981d;
        this.f5979b = i10;
        this.f5978a[i10] = e10;
        if (i10 == this.f5980c) {
            d();
        }
    }

    public final void b(E e10) {
        E[] eArr = this.f5978a;
        int i10 = this.f5980c;
        eArr[i10] = e10;
        int i11 = this.f5981d & (i10 + 1);
        this.f5980c = i11;
        if (i11 == this.f5979b) {
            d();
        }
    }

    public final void c() {
        l(m());
    }

    public final E e(int i10) {
        if (i10 < 0 || i10 >= m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        E e10 = this.f5978a[this.f5981d & (this.f5979b + i10)];
        Intrinsics.m(e10);
        return e10;
    }

    public final E f() {
        int i10 = this.f5979b;
        if (i10 == this.f5980c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        E e10 = this.f5978a[i10];
        Intrinsics.m(e10);
        return e10;
    }

    public final E g() {
        int i10 = this.f5979b;
        int i11 = this.f5980c;
        if (i10 == i11) {
            throw new ArrayIndexOutOfBoundsException();
        }
        E e10 = this.f5978a[(i11 - 1) & this.f5981d];
        Intrinsics.m(e10);
        return e10;
    }

    public final boolean h() {
        return this.f5979b == this.f5980c;
    }

    public final E i() {
        int i10 = this.f5979b;
        if (i10 == this.f5980c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        E[] eArr = this.f5978a;
        E e10 = eArr[i10];
        eArr[i10] = null;
        this.f5979b = (i10 + 1) & this.f5981d;
        return e10;
    }

    public final E j() {
        int i10 = this.f5979b;
        int i11 = this.f5980c;
        if (i10 == i11) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i12 = this.f5981d & (i11 - 1);
        E[] eArr = this.f5978a;
        E e10 = eArr[i12];
        eArr[i12] = null;
        this.f5980c = i12;
        return e10;
    }

    public final void k(int i10) {
        if (i10 <= 0) {
            return;
        }
        if (i10 > m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f5980c;
        int i12 = i10 < i11 ? i11 - i10 : 0;
        for (int i13 = i12; i13 < i11; i13++) {
            this.f5978a[i13] = null;
        }
        int i14 = this.f5980c;
        int i15 = i14 - i12;
        int i16 = i10 - i15;
        this.f5980c = i14 - i15;
        if (i16 > 0) {
            int length = this.f5978a.length;
            this.f5980c = length;
            int i17 = length - i16;
            for (int i18 = i17; i18 < length; i18++) {
                this.f5978a[i18] = null;
            }
            this.f5980c = i17;
        }
    }

    public final void l(int i10) {
        if (i10 <= 0) {
            return;
        }
        if (i10 > m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int length = this.f5978a.length;
        int i11 = this.f5979b;
        if (i10 < length - i11) {
            length = i11 + i10;
        }
        while (i11 < length) {
            this.f5978a[i11] = null;
            i11++;
        }
        int i12 = this.f5979b;
        int i13 = length - i12;
        int i14 = i10 - i13;
        this.f5979b = this.f5981d & (i12 + i13);
        if (i14 > 0) {
            for (int i15 = 0; i15 < i14; i15++) {
                this.f5978a[i15] = null;
            }
            this.f5979b = i14;
        }
    }

    public final int m() {
        return (this.f5980c - this.f5979b) & this.f5981d;
    }

    @JvmOverloads
    public g(int i10) {
        if (!(i10 >= 1)) {
            r.f.c("capacity must be >= 1");
            throw null;
        }
        if (!(i10 <= 1073741824)) {
            r.f.c("capacity must be <= 2^30");
            throw null;
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f5981d = i10 - 1;
        this.f5978a = (E[]) new Object[i10];
    }

    public /* synthetic */ g(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 8 : i10);
    }
}