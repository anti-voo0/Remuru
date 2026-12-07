package coil3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import coil3.decode.c;
import coil3.decode.c0;
import coil3.fetch.a;
import coil3.fetch.b;
import coil3.fetch.g;
import coil3.fetch.h;
import coil3.fetch.n;
import coil3.h;
import coil3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: RealImageLoader.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0018\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcoil3/request/f;", "request", "", "d", "(Lcoil3/request/f;)Z", "Lkotlinx/coroutines/z0;", "Lcoil3/request/l;", "job", "Lcoil3/request/d;", "c", "(Lcoil3/request/f;Lkotlinx/coroutines/z0;)Lcoil3/request/d;", "result", "Lcoil3/target/c;", "target", "Lcoil3/j;", "eventListener", "Lkotlin/Function0;", "", "setDrawable", "e", "(Lcoil3/request/l;Lcoil3/target/c;Lcoil3/j;Lkotlin/jvm/functions/Function0;)V", "Lcoil3/h$a;", "Lcoil3/z$a;", "options", "a", "(Lcoil3/h$a;Lcoil3/z$a;)Lcoil3/h$a;", "b", "(Lcoil3/z$a;)Z", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n+ 2 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n150#2:112\n150#2:113\n158#2:114\n166#2:115\n166#2:116\n166#2:117\n166#2:118\n166#2:119\n1#3:120\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n*L\n74#1:112\n75#1:113\n78#1:114\n81#1:115\n82#1:116\n83#1:117\n84#1:118\n85#1:119\n*E\n"})
public final class d0 {
    @qd.l
    public static final h.a a(@qd.l h.a aVar, @qd.l z.a aVar2) {
        aVar.n(new o4.a(), Reflection.d(Uri.class));
        aVar.n(new o4.e(), Reflection.d(Integer.class));
        aVar.l(new n4.a(), Reflection.d(l0.class));
        aVar.i(new a.C0692a(), Reflection.d(l0.class));
        aVar.i(new g.a(), Reflection.d(l0.class));
        aVar.i(new n.a(), Reflection.d(l0.class));
        aVar.i(new h.a(), Reflection.d(Drawable.class));
        aVar.i(new b.a(), Reflection.d(Bitmap.class));
        kotlinx.coroutines.sync.h hVarB = kotlinx.coroutines.sync.l.b(v.d(aVar2), 0, 2, null);
        if (b(aVar2)) {
            aVar.g(new c0.a(hVarB));
        }
        aVar.g(new c.C0688c(hVarB, v.c(aVar2)));
        return aVar;
    }

    private static final boolean b(z.a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        coil3.decode.q qVarC = v.c(aVar);
        return Intrinsics.g(qVarC, coil3.decode.q.f68929c) || Intrinsics.g(qVarC, coil3.decode.q.f68930d);
    }

    @qd.l
    public static final coil3.request.d c(@qd.l coil3.request.f fVar, @qd.l z0<? extends coil3.request.l> z0Var) {
        return fVar.B() instanceof coil3.target.d ? coil3.request.x.a(((coil3.target.d) fVar.B()).getView()).b(z0Var) : new coil3.request.o(z0Var);
    }

    public static final boolean d(@qd.l coil3.request.f fVar) {
        return (fVar.B() instanceof coil3.target.d) || coil3.request.k.L(fVar) != null;
    }

    public static final void e(@qd.l coil3.request.l lVar, @qd.m coil3.target.c cVar, @qd.l j jVar, @qd.l Function0<Unit> function0) {
        if (!(cVar instanceof coil3.transition.e)) {
            function0.invoke();
            return;
        }
        coil3.transition.d dVarA = coil3.request.k.V(lVar.getRequest()).a((coil3.transition.e) cVar, lVar);
        if (dVarA instanceof coil3.transition.c) {
            function0.invoke();
        } else {
            jVar.getClass();
            dVarA.a();
        }
    }
}