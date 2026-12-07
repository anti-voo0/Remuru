package androidx.collection;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CircularIntArray.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\rJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0011\u0010\"\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\rR\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010\r¨\u0006%"}, d2 = {"Landroidx/collection/h;", "", "", "minCapacity", "<init>", "(I)V", "", "d", "()V", "element", "a", "b", "i", "()I", "j", "c", "count", "l", "k", "index", "e", "(I)I", "m", "", "h", "()Z", "", "[I", "elements", "I", "head", "tail", "capacityBitmask", "f", "first", "g", "last", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCircularIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,212:1\n59#2,5:213\n59#2,5:218\n24#3:223\n24#3:224\n24#3:225\n24#3:226\n24#3:227\n24#3:228\n24#3:229\n*S KotlinDebug\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n*L\n37#1:213,5\n38#1:218,5\n101#1:223\n114#1:224\n138#1:225\n155#1:226\n168#1:227\n180#1:228\n192#1:229\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private int[] f5988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5991d;

    @JvmOverloads
    public h() {
        this(0, 1, null);
    }

    private final void d() {
        int[] iArr = this.f5988a;
        int length = iArr.length;
        int i10 = this.f5989b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i12];
        ArraysKt.z0(iArr, iArr2, 0, i10, length);
        ArraysKt.z0(this.f5988a, iArr2, i11, 0, this.f5989b);
        this.f5988a = iArr2;
        this.f5989b = 0;
        this.f5990c = length;
        this.f5991d = i12 - 1;
    }

    public final void a(int i10) {
        int i11 = (this.f5989b - 1) & this.f5991d;
        this.f5989b = i11;
        this.f5988a[i11] = i10;
        if (i11 == this.f5990c) {
            d();
        }
    }

    public final void b(int i10) {
        int[] iArr = this.f5988a;
        int i11 = this.f5990c;
        iArr[i11] = i10;
        int i12 = this.f5991d & (i11 + 1);
        this.f5990c = i12;
        if (i12 == this.f5989b) {
            d();
        }
    }

    public final void c() {
        this.f5990c = this.f5989b;
    }

    public final int e(int i10) {
        if (i10 < 0 || i10 >= m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f5988a[this.f5991d & (this.f5989b + i10)];
    }

    public final int f() {
        int i10 = this.f5989b;
        if (i10 != this.f5990c) {
            return this.f5988a[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int g() {
        int i10 = this.f5989b;
        int i11 = this.f5990c;
        if (i10 != i11) {
            return this.f5988a[(i11 - 1) & this.f5991d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final boolean h() {
        return this.f5989b == this.f5990c;
    }

    public final int i() {
        int i10 = this.f5989b;
        if (i10 == this.f5990c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f5988a[i10];
        this.f5989b = (i10 + 1) & this.f5991d;
        return i11;
    }

    public final int j() {
        int i10 = this.f5989b;
        int i11 = this.f5990c;
        if (i10 == i11) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i12 = this.f5991d & (i11 - 1);
        int i13 = this.f5988a[i12];
        this.f5990c = i12;
        return i13;
    }

    public final void k(int i10) {
        if (i10 <= 0) {
            return;
        }
        if (i10 > m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f5990c = this.f5991d & (this.f5990c - i10);
    }

    public final void l(int i10) {
        if (i10 <= 0) {
            return;
        }
        if (i10 > m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f5989b = this.f5991d & (this.f5989b + i10);
    }

    public final int m() {
        return (this.f5990c - this.f5989b) & this.f5991d;
    }

    @JvmOverloads
    public h(int i10) {
        if (!(i10 >= 1)) {
            r.f.c("capacity must be >= 1");
            throw null;
        }
        if (!(i10 <= 1073741824)) {
            r.f.c("capacity must be <= 2^30");
            throw null;
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f5991d = i10 - 1;
        this.f5988a = new int[i10];
    }

    public /* synthetic */ h(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 8 : i10);
    }
}