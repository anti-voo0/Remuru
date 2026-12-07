package androidx.paging;

import androidx.paging.k5;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransformablePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\b\u0018\u0000 \"*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u001cB5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bB\u001f\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\n\u0010\rJ5\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJL\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b*\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b,\u0010\u001bR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010)\u001a\u0004\b-\u0010\u001f¨\u0006."}, d2 = {"Landroidx/paging/h5;", "", "T", "", "originalPageOffsets", "", "data", "", "hintOriginalPageOffset", "hintOriginalIndices", "<init>", "([ILjava/util/List;ILjava/util/List;)V", "originalPageOffset", "(ILjava/util/List;)V", "index", "presentedItemsBefore", "presentedItemsAfter", "originalPageOffsetFirst", "originalPageOffsetLast", "Landroidx/paging/k5$a;", "k", "(IIIII)Landroidx/paging/k5$a;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "()[I", "b", "()Ljava/util/List;", "c", "d", "e", "([ILjava/util/List;ILjava/util/List;)Landroidx/paging/h5;", "", "toString", "()Ljava/lang/String;", "[I", "j", "Ljava/util/List;", "g", "I", "i", "h", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h5<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f60189e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final int[] f60190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<T> f60191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f60192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final List<Integer> f60193d;

    /* JADX INFO: compiled from: TransformablePage.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/paging/h5$a;", "", "<init>", "()V", "T", "Landroidx/paging/h5;", "a", "()Landroidx/paging/h5;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final <T> h5<T> a() {
            return new h5<>(0, EmptyList.f107855a);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h5(@qd.l int[] originalPageOffsets, @qd.l List<? extends T> data, int i10, @qd.m List<Integer> list) {
        Intrinsics.p(originalPageOffsets, "originalPageOffsets");
        Intrinsics.p(data, "data");
        this.f60190a = originalPageOffsets;
        this.f60191b = data;
        this.f60192c = i10;
        this.f60193d = list;
        if (originalPageOffsets.length == 0) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage");
        }
        if (list == null || list.size() == data.size()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("If originalIndices (size = ");
        Intrinsics.m(list);
        sb2.append(list.size());
        sb2.append(") is provided, it must be same length as data (size = ");
        sb2.append(data.size());
        sb2.append(')');
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ h5 f(h5 h5Var, int[] iArr, List list, int i10, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            iArr = h5Var.f60190a;
        }
        if ((i11 & 2) != 0) {
            list = h5Var.f60191b;
        }
        if ((i11 & 4) != 0) {
            i10 = h5Var.f60192c;
        }
        if ((i11 & 8) != 0) {
            list2 = h5Var.f60193d;
        }
        return h5Var.e(iArr, list, i10, list2);
    }

    @qd.l
    public final int[] a() {
        return this.f60190a;
    }

    @qd.l
    public final List<T> b() {
        return this.f60191b;
    }

    public final int c() {
        return this.f60192c;
    }

    @qd.m
    public final List<Integer> d() {
        return this.f60193d;
    }

    @qd.l
    public final h5<T> e(@qd.l int[] originalPageOffsets, @qd.l List<? extends T> data, int i10, @qd.m List<Integer> list) {
        Intrinsics.p(originalPageOffsets, "originalPageOffsets");
        Intrinsics.p(data, "data");
        return new h5<>(originalPageOffsets, data, i10, list);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h5.class != obj.getClass()) {
            return false;
        }
        h5 h5Var = (h5) obj;
        return Arrays.equals(this.f60190a, h5Var.f60190a) && Intrinsics.g(this.f60191b, h5Var.f60191b) && this.f60192c == h5Var.f60192c && Intrinsics.g(this.f60193d, h5Var.f60193d);
    }

    @qd.l
    public final List<T> g() {
        return this.f60191b;
    }

    @qd.m
    public final List<Integer> h() {
        return this.f60193d;
    }

    public int hashCode() {
        int iA = (androidx.compose.foundation.layout.c5.a(this.f60191b, Arrays.hashCode(this.f60190a) * 31, 31) + this.f60192c) * 31;
        List<Integer> list = this.f60193d;
        return iA + (list != null ? list.hashCode() : 0);
    }

    public final int i() {
        return this.f60192c;
    }

    @qd.l
    public final int[] j() {
        return this.f60190a;
    }

    @qd.l
    public final k5.a k(int i10, int i11, int i12, int i13, int i14) {
        int i15 = this.f60192c;
        List<Integer> list = this.f60193d;
        if (list != null && CollectionsKt.K(list).q(i10)) {
            i10 = this.f60193d.get(i10).intValue();
        }
        return new k5.a(i15, i10, i11, i12, i13, i14);
    }

    @qd.l
    public String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.f60190a) + ", data=" + this.f60191b + ", hintOriginalPageOffset=" + this.f60192c + ", hintOriginalIndices=" + this.f60193d + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h5(int i10, @qd.l List<? extends T> data) {
        this(new int[]{i10}, data, i10, null);
        Intrinsics.p(data, "data");
    }
}