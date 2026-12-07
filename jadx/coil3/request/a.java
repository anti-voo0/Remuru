package coil3.request;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.d0;
import coil3.l;
import coil3.memory.e;
import coil3.size.a;
import coil3.util.f0;
import coil3.util.k0;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: RequestService.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001eH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020)2\u0006\u0010,\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001d\u00103\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020)¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00108R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00109R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010;¨\u0006="}, d2 = {"Lcoil3/request/a;", "Lcoil3/request/r;", "Lcoil3/t;", "imageLoader", "Lcoil3/util/f0;", "systemCallbacks", "Lcoil3/util/w;", "logger", "<init>", "(Lcoil3/t;Lcoil3/util/f0;Lcoil3/util/w;)V", "Lcoil3/request/f;", "Landroidx/lifecycle/d0;", "f", "(Lcoil3/request/f;)Landroidx/lifecycle/d0;", "Lcoil3/size/i;", "size", "Lcoil3/size/f;", "l", "(Lcoil3/request/f;Lcoil3/size/i;)Lcoil3/size/f;", "Lcoil3/size/k;", "sizeResolver", "Lcoil3/size/c;", "k", "(Lcoil3/request/f;Lcoil3/size/k;)Lcoil3/size/c;", "Lcoil3/l;", "j", "(Lcoil3/request/f;Lcoil3/size/i;)Lcoil3/l;", "request", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "", "i", "(Lcoil3/request/f;Landroid/graphics/Bitmap$Config;)Z", "Lkotlinx/coroutines/m2;", "job", "findLifecycle", "Lcoil3/request/q;", "c", "(Lcoil3/request/f;Lkotlinx/coroutines/m2;Z)Lcoil3/request/q;", "d", "(Lcoil3/request/f;)Lcoil3/size/k;", "Lcoil3/request/p;", "b", "(Lcoil3/request/f;Lcoil3/size/k;Lcoil3/size/i;)Lcoil3/request/p;", "options", "a", "(Lcoil3/request/p;)Lcoil3/request/p;", "Lcoil3/memory/e$c;", "cacheValue", "e", "(Lcoil3/request/f;Lcoil3/memory/e$c;)Z", "g", "(Lcoil3/request/f;Lcoil3/size/i;)Z", "h", "(Lcoil3/request/p;)Z", "Lcoil3/t;", "Lcoil3/util/f0;", "Lcoil3/util/w;", "Lcoil3/util/q;", "Lcoil3/util/q;", "hardwareBitmapService", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequestService.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestService.android.kt\ncoil3/request/AndroidRequestService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final coil3.t f69398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f0 f69399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final coil3.util.w f69400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final coil3.util.q f69401d;

    public a(@qd.l coil3.t tVar, @qd.l f0 f0Var, @qd.m coil3.util.w wVar) {
        this.f69398a = tVar;
        this.f69399b = f0Var;
        this.f69400c = wVar;
        this.f69401d = coil3.util.r.a(wVar);
    }

    private final d0 f(f fVar) {
        coil3.target.c cVarB = fVar.B();
        return coil3.util.f.e(cVarB instanceof coil3.target.d ? ((coil3.target.d) cVarB).getView().getContext() : fVar.c());
    }

    private final boolean i(f fVar, Bitmap.Config config) {
        if (!coil3.util.b.e(config)) {
            return true;
        }
        if (!k.z(fVar)) {
            return false;
        }
        coil3.target.c cVarB = fVar.B();
        if (!(cVarB instanceof coil3.target.d)) {
            return true;
        }
        View view = ((coil3.target.d) cVarB).getView();
        return !view.isAttachedToWindow() || view.isHardwareAccelerated();
    }

    private final coil3.l j(f fVar, coil3.size.i iVar) {
        Bitmap.Config configE = k.E(fVar);
        boolean zC = k.C(fVar);
        if (!g(fVar, iVar)) {
            configE = Bitmap.Config.ARGB_8888;
        }
        boolean z10 = zC && k.S(fVar).isEmpty() && configE != Bitmap.Config.ALPHA_8;
        l.a aVar = new l.a(MapsKt.n0(fVar.g().f().b(), fVar.l().b()));
        if (configE != k.E(fVar)) {
            aVar.b(k.G(l.c.f69239b), configE);
        }
        if (z10 != k.C(fVar)) {
            aVar.b(k.B(l.c.f69239b), Boolean.valueOf(z10));
        }
        return aVar.a();
    }

    private final coil3.size.c k(f fVar, coil3.size.k kVar) {
        return fVar.h().m() != null ? fVar.h().m() : (fVar.h().o() == null && Intrinsics.g(kVar, coil3.size.k.f69567h1)) ? coil3.size.c.INEXACT : ((fVar.B() instanceof coil3.target.d) && (kVar instanceof coil3.size.m) && ((coil3.target.d) fVar.B()).getView() != null && ((coil3.target.d) fVar.B()).getView() == ((coil3.size.m) kVar).getView()) ? coil3.size.c.INEXACT : coil3.size.c.EXACT;
    }

    private final coil3.size.f l(f fVar, coil3.size.i iVar) {
        coil3.size.a aVarF = iVar.f();
        a.b bVar = a.b.f69553a;
        return (Intrinsics.g(aVarF, bVar) || Intrinsics.g(iVar.e(), bVar)) ? coil3.size.f.FIT : fVar.z();
    }

    @Override // coil3.request.r
    @qd.l
    public p a(@qd.l p pVar) {
        boolean z10;
        coil3.l lVarF = pVar.f();
        if (h(pVar)) {
            z10 = false;
        } else {
            lVarF.getClass();
            l.a aVar = new l.a(lVarF);
            aVar.b(k.G(l.c.f69239b), Bitmap.Config.ARGB_8888);
            lVarF = aVar.a();
            z10 = true;
        }
        return z10 ? p.b(pVar, null, null, null, null, null, null, null, null, null, lVarF, 511, null) : pVar;
    }

    @Override // coil3.request.r
    @qd.l
    public p b(@qd.l f fVar, @qd.l coil3.size.k kVar, @qd.l coil3.size.i iVar) {
        return new p(fVar.c(), iVar, l(fVar, iVar), k(fVar, kVar), fVar.i(), fVar.p(), fVar.u(), fVar.j(), fVar.v(), j(fVar, iVar));
    }

    @Override // coil3.request.r
    @qd.l
    public q c(@qd.l f fVar, @qd.l m2 m2Var, boolean z10) {
        coil3.target.c cVarB = fVar.B();
        if (cVarB instanceof coil3.target.d) {
            d0 d0VarL = k.L(fVar);
            if (d0VarL == null) {
                d0VarL = f(fVar);
            }
            return new v(this.f69398a, fVar, (coil3.target.d) cVarB, d0VarL, m2Var);
        }
        d0 d0VarL2 = k.L(fVar);
        if (d0VarL2 == null) {
            d0VarL2 = z10 ? f(fVar) : null;
        }
        return d0VarL2 != null ? new m(d0VarL2, m2Var) : b.e(m2Var);
    }

    @Override // coil3.request.r
    @qd.l
    public coil3.size.k d(@qd.l f fVar) {
        ImageView.ScaleType scaleType;
        if (fVar.h().o() != null) {
            return fVar.h().o();
        }
        coil3.target.c cVarB = fVar.B();
        if (!(cVarB instanceof coil3.target.d)) {
            return coil3.size.k.f69567h1;
        }
        View view = ((coil3.target.d) cVarB).getView();
        return (view == null || !((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? coil3.size.n.c(view, false, 2, null) : coil3.size.k.f69567h1;
    }

    @Override // coil3.request.r
    public boolean e(@qd.l f fVar, @qd.l e.c cVar) {
        coil3.n nVarD = cVar.d();
        coil3.a aVar = nVarD instanceof coil3.a ? (coil3.a) nVarD : null;
        if (aVar == null) {
            return true;
        }
        return i(fVar, coil3.util.b.d(aVar.b()));
    }

    public final boolean g(@qd.l f fVar, @qd.l coil3.size.i iVar) {
        return (k.S(fVar).isEmpty() || ArraysKt.B8(k0.h(), k.E(fVar))) && (!coil3.util.b.e(k.E(fVar)) || (i(fVar, k.E(fVar)) && this.f69401d.a(iVar)));
    }

    public final boolean h(@qd.l p pVar) {
        return !coil3.util.b.e(k.F(pVar)) || this.f69401d.b();
    }
}