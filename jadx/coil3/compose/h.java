package coil3.compose;

import android.os.Trace;
import androidx.compose.runtime.c1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.platform.m2;
import coil3.compose.g;
import coil3.request.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AsyncImagePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a¡\u0001\u0010\u0015\u001a\u00020\u00142\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001ac\u0010\u001a\u001a\u00020\u00142\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\b2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aQ\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\b2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a!\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"", "model", "Lcoil3/t;", "imageLoader", "Landroidx/compose/ui/graphics/painter/e;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lcoil3/compose/g$c$c;", "", "onLoading", "Lcoil3/compose/g$c$d;", "onSuccess", "Lcoil3/compose/g$c$b;", "onError", "Landroidx/compose/ui/layout/n;", "contentScale", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "Lcoil3/compose/g;", "b", "(Ljava/lang/Object;Lcoil3/t;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;", "Lcoil3/compose/g$c;", "transform", "onState", "c", "(Ljava/lang/Object;Lcoil3/t;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;", "Lcoil3/compose/internal/a;", "state", "d", "(Lcoil3/compose/internal/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;I)Lcoil3/compose/g;", "Lcoil3/compose/j;", "a", "(Landroidx/compose/runtime/h0;I)Lcoil3/compose/j;", "Lcoil3/request/f;", "request", "g", "(Lcoil3/request/f;)V", "", "name", "description", "", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "coil-compose-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,427:1\n26#2,3:428\n30#2:452\n1225#3,6:431\n1225#3,3:442\n1228#3,3:448\n481#4:437\n480#4,4:438\n484#4,2:445\n488#4:451\n480#5:447\n77#6:453\n77#6:454\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n*L\n140#1:428,3\n140#1:452\n145#1:431,6\n146#1:442,3\n146#1:448,3\n146#1:437\n146#1:438,4\n146#1:445,2\n146#1:451\n146#1:447\n393#1:453\n394#1:454\n*E\n"})
public final class h {
    @j6
    @androidx.compose.runtime.q
    private static final j a(androidx.compose.runtime.h0 h0Var, int i10) {
        j jVar;
        if (j0.G()) {
            j0.Q(-793376393, i10, -1, "coil3.compose.previewHandler (AsyncImagePainter.kt:391)");
        }
        if (((Boolean) h0Var.f0(m2.a())).booleanValue()) {
            h0Var.N(-924569787);
            jVar = (j) h0Var.f0(v.d());
            h0Var.J();
        } else {
            h0Var.N(-924512282);
            h0Var.J();
            jVar = null;
        }
        if (j0.G()) {
            j0.P();
        }
        return jVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final g b(@qd.m Object obj, @qd.l coil3.t tVar, @qd.m androidx.compose.ui.graphics.painter.e eVar, @qd.m androidx.compose.ui.graphics.painter.e eVar2, @qd.m androidx.compose.ui.graphics.painter.e eVar3, @qd.m Function1<? super g.c.C0683c, Unit> function1, @qd.m Function1<? super g.c.d, Unit> function12, @qd.m Function1<? super g.c.b, Unit> function13, @qd.m androidx.compose.ui.layout.n nVar, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 4) != 0) {
            eVar = null;
        }
        androidx.compose.ui.graphics.painter.e eVar4 = (i12 & 8) != 0 ? null : eVar2;
        androidx.compose.ui.graphics.painter.e eVar5 = (i12 & 16) != 0 ? eVar4 : eVar3;
        Function1<? super g.c.C0683c, Unit> function14 = (i12 & 32) != 0 ? null : function1;
        Function1<? super g.c.d, Unit> function15 = (i12 & 64) != 0 ? null : function12;
        Function1<? super g.c.b, Unit> function16 = (i12 & 128) == 0 ? function13 : null;
        androidx.compose.ui.layout.n nVarI = (i12 & 256) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        int iB = (i12 & 512) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        if (j0.G()) {
            j0.Q(1219624997, i11, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:91)");
        }
        g gVarD = d(coil3.compose.internal.i.d(obj, tVar, h0Var, i11 & 126), coil3.compose.internal.i.v(eVar, eVar4, eVar5), coil3.compose.internal.i.k(function14, function15, function16), nVarI, iB, h0Var, (i11 >> 15) & 64512);
        if (j0.G()) {
            j0.P();
        }
        return gVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final g c(@qd.m Object obj, @qd.l coil3.t tVar, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function1<? super g.c, Unit> function12, @qd.m androidx.compose.ui.layout.n nVar, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 4) != 0) {
            g.f68726x.getClass();
            function1 = g.f68728z;
        }
        Function1<? super g.c, ? extends g.c> function13 = function1;
        if ((i12 & 8) != 0) {
            function12 = null;
        }
        Function1<? super g.c, Unit> function14 = function12;
        if ((i12 & 16) != 0) {
            nVar = androidx.compose.ui.layout.n.f34236a.i();
        }
        androidx.compose.ui.layout.n nVar2 = nVar;
        if ((i12 & 32) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.f.R.b();
        }
        int i13 = i10;
        if (j0.G()) {
            j0.Q(1066092719, i11, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:124)");
        }
        g gVarD = d(coil3.compose.internal.i.d(obj, tVar, h0Var, i11 & 126), function13, function14, nVar2, i13, h0Var, (i11 >> 3) & 65520);
        if (j0.G()) {
            j0.P();
        }
        return gVarD;
    }

    @androidx.compose.runtime.q
    private static final g d(coil3.compose.internal.a aVar, Function1<? super g.c, ? extends g.c> function1, Function1<? super g.c, Unit> function12, androidx.compose.ui.layout.n nVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        h0Var.N(-1242991349);
        if (j0.G()) {
            j0.Q(-1242991349, i11, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:139)");
        }
        Trace.beginSection("rememberAsyncImagePainter");
        try {
            coil3.request.f fVarM = coil3.compose.internal.i.m(aVar.b(), h0Var, 0);
            g(fVarM);
            g.b bVar = new g.b(aVar.a(), fVarM, aVar.c());
            Object objR0 = h0Var.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar2.a()) {
                objR0 = new g(bVar);
                h0Var.h0(objR0);
            }
            g gVar = (g) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar2.a()) {
                objR02 = new c1(y1.o(EmptyCoroutineContext.f108033a, h0Var));
                h0Var.h0(objR02);
            }
            gVar.f68735n = ((c1) objR02).a();
            gVar.R(function1);
            gVar.M(function12);
            gVar.K(nVar);
            gVar.L(i10);
            gVar.O(a(h0Var, 0));
            gVar.G().setValue(bVar);
            if (j0.G()) {
                j0.P();
            }
            h0Var.J();
            return gVar;
        } finally {
            Trace.endSection();
        }
    }

    private static final Void e(String str, String str2) {
        throw new IllegalArgumentException(androidx.camera.core.impl.utils.m.a("Unsupported type: ", str, ". ", str2));
    }

    static /* synthetic */ Void f(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = android.support.v4.media.d.a("If you wish to display this ", str, ", use androidx.compose.foundation.Image.");
        }
        e(str, str2);
        throw null;
    }

    private static final void g(coil3.request.f fVar) {
        Object objD = fVar.d();
        if (objD instanceof f.a) {
            e("ImageRequest.Builder", "Did you forget to call ImageRequest.Builder.build()?");
            throw null;
        }
        if (objD instanceof l3) {
            f("ImageBitmap", null, 2, null);
            throw null;
        }
        if (objD instanceof androidx.compose.ui.graphics.vector.d) {
            f("ImageVector", null, 2, null);
            throw null;
        }
        if (objD instanceof androidx.compose.ui.graphics.painter.e) {
            f("Painter", null, 2, null);
            throw null;
        }
        i.b(fVar);
    }
}