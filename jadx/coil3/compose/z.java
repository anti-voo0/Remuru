package coil3.compose;

import android.content.Context;
import androidx.compose.runtime.j0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil3.compose.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SingletonAsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a×\u0001\u0010\u001e\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0099\u0001\u0010#\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\n2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"", "model", "", "contentDescription", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/painter/e;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lcoil3/compose/g$c$c;", "", "onLoading", "Lcoil3/compose/g$c$d;", "onSuccess", "Lcoil3/compose/g$c$b;", "onError", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "", "clipToBounds", "b", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLandroidx/compose/runtime/h0;III)V", "Lcoil3/compose/g$c;", "transform", "onState", "a", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLandroidx/compose/runtime/h0;III)V", "coil-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonAsyncImage.kt\ncoil3/compose/SingletonAsyncImageKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,132:1\n5#2:133\n5#2:135\n77#3:134\n77#3:136\n*S KotlinDebug\n*F\n+ 1 SingletonAsyncImage.kt\ncoil3/compose/SingletonAsyncImageKt\n*L\n65#1:133\n121#1:135\n65#1:134\n121#1:136\n*E\n"})
public final class z {
    @androidx.compose.runtime.q
    public static final void a(@qd.m Object obj, @qd.m String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function1<? super g.c, ? extends g.c> function1, @qd.m Function1<? super g.c, Unit> function12, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
        Function1<? super g.c, ? extends g.c> function1O;
        androidx.compose.ui.g0 g0Var2 = (i13 & 4) != 0 ? androidx.compose.ui.g0.O : g0Var;
        if ((i13 & 8) != 0) {
            g.f68726x.getClass();
            function1O = g.o();
        } else {
            function1O = function1;
        }
        Function1<? super g.c, Unit> function13 = (i13 & 16) != 0 ? null : function12;
        androidx.compose.ui.e eVarI = (i13 & 32) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i13 & 64) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i13 & 128) != 0 ? 1.0f : f10;
        i2 i2Var2 = (i13 & 256) != 0 ? null : i2Var;
        int iB = (i13 & 512) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        boolean z11 = (i13 & 1024) != 0 ? true : z10;
        if (j0.G()) {
            j0.Q(1976030921, i11, i12, "coil3.compose.AsyncImage (SingletonAsyncImage.kt:117)");
        }
        int i14 = i11 << 3;
        d.e(obj, str, coil3.g0.a((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())), g0Var2, function1O, function13, eVarI, nVarI, f11, i2Var2, iB, z11, h0Var, (i11 & 126) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), ((i11 >> 27) & 14) | ((i12 << 3) & org.objectweb.asm.w.Y1), 0);
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.q
    public static final void b(@qd.m Object obj, @qd.m String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.painter.e eVar, @qd.m androidx.compose.ui.graphics.painter.e eVar2, @qd.m androidx.compose.ui.graphics.painter.e eVar3, @qd.m Function1<? super g.c.C0683c, Unit> function1, @qd.m Function1<? super g.c.d, Unit> function12, @qd.m Function1<? super g.c.b, Unit> function13, @qd.m androidx.compose.ui.e eVar4, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, int i10, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12, int i13) {
        androidx.compose.ui.g0 g0Var2 = (i13 & 4) != 0 ? androidx.compose.ui.g0.O : g0Var;
        androidx.compose.ui.graphics.painter.e eVar5 = (i13 & 8) != 0 ? null : eVar;
        androidx.compose.ui.graphics.painter.e eVar6 = (i13 & 16) != 0 ? null : eVar2;
        androidx.compose.ui.graphics.painter.e eVar7 = (i13 & 32) != 0 ? eVar6 : eVar3;
        Function1<? super g.c.C0683c, Unit> function14 = (i13 & 64) != 0 ? null : function1;
        Function1<? super g.c.d, Unit> function15 = (i13 & 128) != 0 ? null : function12;
        Function1<? super g.c.b, Unit> function16 = (i13 & 256) != 0 ? null : function13;
        androidx.compose.ui.e eVarI = (i13 & 512) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar4;
        androidx.compose.ui.layout.n nVarI = (i13 & 1024) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i13 & 2048) != 0 ? 1.0f : f10;
        i2 i2Var2 = (i13 & 4096) != 0 ? null : i2Var;
        int iB = (i13 & 8192) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        boolean z11 = (i13 & 16384) != 0 ? true : z10;
        if (j0.G()) {
            j0.Q(-846727149, i11, i12, "coil3.compose.AsyncImage (SingletonAsyncImage.kt:61)");
        }
        int i14 = i11 << 3;
        int i15 = i12 << 3;
        d.d(obj, str, coil3.g0.a((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())), g0Var2, eVar5, eVar6, eVar7, function14, function15, function16, eVarI, nVarI, f11, i2Var2, iB, z11, h0Var, (i11 & 126) | (i14 & 7168) | (i14 & 57344) | (i14 & org.objectweb.asm.w.f117652d) | (i14 & 3670016) | (i14 & 29360128) | (i14 & 234881024) | (i14 & 1879048192), ((i11 >> 27) & 14) | (i15 & org.objectweb.asm.w.Y1) | (i15 & 896) | (i15 & 7168) | (i15 & 57344) | (i15 & org.objectweb.asm.w.f117652d), 0);
        if (j0.G()) {
            j0.P();
        }
    }
}