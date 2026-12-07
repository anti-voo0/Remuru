package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.p1;
import androidx.compose.foundation.lazy.layout.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001:\u0003\n\u0019\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010!R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R*\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b(\u0010.\"\u0004\b/\u00100R\u0014\u00102\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010.R\u0011\u00103\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010.¨\u00064"}, d2 = {"Landroidx/compose/foundation/lazy/grid/p1;", "", "Landroidx/compose/foundation/lazy/grid/w;", "gridContent", "<init>", "(Landroidx/compose/foundation/lazy/grid/w;)V", "", "currentSlotsPerLine", "", "Landroidx/compose/foundation/lazy/grid/c;", "c", "(I)Ljava/util/List;", "", "i", "()V", "lineIndex", "Landroidx/compose/foundation/lazy/grid/p1$c;", "d", "(I)Landroidx/compose/foundation/lazy/grid/p1$c;", "itemIndex", "e", "(I)I", "maxSpan", "k", "(II)I", "a", "Landroidx/compose/foundation/lazy/grid/w;", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/lazy/grid/p1$a;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "buckets", "I", "lastLineIndex", "lastLineStartItemIndex", "lastLineStartKnownSpan", "f", "cachedBucketIndex", "", "g", "Ljava/util/List;", "cachedBucket", "h", "previousDefaultSpans", "value", "()I", "j", "(I)V", "slotsPerLine", "bucketSize", "totalSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridSpanLayoutProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,258:1\n1#2:259\n51#3,4:260\n51#3,4:264\n97#3,4:268\n97#3,4:272\n*S KotlinDebug\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n*L\n122#1:260,4\n151#1:264,4\n185#1:268,4\n197#1:272,4\n*E\n"})
public final class p1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f11077j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w f11078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final ArrayList<a> f11079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<Integer> f11084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private List<androidx.compose.foundation.lazy.grid.c> f11085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11086i;

    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/lazy/grid/p1$b;", "Landroidx/compose/foundation/lazy/grid/i0;", "<init>", "()V", "", "b", "I", "a", "()I", "c", "(I)V", "maxCurrentLineSpan", "d", "maxLineSpan", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b implements i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f11089a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static int f11090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static int f11091c;

        private b() {
        }

        @Override // androidx.compose.foundation.lazy.grid.i0
        public int a() {
            return f11090b;
        }

        @Override // androidx.compose.foundation.lazy.grid.i0
        public int b() {
            return f11091c;
        }

        public void c(int i10) {
            f11090b = i10;
        }

        public void d(int i10) {
            f11091c = i10;
        }
    }

    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/p1$c;", "", "", "firstItemIndex", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "<init>", "(ILjava/util/List;)V", "a", "I", "()I", "b", "Ljava/util/List;", "()Ljava/util/List;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f11092c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<androidx.compose.foundation.lazy.grid.c> f11094b;

        public c(int i10, @qd.l List<androidx.compose.foundation.lazy.grid.c> list) {
            this.f11093a = i10;
            this.f11094b = list;
        }

        public final int a() {
            return this.f11093a;
        }

        @qd.l
        public final List<androidx.compose.foundation.lazy.grid.c> b() {
            return this.f11094b;
        }
    }

    public p1(@qd.l w wVar) {
        this.f11078a = wVar;
        ArrayList<a> arrayList = new ArrayList<>();
        int i10 = 0;
        arrayList.add(new a(i10, i10, 2, null));
        this.f11079b = arrayList;
        this.f11083f = -1;
        this.f11084g = new ArrayList();
        this.f11085h = EmptyList.f107855a;
    }

    public static int a(int i10, a aVar) {
        return aVar.a() - i10;
    }

    private final int b() {
        return ((int) Math.sqrt((((double) h()) * 1.0d) / ((double) this.f11086i))) + 1;
    }

    private final List<androidx.compose.foundation.lazy.grid.c> c(int i10) {
        if (i10 == this.f11085h.size()) {
            return this.f11085h;
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(androidx.compose.foundation.lazy.grid.c.a(n1.a(1)));
        }
        this.f11085h = arrayList;
        return arrayList;
    }

    private static final int f(int i10, a aVar) {
        return aVar.a() - i10;
    }

    private final void i() {
        this.f11079b.clear();
        int i10 = 0;
        this.f11079b.add(new a(i10, i10, 2, null));
        this.f11080c = 0;
        this.f11081d = 0;
        this.f11082e = 0;
        this.f11083f = -1;
        this.f11084g.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c d(int i10) {
        int i11;
        boolean z10;
        int i12;
        int i13;
        if (!this.f11078a.V()) {
            int i14 = this.f11086i;
            int i15 = i10 * i14;
            int iH = h() - i15;
            if (i14 > iH) {
                i14 = iH;
            }
            return new c(i15, c(i14 >= 0 ? i14 : 0));
        }
        int iMin = Math.min(i10 / b(), this.f11079b.size() - 1);
        int iB = b() * iMin;
        int iA = this.f11079b.get(iMin).a();
        int iB2 = this.f11079b.get(iMin).b();
        int i16 = this.f11080c;
        if (iB <= i16 && i16 <= i10) {
            iA = this.f11081d;
            iB2 = this.f11082e;
            iB = i16;
        } else if (iMin == this.f11083f && (i11 = i10 - iB) < this.f11084g.size()) {
            iA = this.f11084g.get(i11).intValue();
            iB = i10;
            iB2 = 0;
        }
        if (iB % b() == 0) {
            int i17 = i10 - iB;
            z10 = 2 <= i17 && i17 < b();
        }
        if (z10) {
            this.f11083f = iMin;
            this.f11084g.clear();
        }
        if (!(iB <= i10)) {
            androidx.compose.foundation.internal.g.i("currentLine (" + iB + ") > lineIndex (" + i10 + ')');
        }
        while (iB < i10 && iA < h()) {
            if (z10) {
                this.f11084g.add(Integer.valueOf(iA));
            }
            int i18 = 0;
            while (i18 < this.f11086i && iA < h()) {
                if (iB2 == 0) {
                    i13 = iB2;
                    iB2 = k(iA, this.f11086i - i18);
                } else {
                    i13 = 0;
                }
                i18 += iB2;
                if (i18 > this.f11086i) {
                    break;
                }
                iA++;
                iB2 = i13;
            }
            iB++;
            if (iB % b() == 0 && iA < h()) {
                if (!(this.f11079b.size() == iB / b())) {
                    androidx.compose.foundation.internal.g.i("invalid starting point");
                }
                this.f11079b.add(new a(iA, iB2));
            }
        }
        this.f11080c = i10;
        this.f11081d = iA;
        this.f11082e = iB2;
        ArrayList arrayList = new ArrayList();
        int i19 = 0;
        int i20 = iA;
        while (i19 < this.f11086i && i20 < h()) {
            if (iB2 == 0) {
                int i21 = iB2;
                iB2 = k(i20, this.f11086i - i19);
                i12 = i21;
            } else {
                i12 = 0;
            }
            i19 += iB2;
            if (i19 > this.f11086i) {
                break;
            }
            i20++;
            arrayList.add(androidx.compose.foundation.lazy.grid.c.a(n1.a(iB2)));
            iB2 = i12;
        }
        return new c(iA, arrayList);
    }

    public final int e(final int i10) {
        int i11 = 0;
        if (h() <= 0) {
            return 0;
        }
        if (!(i10 < h())) {
            androidx.compose.foundation.internal.g.g("ItemIndex > total count");
        }
        if (!this.f11078a.V()) {
            return i10 / this.f11086i;
        }
        int iZ = CollectionsKt.z(this.f11079b, 0, 0, new Function1() { // from class: androidx.compose.foundation.lazy.grid.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(((p1.a) obj).a() - i10);
            }
        }, 3, null);
        int i12 = 2;
        if (iZ < 0) {
            iZ = (-iZ) - 2;
        }
        int iB = b() * iZ;
        int iA = this.f11079b.get(iZ).a();
        if (!(iA <= i10)) {
            androidx.compose.foundation.internal.g.g("currentItemIndex > itemIndex");
        }
        int i13 = 0;
        while (iA < i10) {
            int i14 = iA + 1;
            int iK = k(iA, this.f11086i - i13);
            i13 += iK;
            int i15 = this.f11086i;
            if (i13 >= i15) {
                if (i13 == i15) {
                    iB++;
                    i13 = 0;
                } else {
                    iB++;
                    i13 = iK;
                }
            }
            if (iB % b() == 0 && iB / b() >= this.f11079b.size()) {
                this.f11079b.add(new a(i14 - (i13 > 0 ? 1 : 0), i11, i12, null));
            }
            iA = i14;
        }
        return k(i10, this.f11086i - i13) + i13 > this.f11086i ? iB + 1 : iB;
    }

    public final int g() {
        return this.f11086i;
    }

    public final int h() {
        return this.f11078a.X().m();
    }

    public final void j(int i10) {
        if (i10 != this.f11086i) {
            this.f11086i = i10;
            i();
        }
    }

    public final int k(int i10, int i11) {
        b bVar = b.f11089a;
        bVar.c(i11);
        bVar.d(this.f11086i);
        p.a<q> aVar = this.f11078a.X().get(i10);
        return (int) aVar.c().b().invoke(bVar, Integer.valueOf(i10 - aVar.b())).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/grid/p1$a;", "", "", "firstItemIndex", "firstItemKnownSpan", "<init>", "(II)V", "a", "I", "()I", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11088b;

        public a(int i10, int i11) {
            this.f11087a = i10;
            this.f11088b = i11;
        }

        public final int a() {
            return this.f11087a;
        }

        public final int b() {
            return this.f11088b;
        }

        public /* synthetic */ a(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i12 & 2) != 0 ? 0 : i11);
        }
    }
}