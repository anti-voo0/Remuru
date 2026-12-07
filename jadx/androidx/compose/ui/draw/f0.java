package androidx.compose.ui.draw;

import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.k3;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.w4;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aC\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a4\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u0011\u001a4\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u0018\u001a\u0013\u0010\u001d\u001a\u00020\u0014*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "elevation", "Landroidx/compose/ui/graphics/j5;", "shape", "", "clip", "i", "(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;Z)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/h2;", "ambientColor", "spotColor", "g", "(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;ZJJ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/draw/v;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "d", "Landroidx/compose/ui/draw/x;", "e", "Landroidx/compose/ui/draw/g0;", "f", "(Landroidx/compose/ui/draw/g0;)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/ShadowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,895:1\n118#2:896\n118#2:897\n118#2:898\n*S KotlinDebug\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/ShadowKt\n*L\n82#1:896\n118#1:897\n114#1:898\n*E\n"})
public final class f0 {
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l j5 j5Var, @qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        return g0Var.w3(new h0(j5Var, lVar));
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l j5 j5Var, @qd.l Function1<? super v, Unit> function1) {
        return g0Var.w3(new b(j5Var, function1));
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l j5 j5Var, @qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        return g0Var.w3(new j0(j5Var, lVar));
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @qd.l j5 j5Var, @qd.l Function1<? super x, Unit> function1) {
        return g0Var.w3(new d(j5Var, function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(g0 g0Var) {
        g0Var.M2(0.0f);
        g0Var.B4(0.0f);
        o0.g.f114490b.getClass();
        g0Var.R9(o0.g.f114491c);
        h2.f32494b.getClass();
        g0Var.R(h2.f32495c);
        g0Var.g9(null);
        g0Var.setAlpha(1.0f);
        n1.f32781b.getClass();
        g0Var.f(n1.f32785f);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, float f10, @qd.l j5 j5Var, boolean z10, long j10, long j11) {
        return (androidx.compose.ui.unit.i.f(f10, (float) 0) > 0 || z10) ? g0Var.w3(new e0(f10, j5Var, z10, j10, j11, null)) : g0Var;
    }

    public static androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, float f10, j5 j5Var, boolean z10, long j10, long j11, int i10, Object obj) {
        boolean z11;
        j5 j5VarA = (i10 & 2) != 0 ? w4.a() : j5Var;
        if ((i10 & 4) != 0) {
            z11 = false;
            if (androidx.compose.ui.unit.i.f(f10, 0) > 0) {
                z11 = true;
            }
        } else {
            z11 = z10;
        }
        return g(g0Var, f10, j5VarA, z11, (i10 & 8) != 0 ? k3.b() : j10, (i10 & 16) != 0 ? k3.b() : j11);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replace with shadow which accepts ambientColor and spotColor parameters", replaceWith = @ReplaceWith(expression = "Modifier.shadow(elevation, shape, clip, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.draw"}))
    @a9
    public static final /* synthetic */ androidx.compose.ui.g0 i(androidx.compose.ui.g0 g0Var, float f10, j5 j5Var, boolean z10) {
        return g(g0Var, f10, j5Var, z10, k3.b(), k3.b());
    }

    public static androidx.compose.ui.g0 j(androidx.compose.ui.g0 g0Var, float f10, j5 j5Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j5Var = w4.a();
        }
        if ((i10 & 4) != 0) {
            z10 = false;
            if (androidx.compose.ui.unit.i.f(f10, 0) > 0) {
                z10 = true;
            }
        }
        return i(g0Var, f10, j5Var, z10);
    }
}