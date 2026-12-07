package androidx.paging;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import androidx.recyclerview.widget.k;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PagedListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "PagedListAdapter is deprecated and has been replaced by PagingDataAdapter", replaceWith = @ReplaceWith(expression = "PagingDataAdapter<T, VH>", imports = {"androidx.paging.PagingDataAdapter"}))
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u0005B\u0017\b\u0014\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tB\u0017\b\u0014\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u000f2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0017¢\u0006\u0004\b\u001d\u0010\u0011J/\u0010\u001f\u001a\u00020\u000f2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010%\u001a\u00020\u000f2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000f0!H\u0016¢\u0006\u0004\b%\u0010&J)\u0010'\u001a\u00020\u000f2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000f0!H\u0016¢\u0006\u0004\b'\u0010&J\u0019\u0010+\u001a\u00020*2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020*2\n\u0010-\u001a\u0006\u0012\u0002\b\u00030(¢\u0006\u0004\b.\u0010,J%\u0010/\u001a\u00020*2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(2\n\u0010-\u001a\u0006\u0012\u0002\b\u00030(¢\u0006\u0004\b/\u00100R&\u00108\u001a\b\u0012\u0004\u0012\u00028\u0000018\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b6\u00107\u001a\u0004\b4\u00105R<\u0010$\u001a$\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\u0004\u0012\u00020\u000f0!8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b9\u0010:\u0012\u0004\b;\u00107R\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r8VX\u0096\u0004¢\u0006\f\u0012\u0004\b>\u00107\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Landroidx/paging/x2;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$e0;", "VH", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/k$f;", "diffCallback", "<init>", "(Landroidx/recyclerview/widget/k$f;)V", "Landroidx/recyclerview/widget/c;", "config", "(Landroidx/recyclerview/widget/c;)V", "Landroidx/paging/r2;", "pagedList", "", "o", "(Landroidx/paging/r2;)V", "Ljava/lang/Runnable;", "commitCallback", "p", "(Landroidx/paging/r2;Ljava/lang/Runnable;)V", "", "position", "getItem", "(I)Ljava/lang/Object;", "getItemCount", "()I", "currentList", "l", "previousList", "m", "(Landroidx/paging/r2;Landroidx/paging/r2;)V", "Lkotlin/Function2;", "Landroidx/paging/r1;", "Landroidx/paging/o1;", "listener", "e", "(Lkotlin/jvm/functions/Function2;)V", "n", "Landroidx/paging/p1;", "header", "Landroidx/recyclerview/widget/h;", "s", "(Landroidx/paging/p1;)Landroidx/recyclerview/widget/h;", "footer", "q", "u", "(Landroidx/paging/p1;Landroidx/paging/p1;)Landroidx/recyclerview/widget/h;", "Landroidx/paging/h;", "a", "Landroidx/paging/h;", "h", "()Landroidx/paging/h;", "i", "()V", "differ", "b", "Lkotlin/jvm/functions/Function2;", "j", "f", "()Landroidx/paging/r2;", "g", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class x2<T, VH extends RecyclerView.e0> extends RecyclerView.h<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h<T> f60848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<r2<T>, r2<T>, Unit> f60849b;

    protected x2(@qd.l k.f<T> diffCallback) {
        Intrinsics.p(diffCallback, "diffCallback");
        Function2<r2<T>, r2<T>, Unit> function2 = new Function2() { // from class: androidx.paging.t2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                this.f60760a.getClass();
                return Unit.f107790a;
            }
        };
        this.f60849b = function2;
        h<T> hVar = new h<>(this, diffCallback);
        this.f60848a = hVar;
        hVar.f(function2);
    }

    public static Unit d(x2 x2Var, r2 r2Var, r2 r2Var2) {
        x2Var.getClass();
        return Unit.f107790a;
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    private static /* synthetic */ void j() {
    }

    private static final Unit k(x2 x2Var, r2 r2Var, r2 r2Var2) {
        x2Var.getClass();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(p1 p1Var, r1 loadType, o1 loadState) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(loadState, "loadState");
        if (loadType == r1.APPEND) {
            p1Var.f(loadState);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(p1 p1Var, r1 loadType, o1 loadState) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(loadState, "loadState");
        if (loadType == r1.PREPEND) {
            p1Var.f(loadState);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(p1 p1Var, p1 p1Var2, r1 loadType, o1 loadState) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(loadState, "loadState");
        if (loadType == r1.PREPEND) {
            p1Var.f(loadState);
        } else if (loadType == r1.APPEND) {
            p1Var2.f(loadState);
        }
        return Unit.f107790a;
    }

    public void e(@qd.l Function2<? super r1, ? super o1, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60848a.d(listener);
    }

    @qd.m
    public r2<T> f() {
        return this.f60848a.i();
    }

    @qd.m
    protected T getItem(int i10) {
        return (T) this.f60848a.k(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.f60848a.l();
    }

    @qd.l
    public final h<T> h() {
        return this.f60848a;
    }

    @Deprecated(message = "Use the two argument variant instead.", replaceWith = @ReplaceWith(expression = "onCurrentListChanged(previousList, currentList)", imports = {}))
    public void l(@qd.m r2<T> r2Var) {
    }

    public void m(@qd.m r2<T> r2Var, @qd.m r2<T> r2Var2) {
    }

    public void n(@qd.l Function2<? super r1, ? super o1, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60848a.z(listener);
    }

    public void o(@qd.m r2<T> r2Var) {
        this.f60848a.G(r2Var);
    }

    public void p(@qd.m r2<T> r2Var, @qd.m Runnable runnable) {
        this.f60848a.H(r2Var, runnable);
    }

    @qd.l
    public final androidx.recyclerview.widget.h q(@qd.l final p1<?> footer) {
        Intrinsics.p(footer, "footer");
        e(new Function2() { // from class: androidx.paging.v2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return x2.r(footer, (r1) obj, (o1) obj2);
            }
        });
        return new androidx.recyclerview.widget.h((RecyclerView.h<? extends RecyclerView.e0>[]) new RecyclerView.h[]{this, footer});
    }

    @qd.l
    public final androidx.recyclerview.widget.h s(@qd.l final p1<?> header) {
        Intrinsics.p(header, "header");
        e(new Function2() { // from class: androidx.paging.u2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return x2.t(header, (r1) obj, (o1) obj2);
            }
        });
        return new androidx.recyclerview.widget.h((RecyclerView.h<? extends RecyclerView.e0>[]) new RecyclerView.h[]{header, this});
    }

    @qd.l
    public final androidx.recyclerview.widget.h u(@qd.l final p1<?> header, @qd.l final p1<?> footer) {
        Intrinsics.p(header, "header");
        Intrinsics.p(footer, "footer");
        e(new Function2() { // from class: androidx.paging.w2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return x2.v(header, footer, (r1) obj, (o1) obj2);
            }
        });
        return new androidx.recyclerview.widget.h((RecyclerView.h<? extends RecyclerView.e0>[]) new RecyclerView.h[]{header, this, footer});
    }

    protected x2(@qd.l androidx.recyclerview.widget.c<T> config) {
        Intrinsics.p(config, "config");
        Function2<r2<T>, r2<T>, Unit> function2 = new Function2() { // from class: androidx.paging.t2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                this.f60760a.getClass();
                return Unit.f107790a;
            }
        };
        this.f60849b = function2;
        h<T> hVar = new h<>(new androidx.recyclerview.widget.b(this), config);
        this.f60848a = hVar;
        hVar.f(function2);
    }
}