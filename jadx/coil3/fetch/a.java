package coil3.fetch;

import coil3.decode.x;
import coil3.fetch.j;
import coil3.l0;
import coil3.m0;
import coil3.request.p;
import coil3.t;
import coil3.util.k0;
import coil3.util.z;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AssetUriFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/fetch/a;", "Lcoil3/fetch/j;", "Lcoil3/l0;", "data", "Lcoil3/request/p;", "options", "<init>", "(Lcoil3/l0;Lcoil3/request/p;)V", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/l0;", "b", "Lcoil3/request/p;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f69019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69020b;

    /* JADX INFO: renamed from: coil3.fetch.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcoil3/fetch/a$a;", "Lcoil3/fetch/j$a;", "Lcoil3/l0;", "<init>", "()V", "data", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "b", "(Lcoil3/l0;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0692a implements j.a<l0> {
        @Override // coil3.fetch.j.a
        @qd.m
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(@qd.l l0 l0Var, @qd.l p pVar, @qd.l t tVar) {
            if (k0.j(l0Var)) {
                return new a(l0Var, pVar);
            }
            return null;
        }
    }

    public a(@qd.l l0 l0Var, @qd.l p pVar) {
        this.f69019a = l0Var;
        this.f69020b = pVar;
    }

    @Override // coil3.fetch.j
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) {
        String strR3 = CollectionsKt.r3(CollectionsKt.g2(m0.f(this.f69019a), 1), "/", null, null, 0, null, null, 62, null);
        return new o(new x(okio.m0.e(okio.m0.u(this.f69020b.c().getAssets().open(strR3))), this.f69020b.g(), new coil3.decode.a(strR3)), z.f69671a.b(strR3), coil3.decode.h.DISK);
    }
}