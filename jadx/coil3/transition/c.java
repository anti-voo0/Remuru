package coil3.transition;

import coil3.request.t;
import coil3.transition.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import qd.l;

/* JADX INFO: compiled from: NoneTransition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/transition/c;", "Lcoil3/transition/d;", "Lcoil3/transition/e;", "target", "Lcoil3/request/l;", "result", "<init>", "(Lcoil3/transition/e;Lcoil3/request/l;)V", "", "a", "()V", "Lcoil3/transition/e;", "b", "Lcoil3/request/l;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final e f69609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final coil3.request.l f69610b;

    /* JADX INFO: compiled from: NoneTransition.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcoil3/transition/c$a;", "Lcoil3/transition/d$a;", "<init>", "()V", "Lcoil3/transition/e;", "target", "Lcoil3/request/l;", "result", "Lcoil3/transition/d;", "a", "(Lcoil3/transition/e;Lcoil3/request/l;)Lcoil3/transition/d;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements d.a {
        @Override // coil3.transition.d.a
        @l
        public d a(@l e eVar, @l coil3.request.l lVar) {
            return new c(eVar, lVar);
        }
    }

    public c(@l e eVar, @l coil3.request.l lVar) {
        this.f69609a = eVar;
        this.f69610b = lVar;
    }

    @Override // coil3.transition.d
    public void a() {
        coil3.request.l lVar = this.f69610b;
        if (lVar instanceof t) {
            this.f69609a.c(((t) lVar).i0());
        } else {
            if (!(lVar instanceof coil3.request.e)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f69609a.d(((coil3.request.e) lVar).i0());
        }
    }
}