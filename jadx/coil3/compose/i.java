package coil3.compose;

import android.graphics.drawable.Drawable;
import android.view.View;
import coil3.compose.g;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AsyncImagePainter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\r\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcoil3/request/f;", "request", "", "b", "(Lcoil3/request/f;)V", "Lcoil3/compose/g$c;", "previous", "current", "Landroidx/compose/ui/layout/n;", "contentScale", "Lcoil3/compose/internal/e;", "a", "(Lcoil3/compose/g$c;Lcoil3/compose/g$c;Landroidx/compose/ui/layout/n;)Lcoil3/compose/internal/e;", "coil3/compose/i$a", "Lcoil3/compose/i$a;", "fakeTransitionTarget", "coil-compose-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.android.kt\ncoil3/compose/AsyncImagePainter_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a f68796a = new a();

    /* JADX INFO: compiled from: AsyncImagePainter.android.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"coil3/compose/i$a", "Lcoil3/transition/e;", "", "e", "()Ljava/lang/Void;", "view", "Landroid/graphics/drawable/Drawable;", "b", "()Landroid/graphics/drawable/Drawable;", "drawable", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements coil3.transition.e {
        a() {
        }

        @Override // coil3.transition.e
        public Drawable b() {
            return null;
        }

        public Void e() {
            throw new UnsupportedOperationException();
        }

        @Override // coil3.transition.e
        public View getView() {
            throw new UnsupportedOperationException();
        }
    }

    @qd.m
    public static final coil3.compose.internal.e a(@qd.l g.c cVar, @qd.l g.c cVar2, @qd.l androidx.compose.ui.layout.n nVar) {
        coil3.request.l lVarF;
        if (!(cVar2 instanceof g.c.d)) {
            if (cVar2 instanceof g.c.b) {
                lVarF = ((g.c.b) cVar2).f();
            }
            return null;
        }
        lVarF = ((g.c.d) cVar2).f();
        coil3.transition.d dVarA = coil3.request.k.V(lVarF.getRequest()).a(f68796a, lVarF);
        if (dVarA instanceof coil3.transition.b) {
            coil3.transition.b bVar = (coil3.transition.b) dVarA;
            return new coil3.compose.internal.e(cVar instanceof g.c.C0683c ? cVar.a() : null, cVar2.a(), nVar, bVar.b(), ((lVarF instanceof coil3.request.t) && ((coil3.request.t) lVarF).f()) ? false : true, bVar.c());
        }
        return null;
    }

    public static final void b(@qd.l coil3.request.f fVar) {
        if (fVar.B() != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
        if (coil3.request.k.L(fVar) != null) {
            throw new IllegalArgumentException("request.lifecycle must be null.");
        }
    }
}