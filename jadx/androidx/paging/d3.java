package androidx.paging;

import androidx.paging.b2;
import androidx.paging.d3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.l;

/* JADX INFO: compiled from: PagingData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u001e*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u001cBE\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/paging/d3;", "", "T", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/b2;", "flow", "Landroidx/paging/i5;", "uiReceiver", "Landroidx/paging/t0;", "hintReceiver", "Lkotlin/Function0;", "Landroidx/paging/b2$b;", "cachedPageEvent", "<init>", "(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;)V", "c", "()Landroidx/paging/b2$b;", "a", "Lkotlinx/coroutines/flow/i;", "n", "()Lkotlinx/coroutines/flow/i;", "b", "Landroidx/paging/i5;", "p", "()Landroidx/paging/i5;", "Landroidx/paging/t0;", "o", "()Landroidx/paging/t0;", "d", "Lkotlin/jvm/functions/Function0;", "e", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d3<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final d f59885e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final i5 f59886f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final t0 f59887g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<b2<T>> f59888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final i5 f59889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final t0 f59890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<b2.b<T>> f59891d;

    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f59892a = new a();

        a() {
        }

        public final Void d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/d3$b", "Landroidx/paging/t0;", "Landroidx/paging/k5;", "viewportHint", "", "a", "(Landroidx/paging/k5;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements t0 {
        b() {
        }

        @Override // androidx.paging.t0
        public void a(k5 viewportHint) {
            Intrinsics.p(viewportHint, "viewportHint");
        }
    }

    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"androidx/paging/d3$c", "Landroidx/paging/i5;", "", "a", "()V", "b", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements i5 {
        c() {
        }

        @Override // androidx.paging.i5
        public void a() {
        }

        @Override // androidx.paging.i5
        public void b() {
        }
    }

    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013JU\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/paging/d3$d;", "", "<init>", "()V", "T", "Landroidx/paging/d3;", "e", "()Landroidx/paging/d3;", "Landroidx/paging/q1;", "sourceLoadStates", "mediatorLoadStates", "g", "(Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/d3;", "", "data", "", "placeholdersBefore", "placeholdersAfter", "m", "(Ljava/util/List;II)Landroidx/paging/d3;", "q", "(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)Landroidx/paging/d3;", "Landroidx/paging/i5;", "NOOP_UI_RECEIVER", "Landroidx/paging/i5;", "w", "()Landroidx/paging/i5;", "Landroidx/paging/t0;", "NOOP_HINT_RECEIVER", "Landroidx/paging/t0;", "v", "()Landroidx/paging/t0;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {
        private d() {
        }

        public static /* synthetic */ d3 h(d dVar, q1 q1Var, q1 q1Var2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                q1Var2 = null;
            }
            return dVar.g(q1Var, q1Var2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b2.b i() {
            b2.b.a aVar = b2.b.f59641g;
            List listL = CollectionsKt.l(new h5(0, EmptyList.f107855a));
            q1.f60588f.getClass();
            return aVar.e(listL, 0, 0, q1.f60589g, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b2.b j(q1 q1Var, q1 q1Var2) {
            return b2.b.f59641g.e(CollectionsKt.l(new h5(0, EmptyList.f107855a)), 0, 0, q1Var, q1Var2);
        }

        public static /* synthetic */ d3 r(d dVar, List list, int i10, int i11, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = 0;
            }
            return dVar.m(list, i10, i11);
        }

        public static /* synthetic */ d3 s(d dVar, List list, q1 q1Var, q1 q1Var2, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                q1Var2 = null;
            }
            return dVar.q(list, q1Var, q1Var2, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? 0 : i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b2.b t(List list, int i10, int i11) {
            b2.b.a aVar = b2.b.f59641g;
            List listL = CollectionsKt.l(new h5(0, list));
            q1.f60588f.getClass();
            return aVar.e(listL, i10, i11, q1.f60589g, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b2.b u(List list, int i10, int i11, q1 q1Var, q1 q1Var2) {
            return b2.b.f59641g.e(CollectionsKt.l(new h5(0, list)), i10, i11, q1Var, q1Var2);
        }

        @JvmStatic
        @qd.l
        public final <T> d3<T> e() {
            return new d3<>(new l.C1186l(new b2.d(EmptyList.f107855a, null, null, 0, 0, 24, null)), d3.f59886f, d3.f59887g, new f3());
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> f(@qd.l q1 sourceLoadStates) {
            Intrinsics.p(sourceLoadStates, "sourceLoadStates");
            return g(sourceLoadStates, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> g(@qd.l final q1 sourceLoadStates, @qd.m final q1 q1Var) {
            Intrinsics.p(sourceLoadStates, "sourceLoadStates");
            return new d3<>(new l.C1186l(new b2.d(EmptyList.f107855a, sourceLoadStates, q1Var, 0, 0, 24, null)), d3.f59886f, d3.f59887g, new Function0() { // from class: androidx.paging.h3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d3.d.j(sourceLoadStates, q1Var);
                }
            });
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> k(@qd.l List<? extends T> data) {
            Intrinsics.p(data, "data");
            return r(this, data, 0, 0, 6, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> l(@qd.l List<? extends T> data, int i10) {
            Intrinsics.p(data, "data");
            return r(this, data, i10, 0, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> m(@qd.l final List<? extends T> data, final int i10, final int i11) {
            Intrinsics.p(data, "data");
            return new d3<>(new l.C1186l(new b2.d(data, null, null, i10, i11)), d3.f59886f, d3.f59887g, new Function0() { // from class: androidx.paging.g3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d3.d.t(data, i10, i11);
                }
            });
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> n(@qd.l List<? extends T> data, @qd.l q1 sourceLoadStates) {
            Intrinsics.p(data, "data");
            Intrinsics.p(sourceLoadStates, "sourceLoadStates");
            return s(this, data, sourceLoadStates, null, 0, 0, 28, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> o(@qd.l List<? extends T> data, @qd.l q1 sourceLoadStates, @qd.m q1 q1Var) {
            Intrinsics.p(data, "data");
            Intrinsics.p(sourceLoadStates, "sourceLoadStates");
            return s(this, data, sourceLoadStates, q1Var, 0, 0, 24, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> p(@qd.l List<? extends T> data, @qd.l q1 sourceLoadStates, @qd.m q1 q1Var, int i10) {
            Intrinsics.p(data, "data");
            Intrinsics.p(sourceLoadStates, "sourceLoadStates");
            return s(this, data, sourceLoadStates, q1Var, i10, 0, 16, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final <T> d3<T> q(@qd.l final List<? extends T> data, @qd.l final q1 sourceLoadStates, @qd.m final q1 q1Var, final int i10, final int i11) {
            Intrinsics.p(data, "data");
            Intrinsics.p(sourceLoadStates, "sourceLoadStates");
            return new d3<>(new l.C1186l(new b2.d(data, sourceLoadStates, q1Var, i10, i11)), d3.f59886f, d3.f59887g, new Function0() { // from class: androidx.paging.e3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d3.d.u(data, i10, i11, sourceLoadStates, q1Var);
                }
            });
        }

        @qd.l
        public final t0 v() {
            return d3.f59887g;
        }

        @qd.l
        public final i5 w() {
            return d3.f59886f;
        }

        public d(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d3(@qd.l kotlinx.coroutines.flow.i<? extends b2<T>> flow, @qd.l i5 uiReceiver, @qd.l t0 hintReceiver, @qd.l Function0<b2.b<T>> cachedPageEvent) {
        Intrinsics.p(flow, "flow");
        Intrinsics.p(uiReceiver, "uiReceiver");
        Intrinsics.p(hintReceiver, "hintReceiver");
        Intrinsics.p(cachedPageEvent, "cachedPageEvent");
        this.f59888a = flow;
        this.f59889b = uiReceiver;
        this.f59890c = hintReceiver;
        this.f59891d = cachedPageEvent;
    }

    @JvmStatic
    @qd.l
    public static final <T> d3<T> d() {
        return f59885e.e();
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> e(@qd.l q1 q1Var) {
        return f59885e.f(q1Var);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> f(@qd.l q1 q1Var, @qd.m q1 q1Var2) {
        return f59885e.g(q1Var, q1Var2);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> g(@qd.l List<? extends T> list) {
        return f59885e.k(list);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> h(@qd.l List<? extends T> list, int i10) {
        return f59885e.l(list, i10);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> i(@qd.l List<? extends T> list, int i10, int i11) {
        return f59885e.m(list, i10, i11);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> j(@qd.l List<? extends T> list, @qd.l q1 q1Var) {
        return f59885e.n(list, q1Var);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> k(@qd.l List<? extends T> list, @qd.l q1 q1Var, @qd.m q1 q1Var2) {
        return f59885e.o(list, q1Var, q1Var2);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> l(@qd.l List<? extends T> list, @qd.l q1 q1Var, @qd.m q1 q1Var2, int i10) {
        return f59885e.p(list, q1Var, q1Var2, i10);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final <T> d3<T> m(@qd.l List<? extends T> list, @qd.l q1 q1Var, @qd.m q1 q1Var2, int i10, int i11) {
        return f59885e.q(list, q1Var, q1Var2, i10, i11);
    }

    @qd.m
    public final b2.b<T> c() {
        return this.f59891d.invoke();
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<b2<T>> n() {
        return this.f59888a;
    }

    @qd.l
    public final t0 o() {
        return this.f59890c;
    }

    @qd.l
    public final i5 p() {
        return this.f59889b;
    }

    public /* synthetic */ d3(kotlinx.coroutines.flow.i iVar, i5 i5Var, t0 t0Var, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, i5Var, t0Var, (i10 & 8) != 0 ? a.f59892a : function0);
    }
}