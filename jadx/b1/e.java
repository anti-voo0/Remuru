package b1;

import android.graphics.Typeface;
import androidx.compose.ui.graphics.drawscope.i;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.platform.o;
import androidx.compose.ui.text.style.u;
import androidx.compose.ui.text.style.y;
import androidx.compose.ui.text.z0;
import androidx.compose.ui.text.z3;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.c0;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.n;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TextPaintExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\u0010\t\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\f*\u00020\u0001H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/ui/text/platform/o;", "Landroidx/compose/ui/text/z3;", "style", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/y;", "Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "Landroidx/compose/ui/text/font/r0;", "Landroid/graphics/Typeface;", "resolveTypeface", "Landroidx/compose/ui/unit/e;", "density", "", "requiresLetterSpacing", "a", "(Landroidx/compose/ui/text/platform/o;Landroidx/compose/ui/text/z3;Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/unit/e;Z)Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/unit/a0;", "letterSpacing", "Landroidx/compose/ui/graphics/h2;", "background", "Landroidx/compose/ui/text/style/a;", "baselineShift", "d", "(JZJLandroidx/compose/ui/text/style/a;)Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/text/style/y;", "textMotion", "", "f", "(Landroidx/compose/ui/text/platform/o;Landroidx/compose/ui/text/style/y;)V", "e", "(Landroidx/compose/ui/text/z3;)Z", "", "blurRadius", "c", "(F)F", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPaintExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPaintExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/TextPaintExtensions_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public final class e {
    @m
    public static final z3 a(@l o oVar, @l z3 z3Var, @l Function4<? super y, ? super v0, ? super q0, ? super r0, ? extends Typeface> function4, @l androidx.compose.ui.unit.e eVar, boolean z10) {
        int iB;
        int iA;
        long jM = a0.m(z3Var.q());
        if (androidx.compose.foundation.internal.d.a(c0.f37207b, jM)) {
            oVar.setTextSize(eVar.s8(z3Var.q()));
        } else if (c0.g(jM, c0.f37210e)) {
            oVar.setTextSize(a0.n(z3Var.q()) * oVar.getTextSize());
        }
        if (e(z3Var)) {
            y yVarO = z3Var.o();
            v0 v0VarT = z3Var.t();
            if (v0VarT == null) {
                v0.f36556b.getClass();
                v0VarT = v0.g();
            }
            q0 q0VarR = z3Var.r();
            if (q0VarR != null) {
                iB = q0VarR.j();
            } else {
                q0.f36507b.getClass();
                iB = q0.b();
            }
            q0 q0VarC = q0.c(iB);
            r0 r0VarS = z3Var.s();
            if (r0VarS != null) {
                iA = r0VarS.n();
            } else {
                r0.f36516b.getClass();
                iA = r0.a();
            }
            oVar.setTypeface(function4.H(yVarO, v0VarT, q0VarC, r0.e(iA)));
        }
        if (z3Var.v() != null && !Intrinsics.g(z3Var.v(), a1.e.f39c.a())) {
            a.f66081a.b(oVar, z3Var.v());
        }
        if (z3Var.p() != null && !Intrinsics.g(z3Var.p(), "")) {
            oVar.setFontFeatureSettings(z3Var.p());
        }
        if (z3Var.A() != null) {
            u uVarA = z3Var.A();
            u.f37076c.getClass();
            if (!Intrinsics.g(uVarA, u.f37078e)) {
                oVar.setTextScaleX(z3Var.A().d() * oVar.getTextScaleX());
                oVar.setTextSkewX(z3Var.A().e() + oVar.getTextSkewX());
            }
        }
        oVar.r(z3Var.m());
        x1 x1VarL = z3Var.l();
        n.f114514b.getClass();
        oVar.n(x1VarL, n.f114516d, z3Var.i());
        oVar.u(z3Var.x());
        oVar.w(z3Var.y());
        oVar.s(z3Var.n());
        if (c0.g(a0.m(z3Var.u()), c0.f37209d) && a0.n(z3Var.u()) != 0.0f) {
            float textScaleX = oVar.getTextScaleX() * oVar.getTextSize();
            float fS8 = eVar.s8(z3Var.u());
            if (textScaleX != 0.0f) {
                oVar.setLetterSpacing(fS8 / textScaleX);
            }
        } else if (c0.g(a0.m(z3Var.u()), c0.f37210e)) {
            oVar.setLetterSpacing(a0.n(z3Var.u()));
        }
        return d(z3Var.u(), z10, z3Var.j(), z3Var.k());
    }

    public static /* synthetic */ z3 b(o oVar, z3 z3Var, Function4 function4, androidx.compose.ui.unit.e eVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return a(oVar, z3Var, function4, eVar, z10);
    }

    public static final float c(float f10) {
        if (f10 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final z3 d(long j10, boolean z10, long j11, androidx.compose.ui.text.style.a aVar) {
        boolean z11;
        boolean z12;
        long j12;
        long jK = j11;
        boolean z13 = false;
        if (z10) {
            z11 = androidx.compose.foundation.internal.d.a(c0.f37207b, a0.m(j10)) && a0.n(j10) != 0.0f;
        }
        h2.a aVar2 = h2.f32494b;
        aVar2.getClass();
        if (!ULong.o(jK, h2.k())) {
            aVar2.getClass();
            z12 = !ULong.o(jK, h2.j());
        }
        if (aVar != null) {
            androidx.compose.ui.text.style.a.f36984b.getClass();
            if (!androidx.compose.ui.text.style.a.h(aVar.l(), androidx.compose.ui.text.style.a.f36987e)) {
                z13 = true;
            }
        }
        if (!z11 && !z12 && !z13) {
            return null;
        }
        if (z11) {
            j12 = j10;
        } else {
            a0.f37194b.getClass();
            j12 = a0.f37196d;
        }
        if (!z12) {
            aVar2.getClass();
            jK = h2.k();
        }
        return new z3(0L, 0L, (v0) null, (q0) null, (r0) null, (y) null, (String) null, j12, z13 ? aVar : null, (u) null, (a1.e) null, jK, (androidx.compose.ui.text.style.n) null, (h5) null, (z0) null, (i) null, 63103, (DefaultConstructorMarker) null);
    }

    public static final boolean e(@l z3 z3Var) {
        return (z3Var.o() == null && z3Var.r() == null && z3Var.t() == null) ? false : true;
    }

    public static final void f(@l o oVar, @m androidx.compose.ui.text.style.y yVar) {
        if (yVar == null) {
            androidx.compose.ui.text.style.y.f37086c.getClass();
            yVar = androidx.compose.ui.text.style.y.f37088e;
        }
        oVar.setFlags(yVar.f() ? oVar.getFlags() | 128 : oVar.getFlags() & (-129));
        int iE = yVar.e();
        y.b.a aVar = y.b.f37092b;
        aVar.getClass();
        if (iE == y.b.f37093c) {
            oVar.setFlags(oVar.getFlags() | 64);
            oVar.setHinting(0);
            return;
        }
        aVar.getClass();
        if (iE == y.b.f37094d) {
            oVar.getFlags();
            oVar.setHinting(1);
            return;
        }
        aVar.getClass();
        if (iE != y.b.f37095e) {
            oVar.getFlags();
        } else {
            oVar.getFlags();
            oVar.setHinting(0);
        }
    }
}