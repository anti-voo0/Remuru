package androidx.compose.ui.text;

import androidx.compose.runtime.a9;
import androidx.compose.ui.text.style.e;
import androidx.compose.ui.text.style.g;
import androidx.compose.ui.text.style.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ParagraphStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001ac\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010$\"\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%¨\u0006'"}, d2 = {"Landroidx/compose/ui/text/u0;", "start", "stop", "", "fraction", "b", "(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;F)Landroidx/compose/ui/text/u0;", "Landroidx/compose/ui/text/y0;", "c", "(Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/y0;F)Landroidx/compose/ui/text/y0;", "style", "Landroidx/compose/ui/unit/x;", "direction", "e", "(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/u0;", "Landroidx/compose/ui/text/style/l;", "textAlign", "Landroidx/compose/ui/text/style/o;", "textDirection", "Landroidx/compose/ui/unit/a0;", "lineHeight", "Landroidx/compose/ui/text/style/w;", "textIndent", "platformStyle", "Landroidx/compose/ui/text/style/j;", "lineHeightStyle", "Landroidx/compose/ui/text/style/g;", "lineBreak", "Landroidx/compose/ui/text/style/e;", "hyphens", "Landroidx/compose/ui/text/style/y;", "textMotion", "a", "(Landroidx/compose/ui/text/u0;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/u0;", "other", "d", "(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/y0;", "J", "DefaultLineHeight", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,531:1\n252#2:532\n247#2,6:533\n252#2:539\n*S KotlinDebug\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n*L\n465#1:532\n492#1:533,6\n507#1:539\n*E\n"})
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f37126a;

    static {
        androidx.compose.ui.unit.a0.f37194b.getClass();
        f37126a = androidx.compose.ui.unit.a0.f37196d;
    }

    @qd.l
    public static final u0 a(@qd.l u0 u0Var, int i10, int i11, long j10, @qd.m androidx.compose.ui.text.style.w wVar, @qd.m y0 y0Var, @qd.m androidx.compose.ui.text.style.j jVar, int i12, int i13, @qd.m androidx.compose.ui.text.style.y yVar) {
        long j11;
        long j12;
        int iV = i10;
        androidx.compose.ui.text.style.w wVarZ = wVar;
        l.a aVar = androidx.compose.ui.text.style.l.f37047b;
        aVar.getClass();
        if (iV == androidx.compose.ui.text.style.l.g() || iV == u0Var.v()) {
            if (androidx.compose.ui.unit.a0.l(j10) == 0) {
                j11 = 0;
                j12 = j10;
            } else {
                j11 = 0;
                j12 = j10;
                if (androidx.compose.ui.unit.a0.j(j12, u0Var.q())) {
                }
            }
            if (wVarZ == null || wVarZ.equals(u0Var.z())) {
                androidx.compose.ui.text.style.o.f37062b.getClass();
                if ((i11 == androidx.compose.ui.text.style.o.f() || i11 == u0Var.y()) && ((y0Var == null || y0Var.equals(u0Var.s())) && (jVar == null || jVar.equals(u0Var.r())))) {
                    androidx.compose.ui.text.style.g.f36998b.getClass();
                    if (i12 == androidx.compose.ui.text.style.g.d() || i12 == u0Var.p()) {
                        androidx.compose.ui.text.style.e.f36993b.getClass();
                        if ((i13 == androidx.compose.ui.text.style.e.c() || i13 == u0Var.m()) && (yVar == null || yVar.equals(u0Var.A()))) {
                            return u0Var;
                        }
                    }
                }
            }
        } else {
            j11 = 0;
            j12 = j10;
        }
        long jQ = androidx.compose.ui.unit.a0.l(j12) == j11 ? u0Var.q() : j12;
        if (wVarZ == null) {
            wVarZ = u0Var.z();
        }
        androidx.compose.ui.text.style.w wVar2 = wVarZ;
        aVar.getClass();
        if (iV == androidx.compose.ui.text.style.l.g()) {
            iV = u0Var.v();
        }
        int i14 = iV;
        androidx.compose.ui.text.style.o.f37062b.getClass();
        int iY = i11 == androidx.compose.ui.text.style.o.f() ? u0Var.y() : i11;
        y0 y0VarD = d(u0Var, y0Var);
        androidx.compose.ui.text.style.j jVarR = jVar == null ? u0Var.r() : jVar;
        androidx.compose.ui.text.style.g.f36998b.getClass();
        int iP = i12 == androidx.compose.ui.text.style.g.d() ? u0Var.p() : i12;
        androidx.compose.ui.text.style.e.f36993b.getClass();
        return new u0(i14, iY, jQ, wVar2, y0VarD, jVarR, iP, i13 == androidx.compose.ui.text.style.e.c() ? u0Var.m() : i13, yVar == null ? u0Var.A() : yVar, (DefaultConstructorMarker) null);
    }

    @a9
    @qd.l
    public static final u0 b(@qd.l u0 u0Var, @qd.l u0 u0Var2, float f10) {
        int iO = ((androidx.compose.ui.text.style.l) b4.e(androidx.compose.ui.text.style.l.h(u0Var.v()), androidx.compose.ui.text.style.l.h(u0Var2.v()), f10)).o();
        int iN = ((androidx.compose.ui.text.style.o) b4.e(androidx.compose.ui.text.style.o.g(u0Var.y()), androidx.compose.ui.text.style.o.g(u0Var2.y()), f10)).n();
        long jG = b4.g(u0Var.q(), u0Var2.q(), f10);
        androidx.compose.ui.text.style.w wVarZ = u0Var.z();
        if (wVarZ == null) {
            androidx.compose.ui.text.style.w.f37081c.getClass();
            wVarZ = androidx.compose.ui.text.style.w.a();
        }
        androidx.compose.ui.text.style.w wVarZ2 = u0Var2.z();
        if (wVarZ2 == null) {
            androidx.compose.ui.text.style.w.f37081c.getClass();
            wVarZ2 = androidx.compose.ui.text.style.w.a();
        }
        return new u0(iO, iN, jG, androidx.compose.ui.text.style.x.a(wVarZ, wVarZ2, f10), c(u0Var.s(), u0Var2.s(), f10), (androidx.compose.ui.text.style.j) b4.e(u0Var.r(), u0Var2.r(), f10), ((androidx.compose.ui.text.style.g) b4.e(androidx.compose.ui.text.style.g.e(u0Var.p()), androidx.compose.ui.text.style.g.e(u0Var2.p()), f10)).q(), ((androidx.compose.ui.text.style.e) b4.e(androidx.compose.ui.text.style.e.d(u0Var.m()), androidx.compose.ui.text.style.e.d(u0Var2.m()), f10)).k(), (androidx.compose.ui.text.style.y) b4.e(u0Var.A(), u0Var2.A(), f10), (DefaultConstructorMarker) null);
    }

    private static final y0 c(y0 y0Var, y0 y0Var2, float f10) {
        if (y0Var == null && y0Var2 == null) {
            return null;
        }
        if (y0Var == null) {
            y0.f37159c.getClass();
            y0Var = y0.f37161e;
        }
        if (y0Var2 == null) {
            y0.f37159c.getClass();
            y0Var2 = y0.f37161e;
        }
        return e.b(y0Var, y0Var2, f10);
    }

    private static final y0 d(u0 u0Var, y0 y0Var) {
        if (u0Var.s() == null) {
            return y0Var;
        }
        if (y0Var == null) {
            return u0Var.s();
        }
        u0Var.s().getClass();
        return y0Var;
    }

    @qd.l
    public static final u0 e(@qd.l u0 u0Var, @qd.l androidx.compose.ui.unit.x xVar) {
        int iV;
        int iP;
        int iM;
        int iV2 = u0Var.v();
        l.a aVar = androidx.compose.ui.text.style.l.f37047b;
        aVar.getClass();
        if (iV2 == androidx.compose.ui.text.style.l.g()) {
            aVar.getClass();
            iV = androidx.compose.ui.text.style.l.f();
        } else {
            iV = u0Var.v();
        }
        int iE = w4.e(xVar, u0Var.y());
        long jQ = androidx.compose.ui.unit.a0.l(u0Var.q()) == 0 ? f37126a : u0Var.q();
        androidx.compose.ui.text.style.w wVarZ = u0Var.z();
        if (wVarZ == null) {
            androidx.compose.ui.text.style.w.f37081c.getClass();
            wVarZ = androidx.compose.ui.text.style.w.a();
        }
        androidx.compose.ui.text.style.w wVar = wVarZ;
        y0 y0VarS = u0Var.s();
        androidx.compose.ui.text.style.j jVarR = u0Var.r();
        int iP2 = u0Var.p();
        g.a aVar2 = androidx.compose.ui.text.style.g.f36998b;
        aVar2.getClass();
        if (iP2 == androidx.compose.ui.text.style.g.d()) {
            aVar2.getClass();
            iP = androidx.compose.ui.text.style.g.c();
        } else {
            iP = u0Var.p();
        }
        int i10 = iP;
        int iM2 = u0Var.m();
        e.a aVar3 = androidx.compose.ui.text.style.e.f36993b;
        aVar3.getClass();
        if (iM2 == androidx.compose.ui.text.style.e.c()) {
            aVar3.getClass();
            iM = androidx.compose.ui.text.style.e.b();
        } else {
            iM = u0Var.m();
        }
        int i11 = iM;
        androidx.compose.ui.text.style.y yVarA = u0Var.A();
        if (yVarA == null) {
            androidx.compose.ui.text.style.y.f37086c.getClass();
            yVarA = androidx.compose.ui.text.style.y.b();
        }
        return new u0(iV, iE, jQ, wVar, y0VarS, jVarR, i10, i11, yVarA, (DefaultConstructorMarker) null);
    }
}