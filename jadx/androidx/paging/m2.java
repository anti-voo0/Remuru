package androidx.paging;

import androidx.paging.b2;
import androidx.paging.k5;
import androidx.paging.m3;
import androidx.paging.o1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: PageStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u000f\b\u0000\u0018\u0000 B*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001;B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0017\b\u0016\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010%J!\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109R \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010@\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b>\u00109R$\u0010\b\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bA\u0010?\u001a\u0004\bA\u00109R$\u0010\t\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\bB\u00109R\u0014\u0010D\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u00109R\u0014\u0010F\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u00109R\u0014\u0010H\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u00109¨\u0006I"}, d2 = {"Landroidx/paging/m2;", "", "T", "Landroidx/paging/a4;", "", "Landroidx/paging/h5;", "pages", "", "placeholdersBefore", "placeholdersAfter", "<init>", "(Ljava/util/List;II)V", "Landroidx/paging/b2$b;", "insertEvent", "(Landroidx/paging/b2$b;)V", "index", "", "d", "(I)V", "i", "(Ljava/util/List;)I", "insert", "Landroidx/paging/m3;", "o", "(Landroidx/paging/b2$b;)Landroidx/paging/m3;", "Lkotlin/ranges/IntRange;", "pageOffsetsToDrop", "h", "(Lkotlin/ranges/IntRange;)I", "Landroidx/paging/b2$a;", "drop", "g", "(Landroidx/paging/b2$a;)Landroidx/paging/m3;", "", "toString", "()Ljava/lang/String;", "j", "(I)Ljava/lang/Object;", "Landroidx/paging/c1;", "q", "()Landroidx/paging/c1;", "getItem", "Landroidx/paging/b2;", "pageEvent", "p", "(Landroidx/paging/b2;)Landroidx/paging/m3;", "Landroidx/paging/k5$b;", "n", "()Landroidx/paging/k5$b;", "Landroidx/paging/k5$a;", "f", "(I)Landroidx/paging/k5$a;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "a", "Ljava/util/List;", "value", "b", "I", "dataCount", "c", "e", "k", "originalPageOffsetFirst", "l", "originalPageOffsetLast", "m", "size", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,290:1\n1#2:291\n1374#3:292\n1460#3,5:293\n1374#3:298\n1460#3,5:299\n1374#3:304\n1460#3,5:305\n12667#4,2:310\n*S KotlinDebug\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n*L\n80#1:292\n80#1:293,5\n172#1:298\n172#1:299,5\n187#1:304\n187#1:305,5\n204#1:310,2\n*E\n"})
public final class m2<T> implements a4<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f60349e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final m2<Object> f60350f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<h5<T>> f60351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f60354d;

    /* JADX INFO: compiled from: PageStore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0004*\u00020\u00012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/paging/m2$a;", "", "<init>", "()V", "T", "Landroidx/paging/b2$b;", "event", "Landroidx/paging/m2;", "a", "(Landroidx/paging/b2$b;)Landroidx/paging/m2;", "INITIAL", "Landroidx/paging/m2;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final <T> m2<T> a(@qd.m b2.b<T> bVar) {
            if (bVar != null) {
                return new m2<>(bVar);
            }
            m2<T> m2Var = m2.f60350f;
            Intrinsics.n(m2Var, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>");
            return m2Var;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: PageStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60355a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60355a = iArr;
        }
    }

    static {
        b2.b.a aVar = b2.b.f59641g;
        List listL = CollectionsKt.l(h5.f60189e.a());
        o1.c.a aVar2 = o1.c.f60530b;
        aVar2.getClass();
        o1.c cVar = o1.c.f60532d;
        aVar2.getClass();
        o1.c cVar2 = o1.c.f60531c;
        aVar2.getClass();
        f60350f = new m2<>(b2.b.a.f(aVar, listL, 0, 0, new q1(cVar, cVar2, o1.c.f60531c), null, 16, null));
    }

    public m2(@qd.l List<h5<T>> pages, int i10, int i11) {
        Intrinsics.p(pages, "pages");
        this.f60351a = CollectionsKt.d6(pages);
        this.f60352b = i(pages);
        this.f60353c = i10;
        this.f60354d = i11;
    }

    private final void d(int i10) {
        if (i10 < 0 || i10 >= m()) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index: ", i10, ", Size: ");
            sbA.append(m());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
    }

    private final m3<T> g(b2.a<T> aVar) {
        int iH = h(new IntRange(aVar.o(), aVar.n(), 1));
        this.f60352b -= iH;
        if (aVar.m() != r1.PREPEND) {
            int i10 = this.f60354d;
            this.f60354d = aVar.q();
            return new m3.b(this.f60353c + this.f60352b, iH, aVar.q(), i10);
        }
        int i11 = this.f60353c;
        int iQ = aVar.q();
        this.f60353c = iQ;
        return new m3.c(iH, iQ, i11);
    }

    private final int h(IntRange intRange) {
        Iterator<h5<T>> it = this.f60351a.iterator();
        int size = 0;
        while (it.hasNext()) {
            h5<T> next = it.next();
            int[] iArrJ = next.j();
            int length = iArrJ.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (intRange.q(iArrJ[i10])) {
                    size += next.g().size();
                    it.remove();
                    break;
                }
                i10++;
            }
        }
        return size;
    }

    private final int i(List<h5<T>> list) {
        Iterator<T> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((h5) it.next()).g().size();
        }
        return size;
    }

    private final int k() {
        Integer numEn = ArraysKt.En(((h5) CollectionsKt.G2(this.f60351a)).j());
        Intrinsics.m(numEn);
        return numEn.intValue();
    }

    private final int l() {
        Integer numGl = ArraysKt.gl(((h5) CollectionsKt.u3(this.f60351a)).j());
        Intrinsics.m(numGl);
        return numGl.intValue();
    }

    private final m3<T> o(b2.b<T> bVar) {
        int i10 = i(bVar.q());
        int i11 = b.f60355a[bVar.o().ordinal()];
        if (i11 == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i11 == 2) {
            int i12 = this.f60353c;
            this.f60351a.addAll(0, bVar.q());
            this.f60352b += i10;
            this.f60353c = bVar.s();
            List listQ = bVar.q();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listQ.iterator();
            while (it.hasNext()) {
                CollectionsKt.s0(arrayList, ((h5) it.next()).g());
            }
            return new m3.d(arrayList, this.f60353c, i12);
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i13 = this.f60354d;
        int i14 = this.f60352b;
        List<h5<T>> list = this.f60351a;
        list.addAll(list.size(), bVar.q());
        this.f60352b += i10;
        this.f60354d = bVar.r();
        int i15 = this.f60353c + i14;
        List listQ2 = bVar.q();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listQ2.iterator();
        while (it2.hasNext()) {
            CollectionsKt.s0(arrayList2, ((h5) it2.next()).g());
        }
        return new m3.a(i15, arrayList2, this.f60354d, i13);
    }

    @Override // androidx.paging.a4
    public int b() {
        return this.f60352b;
    }

    @Override // androidx.paging.a4
    public int c() {
        return this.f60353c;
    }

    @Override // androidx.paging.a4
    public int e() {
        return this.f60354d;
    }

    public boolean equals(@qd.m Object obj) {
        if (obj == null || !(obj instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) obj;
        return k() == m2Var.k() && l() == m2Var.l() && this.f60353c == m2Var.f60353c && this.f60354d == m2Var.f60354d && Intrinsics.g(this.f60351a, m2Var.f60351a);
    }

    @qd.l
    public final k5.a f(int i10) {
        int i11 = 0;
        int size = i10 - this.f60353c;
        while (size >= this.f60351a.get(i11).g().size() && i11 < CollectionsKt.L(this.f60351a)) {
            size -= this.f60351a.get(i11).g().size();
            i11++;
        }
        return this.f60351a.get(i11).k(size, i10 - this.f60353c, ((m() - i10) - this.f60354d) - 1, k(), l());
    }

    @Override // androidx.paging.a4
    @qd.l
    public T getItem(int i10) {
        int size = this.f60351a.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = this.f60351a.get(i11).g().size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return this.f60351a.get(i11).g().get(i10);
    }

    public int hashCode() {
        return (this.f60351a.hashCode() * 31) + (this.f60354d * 31) + (this.f60353c * 31) + (l() * 31) + (k() * 31);
    }

    @qd.m
    public final T j(int i10) {
        d(i10);
        int i11 = i10 - this.f60353c;
        if (i11 < 0 || i11 >= this.f60352b) {
            return null;
        }
        return getItem(i11);
    }

    @Override // androidx.paging.a4
    public int m() {
        return this.f60353c + this.f60352b + this.f60354d;
    }

    @qd.l
    public final k5.b n() {
        int i10 = this.f60352b / 2;
        return new k5.b(i10, i10, k(), l(), null);
    }

    @qd.l
    public final m3<T> p(@qd.l b2<T> pageEvent) {
        Intrinsics.p(pageEvent, "pageEvent");
        if (pageEvent instanceof b2.b) {
            return o((b2.b) pageEvent);
        }
        if (pageEvent instanceof b2.a) {
            return g((b2.a) pageEvent);
        }
        throw new IllegalStateException("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
    }

    @qd.l
    public final c1<T> q() {
        int i10 = this.f60353c;
        int i11 = this.f60354d;
        List<h5<T>> list = this.f60351a;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.s0(arrayList, ((h5) it.next()).g());
        }
        return new c1<>(i10, i11, arrayList);
    }

    @qd.l
    public String toString() {
        int i10 = this.f60352b;
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(getItem(i11));
        }
        String strR3 = CollectionsKt.r3(arrayList, null, null, null, 0, null, null, 63, null);
        StringBuilder sb2 = new StringBuilder("[(");
        l2.a(sb2, this.f60353c, " placeholders), ", strR3, ", (");
        return android.support.v4.media.b.a(sb2, this.f60354d, " placeholders)]");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m2(@qd.l b2.b<T> insertEvent) {
        this(insertEvent.q(), insertEvent.s(), insertEvent.r());
        Intrinsics.p(insertEvent, "insertEvent");
    }
}