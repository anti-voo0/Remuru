package androidx.paging;

import androidx.paging.b1;
import androidx.paging.d0;
import java.util.IdentityHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WrapperItemKeyedDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0002\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u0018H\u0016¢\u0006\u0004\b\u0002\u0010\u001aJ+\u0010\u001d\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u001f\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0002H\u0016¢\u0006\u0004\b!\u0010\"R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R,\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/paging/m5;", "", "K", "A", "B", "Landroidx/paging/b1;", "source", "Li/a;", "", "listFunction", "<init>", "(Landroidx/paging/b1;Li/a;)V", "Landroidx/paging/d0$d;", "onInvalidatedCallback", "", "f", "(Landroidx/paging/d0$d;)V", "x", "k", "()V", "R", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/paging/b1$c;", "params", "Landroidx/paging/b1$b;", "callback", "(Landroidx/paging/b1$c;Landroidx/paging/b1$b;)V", "Landroidx/paging/b1$d;", "Landroidx/paging/b1$a;", "G", "(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V", "I", "item", "D", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/paging/b1;", "g", "Li/a;", "Ljava/util/IdentityHashMap;", "h", "Ljava/util/IdentityHashMap;", "keyMap", "", "o", "()Z", "isInvalid", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m5<K, A, B> extends b1<K, B> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final b1<K, A> f60373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final i.a<List<A>, List<B>> f60374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final IdentityHashMap<B, K> f60375h;

    /* JADX INFO: compiled from: WrapperItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/m5$a", "Landroidx/paging/b1$a;", "", "data", "", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends b1.a<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b1.a<B> f60376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m5<K, A, B> f60377b;

        a(b1.a<B> aVar, m5<K, A, B> m5Var) {
            this.f60376a = aVar;
            this.f60377b = m5Var;
        }

        @Override // androidx.paging.b1.a
        public void a(List<? extends A> data) {
            Intrinsics.p(data, "data");
            this.f60376a.a(this.f60377b.R(data));
        }
    }

    /* JADX INFO: compiled from: WrapperItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/m5$b", "Landroidx/paging/b1$a;", "", "data", "", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends b1.a<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b1.a<B> f60378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m5<K, A, B> f60379b;

        b(b1.a<B> aVar, m5<K, A, B> m5Var) {
            this.f60378a = aVar;
            this.f60379b = m5Var;
        }

        @Override // androidx.paging.b1.a
        public void a(List<? extends A> data) {
            Intrinsics.p(data, "data");
            this.f60378a.a(this.f60379b.R(data));
        }
    }

    /* JADX INFO: compiled from: WrapperItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J-\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/paging/m5$c", "Landroidx/paging/b1$b;", "", "data", "", "position", "totalCount", "", "b", "(Ljava/util/List;II)V", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends b1.b<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b1.b<B> f60380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m5<K, A, B> f60381b;

        c(b1.b<B> bVar, m5<K, A, B> m5Var) {
            this.f60380a = bVar;
            this.f60381b = m5Var;
        }

        @Override // androidx.paging.b1.a
        public void a(List<? extends A> data) {
            Intrinsics.p(data, "data");
            this.f60380a.a(this.f60381b.R(data));
        }

        @Override // androidx.paging.b1.b
        public void b(List<? extends A> data, int i10, int i11) {
            Intrinsics.p(data, "data");
            this.f60380a.b(this.f60381b.R(data), i10, i11);
        }
    }

    public m5(@qd.l b1<K, A> source, @qd.l i.a<List<A>, List<B>> listFunction) {
        Intrinsics.p(source, "source");
        Intrinsics.p(listFunction, "listFunction");
        this.f60373f = source;
        this.f60374g = listFunction;
        this.f60375h = new IdentityHashMap<>();
    }

    @Override // androidx.paging.b1
    @qd.l
    public K D(@qd.l B item) {
        K k10;
        Intrinsics.p(item, "item");
        synchronized (this.f60375h) {
            k10 = this.f60375h.get(item);
            Intrinsics.m(k10);
        }
        return k10;
    }

    @Override // androidx.paging.b1
    public void G(@qd.l b1.d<K> params, @qd.l b1.a<B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60373f.G(params, new a(callback, this));
    }

    @Override // androidx.paging.b1
    public void I(@qd.l b1.d<K> params, @qd.l b1.a<B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60373f.I(params, new b(callback, this));
    }

    @Override // androidx.paging.b1
    public void K(@qd.l b1.c<K> params, @qd.l b1.b<B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60373f.K(params, new c(callback, this));
    }

    @qd.l
    public final List<B> R(@qd.l List<? extends A> source) {
        Intrinsics.p(source, "source");
        List<B> listA = d0.f59867e.a(this.f60374g, source);
        synchronized (this.f60375h) {
            try {
                int size = listA.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f60375h.put(listA.get(i10), this.f60373f.D(source.get(i10)));
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return listA;
    }

    @Override // androidx.paging.d0
    public void f(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60373f.f(onInvalidatedCallback);
    }

    @Override // androidx.paging.d0
    public void k() {
        this.f60373f.k();
    }

    @Override // androidx.paging.d0
    public boolean o() {
        return this.f60373f.o();
    }

    @Override // androidx.paging.d0
    public void x(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60373f.x(onInvalidatedCallback);
    }
}