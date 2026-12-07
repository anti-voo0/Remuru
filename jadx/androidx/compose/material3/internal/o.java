package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.d8;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AccessibilityUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\" \u0010\u0007\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u000b\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0002\u0012\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0014\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/unit/i;", "a", "F", "m", "()F", "n", "()V", "HorizontalSemanticsBoundsPadding", "b", "q", "r", "VerticalSemanticsBoundsPadding", "Landroidx/compose/ui/g0;", "c", "Landroidx/compose/ui/g0;", "o", "()Landroidx/compose/ui/g0;", "IncreaseHorizontalSemanticsBounds", "d", "p", "IncreaseVerticalSemanticsBounds", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n113#2:79\n113#2:80\n*S KotlinDebug\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n*L\n28#1:79\n29#1:80\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f23358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f23359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f23360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f23361d;

    static {
        float f10 = 10;
        f23358a = f10;
        f23359b = f10;
        g0.a aVar = androidx.compose.ui.g0.O;
        f23360c = d8.u(androidx.compose.ui.semantics.y.e(androidx.compose.ui.layout.v0.a(aVar, new j()), true, new k()), f10, 0.0f, 2, null);
        f23361d = d8.u(androidx.compose.ui.semantics.y.e(androidx.compose.ui.layout.v0.a(aVar, new l()), true, new m()), 0.0f, f10, 1, null);
    }

    public static Unit a(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    public static Unit c(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 g(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final int iF8 = h1Var.f8(f23358a);
        long jX = cVar.x();
        int i10 = iF8 * 2;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(jX, i10, 0));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1() - i10, t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.internal.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o.h(t2VarZ0, iF8, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.layout.t2 t2Var, int i10, t2.a aVar) {
        t2.a.P(aVar, t2Var, -i10, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private static final Unit i(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 j(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final int iF8 = h1Var.f8(f23359b);
        long jX = cVar.x();
        int i10 = iF8 * 2;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(jX, 0, i10));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1() - i10, null, new Function1() { // from class: androidx.compose.material3.internal.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o.k(t2VarZ0, iF8, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.layout.t2 t2Var, int i10, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, -i10, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private static final Unit l(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    public static final float m() {
        return f23358a;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void n() {
    }

    @qd.l
    public static final androidx.compose.ui.g0 o() {
        return f23360c;
    }

    @qd.l
    public static final androidx.compose.ui.g0 p() {
        return f23361d;
    }

    public static final float q() {
        return f23359b;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void r() {
    }
}