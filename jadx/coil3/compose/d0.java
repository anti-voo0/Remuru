package coil3.compose;

import android.content.Context;
import androidx.compose.runtime.j0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil3.compose.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SingletonSubcomposeAsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001aÁ\u0002\u0010#\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062&\b\u0002\u0010\u000f\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2&\b\u0002\u0010\u0011\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2&\b\u0002\u0010\u0013\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00062\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u00062\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001a·\u0001\u0010'\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0018\u00010\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\u001c\u0010&\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"", "model", "", "contentDescription", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Lcoil3/compose/g$c;", "transform", "Lkotlin/Function2;", "Lcoil3/compose/i0;", "Lcoil3/compose/g$c$c;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/runtime/q;", "loading", "Lcoil3/compose/g$c$d;", "success", "Lcoil3/compose/g$c$b;", "error", "onLoading", "onSuccess", "onError", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "", "clipToBounds", "b", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLandroidx/compose/runtime/h0;III)V", "onState", "content", "a", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "coil-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonSubcomposeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonSubcomposeAsyncImage.kt\ncoil3/compose/SingletonSubcomposeAsyncImageKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,143:1\n5#2:144\n5#2:146\n77#3:145\n77#3:147\n*S KotlinDebug\n*F\n+ 1 SingletonSubcomposeAsyncImage.kt\ncoil3/compose/SingletonSubcomposeAsyncImageKt\n*L\n69#1:144\n131#1:146\n69#1:145\n131#1:147\n*E\n"})
public final class d0 {
    @androidx.compose.runtime.q
    public static final void a(@qd.m Object obj, @qd.m String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function1<? super g.c, Unit> function12, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.l Function3<? super i0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
        Function1<? super g.c, ? extends g.c> function13;
        androidx.compose.ui.g0 g0Var2 = (i13 & 4) != 0 ? androidx.compose.ui.g0.O : g0Var;
        if ((i13 & 8) != 0) {
            g.f68726x.getClass();
            function13 = g.f68728z;
        } else {
            function13 = function1;
        }
        Function1<? super g.c, Unit> function14 = (i13 & 16) != 0 ? null : function12;
        androidx.compose.ui.e eVarI = (i13 & 32) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i13 & 64) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i13 & 128) != 0 ? 1.0f : f10;
        i2 i2Var2 = (i13 & 256) != 0 ? null : i2Var;
        int iB = (i13 & 512) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        boolean z11 = (i13 & 1024) != 0 ? true : z10;
        if (j0.G()) {
            j0.Q(19935049, i11, i12, "coil3.compose.SubcomposeAsyncImage (SingletonSubcomposeAsyncImage.kt:127)");
        }
        int i14 = i11 << 3;
        int i15 = i12 << 3;
        g0.d(obj, str, coil3.g0.a((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())), g0Var2, function13, function14, eVarI, nVarI, f11, i2Var2, iB, z11, function3, h0Var, (i11 & 126) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), ((i11 >> 27) & 14) | (i15 & org.objectweb.asm.w.Y1) | (i15 & 896), 0);
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.q
    public static final void b(@qd.m Object obj, @qd.m String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function4<? super i0, ? super g.c.C0683c, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m Function4<? super i0, ? super g.c.d, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function42, @qd.m Function4<? super i0, ? super g.c.b, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function43, @qd.m Function1<? super g.c.C0683c, Unit> function12, @qd.m Function1<? super g.c.d, Unit> function13, @qd.m Function1<? super g.c.b, Unit> function14, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
        Function1<? super g.c, ? extends g.c> function15;
        androidx.compose.ui.g0 g0Var2 = (i13 & 4) != 0 ? androidx.compose.ui.g0.O : g0Var;
        if ((i13 & 8) != 0) {
            g.f68726x.getClass();
            function15 = g.f68728z;
        } else {
            function15 = function1;
        }
        Function4<? super i0, ? super g.c.C0683c, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function44 = (i13 & 16) != 0 ? null : function4;
        Function4<? super i0, ? super g.c.d, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function45 = (i13 & 32) != 0 ? null : function42;
        Function4<? super i0, ? super g.c.b, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function46 = (i13 & 64) != 0 ? null : function43;
        Function1<? super g.c.C0683c, Unit> function16 = (i13 & 128) != 0 ? null : function12;
        Function1<? super g.c.d, Unit> function17 = (i13 & 256) != 0 ? null : function13;
        Function1<? super g.c.b, Unit> function18 = (i13 & 512) != 0 ? null : function14;
        androidx.compose.ui.e eVarI = (i13 & 1024) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i13 & 2048) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i13 & 4096) != 0 ? 1.0f : f10;
        i2 i2Var2 = (i13 & 8192) != 0 ? null : i2Var;
        int iB = (i13 & 16384) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        boolean z11 = (i13 & 32768) != 0 ? true : z10;
        if (j0.G()) {
            j0.Q(-982876954, i11, i12, "coil3.compose.SubcomposeAsyncImage (SingletonSubcomposeAsyncImage.kt:65)");
        }
        int i14 = i11 << 3;
        int i15 = i12 << 3;
        g0.c(obj, str, coil3.g0.a((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())), g0Var2, function15, function44, function45, function46, function16, function17, function18, eVarI, nVarI, f11, i2Var2, iB, z11, h0Var, (i11 & 126) | (i14 & 7168) | (i14 & 57344) | (i14 & org.objectweb.asm.w.f117652d) | (i14 & 3670016) | (i14 & 29360128) | (i14 & 234881024) | (i14 & 1879048192), ((i11 >> 27) & 14) | (i15 & org.objectweb.asm.w.Y1) | (i15 & 896) | (i15 & 7168) | (i15 & 57344) | (i15 & org.objectweb.asm.w.f117652d) | (i15 & 3670016), 0);
        if (j0.G()) {
            j0.P();
        }
    }
}