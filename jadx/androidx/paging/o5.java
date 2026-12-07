package androidx.paging;

import androidx.paging.d0;
import androidx.paging.f4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WrapperPositionalDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u001e\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR/\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/paging/o5;", "", "A", "B", "Landroidx/paging/f4;", "source", "Li/a;", "", "listFunction", "<init>", "(Landroidx/paging/f4;Li/a;)V", "Landroidx/paging/d0$d;", "onInvalidatedCallback", "", "f", "(Landroidx/paging/d0$d;)V", "x", "k", "()V", "Landroidx/paging/f4$c;", "params", "Landroidx/paging/f4$b;", "callback", "G", "(Landroidx/paging/f4$c;Landroidx/paging/f4$b;)V", "Landroidx/paging/f4$e;", "Landroidx/paging/f4$d;", "J", "(Landroidx/paging/f4$e;Landroidx/paging/f4$d;)V", "h", "Landroidx/paging/f4;", "i", "Li/a;", "P", "()Li/a;", "", "o", "()Z", "isInvalid", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o5<A, B> extends f4<B> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final f4<A> f60570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final i.a<List<A>, List<B>> f60571i;

    /* JADX INFO: compiled from: WrapperPositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J-\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/paging/o5$a", "Landroidx/paging/f4$b;", "", "data", "", "position", "totalCount", "", "b", "(Ljava/util/List;II)V", "a", "(Ljava/util/List;I)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends f4.b<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f4.b<B> f60572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o5<A, B> f60573b;

        a(f4.b<B> bVar, o5<A, B> o5Var) {
            this.f60572a = bVar;
            this.f60573b = o5Var;
        }

        @Override // androidx.paging.f4.b
        public void a(List<? extends A> data, int i10) {
            Intrinsics.p(data, "data");
            this.f60572a.a(d0.f59867e.a(this.f60573b.P(), data), i10);
        }

        @Override // androidx.paging.f4.b
        public void b(List<? extends A> data, int i10, int i11) {
            Intrinsics.p(data, "data");
            this.f60572a.b(d0.f59867e.a(this.f60573b.P(), data), i10, i11);
        }
    }

    /* JADX INFO: compiled from: WrapperPositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/o5$b", "Landroidx/paging/f4$d;", "", "data", "", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends f4.d<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f4.d<B> f60574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o5<A, B> f60575b;

        b(f4.d<B> dVar, o5<A, B> o5Var) {
            this.f60574a = dVar;
            this.f60575b = o5Var;
        }

        @Override // androidx.paging.f4.d
        public void a(List<? extends A> data) {
            Intrinsics.p(data, "data");
            this.f60574a.a(d0.f59867e.a(this.f60575b.P(), data));
        }
    }

    public o5(@qd.l f4<A> source, @qd.l i.a<List<A>, List<B>> listFunction) {
        Intrinsics.p(source, "source");
        Intrinsics.p(listFunction, "listFunction");
        this.f60570h = source;
        this.f60571i = listFunction;
    }

    @Override // androidx.paging.f4
    public void G(@qd.l f4.c params, @qd.l f4.b<B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60570h.G(params, new a(callback, this));
    }

    @Override // androidx.paging.f4
    public void J(@qd.l f4.e params, @qd.l f4.d<B> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        this.f60570h.J(params, new b(callback, this));
    }

    @qd.l
    public final i.a<List<A>, List<B>> P() {
        return this.f60571i;
    }

    @Override // androidx.paging.d0
    public void f(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60570h.f(onInvalidatedCallback);
    }

    @Override // androidx.paging.d0
    public void k() {
        this.f60570h.k();
    }

    @Override // androidx.paging.d0
    public boolean o() {
        return this.f60570h.o();
    }

    @Override // androidx.paging.d0
    public void x(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60570h.x(onInvalidatedCallback);
    }
}