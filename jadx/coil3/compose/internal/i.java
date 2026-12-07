package coil3.compose.internal;

import android.content.Context;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.q;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.k0;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.unit.w;
import coil3.compose.g;
import coil3.request.NullRequestDataException;
import coil3.request.f;
import coil3.size.a;
import coil3.size.k;
import coil3.t;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.w2;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a_\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010\"\u001a\u00020\u001f*\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\u00020$*\u00020\u0005H\u0001¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0001¢\u0006\u0004\b)\u0010*\u001a\u0015\u0010,\u001a\u0004\u0018\u00010(*\u00020+H\u0001¢\u0006\u0004\b,\u0010*\u001a\u0013\u0010/\u001a\u00020.*\u00020-H\u0002¢\u0006\u0004\b/\u00100\u001a\u0013\u00102\u001a\u00020.*\u000201H\u0002¢\u0006\u0004\b2\u00103\u001a\u001b\u00105\u001a\u000201*\u00020'2\u0006\u00104\u001a\u000201H\u0000¢\u0006\u0004\b5\u00106\u001a\u001b\u00108\u001a\u000201*\u00020'2\u0006\u00107\u001a\u000201H\u0000¢\u0006\u0004\b8\u00106\u001a\"\u0010;\u001a\u000201*\u0002012\f\u0010:\u001a\b\u0012\u0004\u0012\u00020109H\u0080\b¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010>\u001a\u00020=*\u00020+H\u0000¢\u0006\u0004\b>\u0010?\"\u001a\u0010E\u001a\u00020@8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0018\u0010I\u001a\u00020F*\u00020+8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"", "model", "Lcoil3/request/f;", "m", "(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Lcoil3/request/f;", "Landroidx/compose/ui/layout/n;", "contentScale", "n", "(Ljava/lang/Object;Landroidx/compose/ui/layout/n;Landroidx/compose/runtime/h0;I)Lcoil3/request/f;", "Landroidx/compose/ui/graphics/painter/e;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lcoil3/compose/g$c;", "v", "(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;)Lkotlin/jvm/functions/Function1;", "Lcoil3/compose/g$c$c;", "", "onLoading", "Lcoil3/compose/g$c$d;", "onSuccess", "Lcoil3/compose/g$c$b;", "onError", "k", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Lcoil3/t;", "imageLoader", "Lcoil3/compose/internal/a;", "d", "(Ljava/lang/Object;Lcoil3/t;Landroidx/compose/runtime/h0;I)Lcoil3/compose/internal/a;", "Landroidx/compose/ui/g0;", "", "contentDescription", "g", "(Landroidx/compose/ui/g0;Ljava/lang/String;)Landroidx/compose/ui/g0;", "Lcoil3/size/f;", "s", "(Landroidx/compose/ui/layout/n;)Lcoil3/size/f;", "Landroidx/compose/ui/unit/c;", "Lcoil3/size/i;", "t", "(J)Lcoil3/size/i;", "Lo0/n;", "u", "", "Lcoil3/size/a;", "q", "(I)Lcoil3/size/a;", "", "p", "(F)Lcoil3/size/a;", "width", "f", "(JF)F", "height", "e", "Lkotlin/Function0;", "block", "o", "(FLkotlin/jvm/functions/Function0;)F", "Landroidx/compose/ui/unit/v;", "r", "(J)J", "Lkotlin/coroutines/CoroutineContext;", "a", "Lkotlin/coroutines/CoroutineContext;", "i", "()Lkotlin/coroutines/CoroutineContext;", "safeImmediateMainDispatcher", "", "j", "(J)Z", "isPositive", "coil-compose-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/compose/internal/UtilsKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,228:1\n5#2:229\n5#2:243\n77#3:230\n77#3:244\n77#3:251\n1225#4,6:231\n1225#4,6:237\n1225#4,6:245\n205#5:252\n*S KotlinDebug\n*F\n+ 1 utils.kt\ncoil3/compose/internal/UtilsKt\n*L\n45#1:229\n78#1:243\n45#1:230\n78#1:244\n139#1:251\n46#1:231,6\n72#1:237,6\n79#1:245,6\n190#1:252\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final CoroutineContext f68833a;

    static {
        CoroutineContext coroutineContext;
        try {
            w2 w2VarU0 = j1.e().U0();
            w2VarU0.H0(EmptyCoroutineContext.f108033a);
            coroutineContext = w2VarU0;
        } catch (Throwable unused) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        f68833a = coroutineContext;
    }

    @j6
    @l
    @q
    public static final a d(@m Object obj, @l t tVar, @m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1014878424, i10, -1, "coil3.compose.internal.AsyncImageState (utils.kt:138)");
        }
        a aVar = new a(obj, (coil3.compose.e) h0Var.f0(coil3.compose.t.c()), tVar);
        if (j0.G()) {
            j0.P();
        }
        return aVar;
    }

    public static final float e(long j10, float f10) {
        return RangesKt.H(f10, androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10));
    }

    public static final float f(long j10, float f10) {
        return RangesKt.H(f10, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.p(j10));
    }

    @a9
    @l
    public static final g0 g(@l g0 g0Var, @m final String str) {
        return str != null ? y.f(g0Var, false, new Function1() { // from class: coil3.compose.internal.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.h(str, (k0) obj);
            }
        }, 1, null) : g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, n.e());
        return Unit.f107790a;
    }

    @l
    public static final CoroutineContext i() {
        return f68833a;
    }

    public static final boolean j(long j10) {
        return ((double) o0.n.t(j10)) >= 0.5d && ((double) o0.n.m(j10)) >= 0.5d;
    }

    @m
    @a9
    public static final Function1<g.c, Unit> k(@m final Function1<? super g.c.C0683c, Unit> function1, @m final Function1<? super g.c.d, Unit> function12, @m final Function1<? super g.c.b, Unit> function13) {
        if (function1 == null && function12 == null && function13 == null) {
            return null;
        }
        return new Function1() { // from class: coil3.compose.internal.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.l(function1, function12, function13, (g.c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function1 function1, Function1 function12, Function1 function13, g.c cVar) {
        if (cVar instanceof g.c.C0683c) {
            if (function1 != null) {
                function1.invoke(cVar);
            }
        } else if (cVar instanceof g.c.d) {
            if (function12 != null) {
                function12.invoke(cVar);
            }
        } else if (cVar instanceof g.c.b) {
            if (function13 != null) {
                function13.invoke(cVar);
            }
        } else if (!(cVar instanceof g.c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f107790a;
    }

    @l
    @q
    public static final coil3.request.f m(@m Object obj, @m h0 h0Var, int i10) {
        h0Var.N(1319639034);
        if (j0.G()) {
            j0.Q(1319639034, i10, -1, "coil3.compose.internal.requestOf (utils.kt:40)");
        }
        if (obj instanceof coil3.request.f) {
            h0Var.N(-72568693);
            coil3.request.f fVar = (coil3.request.f) obj;
            h0Var.J();
            if (j0.G()) {
                j0.P();
            }
            h0Var.J();
            return fVar;
        }
        h0Var.N(-72529447);
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        boolean zM = h0Var.M(context) | h0Var.M(obj);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            f.a aVar = new f.a(context);
            aVar.f(obj);
            objR0 = aVar.d();
            h0Var.h0(objR0);
        }
        coil3.request.f fVar2 = (coil3.request.f) objR0;
        h0Var.J();
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return fVar2;
    }

    @l
    @q
    public static final coil3.request.f n(@m Object obj, @l androidx.compose.ui.layout.n nVar, @m h0 h0Var, int i10) {
        k kVarA;
        h0Var.N(-329318062);
        if (j0.G()) {
            j0.Q(-329318062, i10, -1, "coil3.compose.internal.requestOfWithSizeResolver (utils.kt:59)");
        }
        boolean z10 = obj instanceof coil3.request.f;
        if (z10) {
            coil3.request.f fVar = (coil3.request.f) obj;
            if (fVar.h().o() != null) {
                if (j0.G()) {
                    j0.P();
                }
                h0Var.J();
                return fVar;
            }
        }
        if (Intrinsics.g(nVar, androidx.compose.ui.layout.n.f34236a.m())) {
            h0Var.N(-858559883);
            h0Var.J();
            kVarA = k.f69567h1;
        } else {
            h0Var.N(-858516855);
            kVarA = coil3.compose.n.a(h0Var, 0);
            h0Var.J();
        }
        if (z10) {
            h0Var.N(-858432194);
            coil3.request.f fVar2 = (coil3.request.f) obj;
            boolean zM = h0Var.M(fVar2) | h0Var.M(kVarA);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == h0.f30440a.a()) {
                f.a aVarE = coil3.request.f.E(fVar2, null, 1, null);
                aVarE.S(kVarA);
                objR0 = aVarE.d();
                h0Var.h0(objR0);
            }
            coil3.request.f fVar3 = (coil3.request.f) objR0;
            h0Var.J();
            if (j0.G()) {
                j0.P();
            }
            h0Var.J();
            return fVar3;
        }
        h0Var.N(-858268390);
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        boolean zM2 = h0Var.M(context) | h0Var.M(obj) | h0Var.M(kVarA);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == h0.f30440a.a()) {
            f.a aVar = new f.a(context);
            aVar.f(obj);
            aVar.S(kVarA);
            objR02 = aVar.d();
            h0Var.h0(objR02);
        }
        coil3.request.f fVar4 = (coil3.request.f) objR02;
        h0Var.J();
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return fVar4;
    }

    public static final float o(float f10, @l Function0<Float> function0) {
        return (Float.isInfinite(f10) || Float.isNaN(f10)) ? function0.invoke().floatValue() : f10;
    }

    private static final coil3.size.a p(float f10) {
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return a.b.f69553a;
        }
        int iL0 = MathKt.L0(f10);
        a.C0700a.b(iL0);
        return a.C0700a.a(iL0);
    }

    private static final coil3.size.a q(int i10) {
        if (i10 == Integer.MAX_VALUE) {
            return a.b.f69553a;
        }
        a.C0700a.b(i10);
        return a.C0700a.a(i10);
    }

    public static final long r(long j10) {
        return w.a(MathKt.L0(o0.n.t(j10)), MathKt.L0(o0.n.m(j10)));
    }

    @a9
    @l
    public static final coil3.size.f s(@l androidx.compose.ui.layout.n nVar) {
        n.a aVar = androidx.compose.ui.layout.n.f34236a;
        return (Intrinsics.g(nVar, aVar.i()) || Intrinsics.g(nVar, aVar.k())) ? coil3.size.f.FIT : coil3.size.f.FILL;
    }

    @a9
    @l
    public static final coil3.size.i t(long j10) {
        return new coil3.size.i(q(androidx.compose.ui.unit.c.p(j10)), q(androidx.compose.ui.unit.c.o(j10)));
    }

    @m
    @a9
    public static final coil3.size.i u(long j10) {
        if (j10 == o0.d.f114479d) {
            return coil3.size.i.f69563d;
        }
        if (j(j10)) {
            return new coil3.size.i(p(o0.n.t(j10)), p(o0.n.m(j10)));
        }
        return null;
    }

    @a9
    @l
    public static final Function1<g.c, g.c> v(@m final androidx.compose.ui.graphics.painter.e eVar, @m final androidx.compose.ui.graphics.painter.e eVar2, @m final androidx.compose.ui.graphics.painter.e eVar3) {
        if (eVar != null || eVar2 != null || eVar3 != null) {
            return new Function1() { // from class: coil3.compose.internal.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.w(eVar, eVar3, eVar2, (g.c) obj);
                }
            };
        }
        coil3.compose.g.f68726x.getClass();
        return coil3.compose.g.f68728z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g.c w(androidx.compose.ui.graphics.painter.e eVar, androidx.compose.ui.graphics.painter.e eVar2, androidx.compose.ui.graphics.painter.e eVar3, g.c cVar) {
        if (cVar instanceof g.c.C0683c) {
            g.c.C0683c c0683c = (g.c.C0683c) cVar;
            if (eVar == null) {
                return c0683c;
            }
            c0683c.getClass();
            return new g.c.C0683c(eVar);
        }
        boolean z10 = cVar instanceof g.c.b;
        g.c cVar2 = cVar;
        if (z10) {
            g.c.b bVar = (g.c.b) cVar;
            boolean z11 = bVar.f().c() instanceof NullRequestDataException;
            cVar2 = bVar;
            cVar2 = bVar;
            if (z11) {
                if (eVar2 != null) {
                    return g.c.b.e(bVar, eVar2, null, 2, null);
                }
            } else if (eVar3 != null) {
                return g.c.b.e(bVar, eVar3, null, 2, null);
            }
        }
        return cVar2;
    }
}