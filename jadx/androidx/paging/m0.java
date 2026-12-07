package androidx.paging;

import androidx.paging.b2;
import androidx.paging.o1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CachedPageEventFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010%R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006*"}, d2 = {"Landroidx/paging/m0;", "", "T", "<init>", "()V", "Landroidx/paging/b2$a;", "event", "", "e", "(Landroidx/paging/b2$a;)V", "Landroidx/paging/b2$b;", "c", "(Landroidx/paging/b2$b;)V", "Landroidx/paging/b2$c;", "d", "(Landroidx/paging/b2$c;)V", "Landroidx/paging/b2$d;", "f", "(Landroidx/paging/b2$d;)V", "Landroidx/paging/b2;", "a", "(Landroidx/paging/b2;)V", "", "b", "()Ljava/util/List;", "", "I", "placeholdersBefore", "placeholdersAfter", "Lkotlin/collections/ArrayDeque;", "Landroidx/paging/h5;", "Lkotlin/collections/ArrayDeque;", "pages", "Landroidx/paging/z1;", "Landroidx/paging/z1;", "sourceStates", "Landroidx/paging/q1;", "Landroidx/paging/q1;", "mediatorStates", "", "Z", "receivedFirstEvent", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.m1
@SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageEventStorage\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,268:1\n1#2:269\n1869#3,2:270\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageEventStorage\n*L\n216#1:270,2\n*E\n"})
public final class m0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f60335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<h5<T>> f60337c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final z1 f60338d = new z1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private q1 f60339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f60340f;

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60341a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60341a = iArr;
        }
    }

    private final void c(b2.b<T> bVar) {
        this.f60338d.e(bVar.t());
        this.f60339e = bVar.p();
        int i10 = a.f60341a[bVar.o().ordinal()];
        if (i10 == 1) {
            this.f60335a = bVar.s();
            Iterator<Integer> it = RangesKt.k0(bVar.q().size() - 1, 0).iterator();
            while (it.hasNext()) {
                this.f60337c.addFirst((h5<T>) bVar.q().get(((IntIterator) it).b()));
            }
            return;
        }
        if (i10 == 2) {
            this.f60336b = bVar.r();
            this.f60337c.addAll(bVar.q());
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.f60337c.clear();
            this.f60336b = bVar.r();
            this.f60335a = bVar.s();
            this.f60337c.addAll(bVar.q());
        }
    }

    private final void d(b2.c<T> cVar) {
        this.f60338d.e(cVar.l());
        this.f60339e = cVar.k();
    }

    private final void e(b2.a<T> aVar) {
        z1 z1Var = this.f60338d;
        r1 r1VarM = aVar.m();
        o1.c.f60530b.getClass();
        z1Var.f(r1VarM, o1.c.f60532d);
        int i10 = a.f60341a[aVar.m().ordinal()];
        int i11 = 0;
        if (i10 == 1) {
            this.f60335a = aVar.q();
            int iP = aVar.p();
            while (i11 < iP) {
                this.f60337c.removeFirst();
                i11++;
            }
            return;
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.f60336b = aVar.q();
        int iP2 = aVar.p();
        while (i11 < iP2) {
            this.f60337c.removeLast();
            i11++;
        }
    }

    private final void f(b2.d<T> dVar) {
        if (dVar.r() != null) {
            this.f60338d.e(dVar.r());
        }
        if (dVar.o() != null) {
            this.f60339e = dVar.o();
        }
        this.f60337c.clear();
        this.f60336b = 0;
        this.f60335a = 0;
        this.f60337c.addLast(new h5<>(0, dVar.n()));
    }

    public final void a(@qd.l b2<T> event) {
        Intrinsics.p(event, "event");
        this.f60340f = true;
        if (event instanceof b2.b) {
            c((b2.b) event);
            return;
        }
        if (event instanceof b2.a) {
            e((b2.a) event);
        } else if (event instanceof b2.c) {
            d((b2.c) event);
        } else {
            if (!(event instanceof b2.d)) {
                throw new NoWhenBranchMatchedException();
            }
            f((b2.d) event);
        }
    }

    @qd.l
    public final List<b2<T>> b() {
        if (!this.f60340f) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        q1 q1VarJ = this.f60338d.j();
        if (this.f60337c.isEmpty()) {
            arrayList.add(new b2.c(q1VarJ, this.f60339e));
            return arrayList;
        }
        arrayList.add(b2.b.f59641g.e(CollectionsKt.a6(this.f60337c), this.f60335a, this.f60336b, q1VarJ, this.f60339e));
        return arrayList;
    }
}