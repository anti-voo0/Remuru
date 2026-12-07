package coil3.compose;

import android.content.Context;
import androidx.compose.runtime.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil3.compose.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SingletonAsyncImagePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0099\u0001\u0010\u0013\u001a\u00020\u00122\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a[\u0010\u0018\u001a\u00020\u00122\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00062\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "model", "Landroidx/compose/ui/graphics/painter/e;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lcoil3/compose/g$c$c;", "", "onLoading", "Lcoil3/compose/g$c$d;", "onSuccess", "Lcoil3/compose/g$c$b;", "onError", "Landroidx/compose/ui/layout/n;", "contentScale", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "Lcoil3/compose/g;", "b", "(Ljava/lang/Object;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;", "Lcoil3/compose/g$c;", "transform", "onState", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;", "coil-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonAsyncImagePainter.kt\ncoil3/compose/SingletonAsyncImagePainterKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,89:1\n5#2:90\n5#2:92\n77#3:91\n77#3:93\n*S KotlinDebug\n*F\n+ 1 SingletonAsyncImagePainter.kt\ncoil3/compose/SingletonAsyncImagePainterKt\n*L\n47#1:90\n83#1:92\n47#1:91\n83#1:93\n*E\n"})
public final class a0 {
    @qd.l
    @androidx.compose.runtime.q
    public static final g a(@qd.m Object obj, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function1<? super g.c, Unit> function12, @qd.m androidx.compose.ui.layout.n nVar, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 2) != 0) {
            g.f68726x.getClass();
            function1 = g.f68728z;
        }
        Function1<? super g.c, ? extends g.c> function13 = function1;
        if ((i12 & 4) != 0) {
            function12 = null;
        }
        Function1<? super g.c, Unit> function14 = function12;
        if ((i12 & 8) != 0) {
            nVar = androidx.compose.ui.layout.n.f34236a.i();
        }
        androidx.compose.ui.layout.n nVar2 = nVar;
        if ((i12 & 16) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.f.R.b();
        }
        int i13 = i10;
        if (j0.G()) {
            j0.Q(-1093003120, i11, -1, "coil3.compose.rememberAsyncImagePainter (SingletonAsyncImagePainter.kt:80)");
        }
        int i14 = i11 << 3;
        g gVarC = h.c(obj, coil3.g0.a((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())), function13, function14, nVar2, i13, h0Var, (i11 & 14) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (i14 & org.objectweb.asm.w.f117652d), 0);
        if (j0.G()) {
            j0.P();
        }
        return gVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final g b(@qd.m Object obj, @qd.m androidx.compose.ui.graphics.painter.e eVar, @qd.m androidx.compose.ui.graphics.painter.e eVar2, @qd.m androidx.compose.ui.graphics.painter.e eVar3, @qd.m Function1<? super g.c.C0683c, Unit> function1, @qd.m Function1<? super g.c.d, Unit> function12, @qd.m Function1<? super g.c.b, Unit> function13, @qd.m androidx.compose.ui.layout.n nVar, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        androidx.compose.ui.graphics.painter.e eVar4 = (i12 & 2) != 0 ? null : eVar;
        androidx.compose.ui.graphics.painter.e eVar5 = (i12 & 4) != 0 ? null : eVar2;
        androidx.compose.ui.graphics.painter.e eVar6 = (i12 & 8) != 0 ? eVar5 : eVar3;
        Function1<? super g.c.C0683c, Unit> function14 = (i12 & 16) != 0 ? null : function1;
        Function1<? super g.c.d, Unit> function15 = (i12 & 32) != 0 ? null : function12;
        Function1<? super g.c.b, Unit> function16 = (i12 & 64) != 0 ? null : function13;
        androidx.compose.ui.layout.n nVarI = (i12 & 128) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        int iB = (i12 & 256) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        if (j0.G()) {
            j0.Q(1650263642, i11, -1, "coil3.compose.rememberAsyncImagePainter (SingletonAsyncImagePainter.kt:44)");
        }
        int i13 = i11 << 3;
        g gVarB = h.b(obj, coil3.g0.a((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())), eVar4, eVar5, eVar6, function14, function15, function16, nVarI, iB, h0Var, (i11 & 14) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13) | (3670016 & i13) | (29360128 & i13) | (234881024 & i13) | (i13 & 1879048192), 0);
        if (j0.G()) {
            j0.P();
        }
        return gVarB;
    }
}