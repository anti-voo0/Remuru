package androidx.compose.foundation.lazy.staggeredgrid;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridLaneInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000  2\u00020\u0001:\u0002\b\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\tJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0003J\u001d\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u0004\u0018\u00010\"2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0016\u0010+\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "", "<init>", "()V", "", "capacity", "newOffset", "", "b", "(II)V", "", "Landroidx/compose/foundation/lazy/staggeredgrid/b0$b;", "index", "k", "(Ljava/util/List;I)I", "itemIndex", "lane", "m", "h", "(I)I", "targetLane", "", "a", "(II)Z", "n", "()I", "i", "j", "f", "(II)I", "e", "requestedIndex", "d", "(I)V", "", "gaps", "l", "(I[I)V", "g", "(I)[I", "I", "anchor", "[I", "lanes", "Lkotlin/collections/ArrayDeque;", "c", "Lkotlin/collections/ArrayDeque;", "spannedItems", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridLaneInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridLaneInfo.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,227:1\n97#2,4:228\n97#2,4:232\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridLaneInfo.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo\n*L\n36#1:228,4\n190#1:232,4\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f11903d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f11904e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f11905f = 131072;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f11906g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f11907h = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private int[] f11909b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<b> f11910c = new ArrayDeque<>();

    /* JADX INFO: compiled from: LazyStaggeredGridLaneInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/b0$a;", "", "<init>", "()V", "", "MaxCapacity", "I", "LaneUnset", "LaneFullSpan", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridLaneInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/b0$b;", "", "", "index", "", "gaps", "<init>", "(I[I)V", "a", "I", "b", "()I", "[I", "()[I", "c", "([I)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private int[] f11912b;

        public b(int i10, @qd.l int[] iArr) {
            this.f11911a = i10;
            this.f11912b = iArr;
        }

        @qd.l
        public final int[] a() {
            return this.f11912b;
        }

        public final int b() {
            return this.f11911a;
        }

        public final void c(@qd.l int[] iArr) {
            this.f11912b = iArr;
        }
    }

    private final void b(int i10, int i11) {
        if (!(i10 <= 131072)) {
            androidx.compose.foundation.internal.g.g("Requested item capacity " + i10 + " is larger than max supported: 131072!");
        }
        int[] iArr = this.f11909b;
        if (iArr.length < i10) {
            int length = iArr.length;
            while (length < i10) {
                length *= 2;
            }
            int[] iArr2 = new int[length];
            ArraysKt.I0(this.f11909b, iArr2, i11, 0, 0, 12, null);
            this.f11909b = iArr2;
        }
    }

    static /* synthetic */ void c(b0 b0Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        b0Var.b(i10, i11);
    }

    private final int k(List<b> list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iB = list.get(i12).b() - i10;
            if (iB < 0) {
                i11 = i12 + 1;
            } else {
                if (iB <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public final boolean a(int i10, int i11) {
        int iH = h(i10);
        return iH == i11 || iH == -1 || iH == -2;
    }

    public final void d(int i10) {
        int i11 = this.f11908a;
        int i12 = i10 - i11;
        if (i12 < 0 || i12 >= 131072) {
            int iMax = Math.max(i10 - (this.f11909b.length / 2), 0);
            this.f11908a = iMax;
            int i13 = iMax - i11;
            if (i13 >= 0) {
                int[] iArr = this.f11909b;
                if (i13 < iArr.length) {
                    ArraysKt.z0(iArr, iArr, 0, i13, iArr.length);
                }
                int[] iArr2 = this.f11909b;
                ArraysKt.K1(iArr2, 0, Math.max(0, iArr2.length - i13), this.f11909b.length);
            } else {
                int i14 = -i13;
                int[] iArr3 = this.f11909b;
                if (iArr3.length + i14 < 131072) {
                    b(iArr3.length + i14 + 1, i14);
                } else {
                    if (i14 < iArr3.length) {
                        ArraysKt.z0(iArr3, iArr3, i14, 0, iArr3.length - i14);
                    }
                    int[] iArr4 = this.f11909b;
                    ArraysKt.K1(iArr4, 0, 0, Math.min(iArr4.length, i14));
                }
            }
        } else {
            c(this, i12 + 1, 0, 2, null);
        }
        while (!this.f11910c.isEmpty() && this.f11910c.first().b() < this.f11908a) {
            this.f11910c.removeFirst();
        }
        while (!this.f11910c.isEmpty() && this.f11910c.last().b() > n()) {
            this.f11910c.removeLast();
        }
    }

    public final int e(int i10, int i11) {
        int iN = n();
        for (int i12 = i10 + 1; i12 < iN; i12++) {
            if (a(i12, i11)) {
                return i12;
            }
        }
        return n();
    }

    public final int f(int i10, int i11) {
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (!a(i10, i11));
        return i10;
    }

    @qd.m
    public final int[] g(int i10) {
        b bVar = (b) CollectionsKt.b3(this.f11910c, k(this.f11910c, i10));
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    public final int h(int i10) {
        if (i10 < this.f11908a || i10 >= n()) {
            return -1;
        }
        return this.f11909b[i10 - this.f11908a] - 1;
    }

    public final int i() {
        return this.f11908a;
    }

    public final void j() {
        ArraysKt.T1(this.f11909b, 0, 0, 0, 6, null);
        this.f11910c.clear();
    }

    public final void l(int i10, @qd.m int[] iArr) {
        int iK = k(this.f11910c, i10);
        if (iK < 0) {
            if (iArr == null) {
                return;
            }
            this.f11910c.add(-(iK + 1), new b(i10, iArr));
            return;
        }
        if (iArr == null) {
            this.f11910c.c(iK);
        } else {
            this.f11910c.get(iK).c(iArr);
        }
    }

    public final void m(int i10, int i11) {
        if (!(i10 >= 0)) {
            androidx.compose.foundation.internal.g.g("Negative lanes are not supported");
        }
        d(i10);
        this.f11909b[i10 - this.f11908a] = i11 + 1;
    }

    public final int n() {
        return this.f11908a + this.f11909b.length;
    }
}