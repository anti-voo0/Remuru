package androidx.paging;

import androidx.paging.d0;
import androidx.paging.k2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WrapperPageKeyedDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u0002\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u001bH\u0016¢\u0006\u0004\b\u0002\u0010\u001cJ1\u0010\u001d\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001cR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR,\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/paging/n5;", "", "K", "A", "B", "Landroidx/paging/k2;", "source", "Li/a;", "", "listFunction", "<init>", "(Landroidx/paging/k2;Li/a;)V", "Landroidx/paging/d0$d;", "onInvalidatedCallback", "", "f", "(Landroidx/paging/d0$d;)V", "x", "k", "()V", "Landroidx/paging/k2$c;", "params", "Landroidx/paging/k2$b;", "callback", "M", "(Landroidx/paging/k2$c;Landroidx/paging/k2$b;)V", "Landroidx/paging/k2$d;", "Landroidx/paging/k2$a;", "(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V", "I", "g", "Landroidx/paging/k2;", "h", "Li/a;", "", "o", "()Z", "isInvalid", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n5<K, A, B> extends k2<K, B> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final k2<K, A> f60499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final i.a<List<A>, List<B>> f60500h;

    /* JADX INFO: compiled from: WrapperPageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/paging/n5$a", "Landroidx/paging/k2$a;", "", "data", "adjacentPageKey", "", "a", "(Ljava/util/List;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends k2.a<K, A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k2.a<K, B> f60501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n5<K, A, B> f60502b;

        a(k2.a<K, B> aVar, n5<K, A, B> n5Var) {
            this.f60501a = aVar;
            this.f60502b = n5Var;
        }

        @Override // androidx.paging.k2.a
        public void a(List<? extends A> data, K k10) {
            Intrinsics.p(data, "data");
            this.f60501a.a(d0.f59867e.a(((n5) this.f60502b).f60500h, data), k10);
        }
    }

    /* JADX INFO: compiled from: WrapperPageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/paging/n5$b", "Landroidx/paging/k2$a;", "", "data", "adjacentPageKey", "", "a", "(Ljava/util/List;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends k2.a<K, A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k2.a<K, B> f60503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n5<K, A, B> f60504b;

        b(k2.a<K, B> aVar, n5<K, A, B> n5Var) {
            this.f60503a = aVar;
            this.f60504b = n5Var;
        }

        @Override // androidx.paging.k2.a
        public void a(List<? extends A> data, K k10) {
            Intrinsics.p(data, "data");
            this.f60503a.a(d0.f59867e.a(((n5) this.f60504b).f60500h, data), k10);
        }
    }

    /* JADX INFO: compiled from: WrapperPageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001JA\u0010\n\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\f\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/paging/n5$c", "Landroidx/paging/k2$b;", "", "data", "", "position", "totalCount", "previousPageKey", "nextPageKey", "", "a", "(Ljava/util/List;IILjava/lang/Object;Ljava/lang/Object;)V", "b", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends k2.b<K, A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n5<K, A, B> f60505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k2.b<K, B> f60506b;

        c(n5<K, A, B> n5Var, k2.b<K, B> bVar) {
            this.f60505a = n5Var;
            this.f60506b = bVar;
        }

        @Override // androidx.paging.k2.b
        public void a(List<? extends A> data, int i10, int i11, K k10, K k11) {
            Intrinsics.p(data, "data");
            this.f60506b.a(d0.f59867e.a(((n5) this.f60505a).f60500h, data), i10, i11, k10, k11);
        }

        @Override // androidx.paging.k2.b
        public void b(List<? extends A> data, K k10, K k11) {
            Intrinsics.p(data, "data");
            this.f60506b.b(d0.f59867e.a(((n5) this.f60505a).f60500h, data), k10, k11);
        }
    }

    public n5(@qd.l k2<K, A> source, @qd.l i.a<List<A>, List<B>> listFunction) {
        Intrinsics.p(source, "source");
        Intrinsics.p(listFunction, "listFunction");
        this.f60499g = source;
        this.f60500h = listFunction;
    }

    @Override // androidx.paging.k2
    public void I(@qd.l k2.d<K> params, @qd.l k2.a<K, B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60499g.I(params, new a(callback, this));
    }

    @Override // androidx.paging.k2
    public void K(@qd.l k2.d<K> params, @qd.l k2.a<K, B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60499g.K(params, new b(callback, this));
    }

    @Override // androidx.paging.k2
    public void M(@qd.l k2.c<K> params, @qd.l k2.b<K, B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60499g.M(params, new c(this, callback));
    }

    @Override // androidx.paging.d0
    public void f(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60499g.f(onInvalidatedCallback);
    }

    @Override // androidx.paging.d0
    public void k() {
        this.f60499g.k();
    }

    @Override // androidx.paging.d0
    public boolean o() {
        return this.f60499g.o();
    }

    @Override // androidx.paging.d0
    public void x(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60499g.x(onInvalidatedCallback);
    }
}