package androidx.compose.ui.text;

import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.i5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SpanStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0002\u001a\u00020\u0010*\u00020\u0010H\u0002¢\u0006\u0004\b\u0002\u0010\u0015\u001a-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u00162\b\u0010\r\u001a\u0004\u0018\u00010\u00162\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a½\u0001\u0010:\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00103\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u0001042\b\u00106\u001a\u0004\u0018\u00010\u00102\b\u00107\u001a\u0004\u0018\u00010\u00162\b\u00109\u001a\u0004\u0018\u000108H\u0000¢\u0006\u0004\b:\u0010;\u001a\u001f\u0010=\u001a\u0004\u0018\u00010\u0016*\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b=\u0010>\"\u0014\u0010@\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010?\"\u0014\u0010A\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010?\"\u0014\u0010B\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010?\"\u0014\u0010C\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010?\"\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010E¨\u0006G"}, d2 = {"Landroidx/compose/ui/unit/a0;", "a", "b", "", "t", "g", "(JJF)J", "T", "fraction", "e", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "Landroidx/compose/ui/text/z3;", "start", "stop", "d", "(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z3;F)Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/graphics/h5;", "lhs", "rhs", "i", "(Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/h5;F)Landroidx/compose/ui/graphics/h5;", "(Landroidx/compose/ui/graphics/h5;)Landroidx/compose/ui/graphics/h5;", "Landroidx/compose/ui/text/z0;", "f", "(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/z0;F)Landroidx/compose/ui/text/z0;", "style", "j", "(Landroidx/compose/ui/text/z3;)Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/x1;", "brush", "alpha", "fontSize", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Landroidx/compose/ui/text/style/a;", "baselineShift", "Landroidx/compose/ui/text/style/u;", "textGeometricTransform", "La1/e;", "localeList", "background", "Landroidx/compose/ui/text/style/n;", "textDecoration", "shadow", "platformStyle", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "c", "(Landroidx/compose/ui/text/z3;JLandroidx/compose/ui/graphics/x1;FJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;)Landroidx/compose/ui/text/z3;", "other", "h", "(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z0;)Landroidx/compose/ui/text/z0;", "J", "DefaultFontSize", "DefaultLetterSpacing", "DefaultBackgroundColor", "DefaultColor", "Landroidx/compose/ui/text/style/t;", "Landroidx/compose/ui/text/style/t;", "DefaultColorForegroundStyle", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpanStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 BaselineShift.kt\nandroidx/compose/ui/text/style/BaselineShiftKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,931:1\n252#2:932\n252#2:933\n252#2:934\n247#2,6:938\n247#2,6:945\n252#2:952\n252#2:953\n63#3:935\n646#4:936\n635#4:937\n635#4:944\n635#4:951\n646#4:954\n635#4:955\n*S KotlinDebug\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n*L\n714#1:932\n815#1:933\n822#1:934\n867#1:938,6\n873#1:945,6\n904#1:952\n910#1:953\n828#1:935\n831#1:936\n831#1:937\n868#1:944\n884#1:951\n918#1:954\n918#1:955\n*E\n"})
public final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f36306a = androidx.compose.ui.unit.b0.m(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f36307b = androidx.compose.ui.unit.b0.m(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f36308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f36309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.text.style.t f36310e;

    static {
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        f36308c = androidx.compose.ui.graphics.h2.j();
        aVar.getClass();
        long jA = androidx.compose.ui.graphics.h2.a();
        f36309d = jA;
        f36310e = androidx.compose.ui.text.style.t.f37072a.b(jA);
    }

    public static androidx.compose.ui.text.style.t a() {
        return f36310e;
    }

    private static final h5 b(h5 h5Var) {
        return h5.c(h5Var, androidx.compose.ui.graphics.h2.w(h5Var.f(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0178  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final z3 c(@qd.l z3 z3Var, long j10, @qd.m androidx.compose.ui.graphics.x1 x1Var, float f10, long j11, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.r0 r0Var, @qd.m androidx.compose.ui.text.font.y yVar, @qd.m String str, long j12, @qd.m androidx.compose.ui.text.style.a aVar, @qd.m androidx.compose.ui.text.style.u uVar, @qd.m a1.e eVar, long j13, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m h5 h5Var, @qd.m z0 z0Var, @qd.m androidx.compose.ui.graphics.drawscope.i iVar) {
        androidx.compose.ui.text.style.a aVarK;
        long j14;
        h5 h5VarX;
        z0 z0Var2;
        androidx.compose.ui.graphics.drawscope.i iVarN;
        androidx.compose.ui.text.font.q0 q0VarR = q0Var;
        androidx.compose.ui.text.font.r0 r0VarS = r0Var;
        androidx.compose.ui.text.font.y yVarO = yVar;
        String strP = str;
        long jU = j12;
        if (((androidx.compose.ui.unit.a0.l(j11) == 0) || androidx.compose.ui.unit.a0.j(j11, z3Var.q())) && ((x1Var != null || j10 == 16 || androidx.compose.ui.graphics.h2.y(j10, z3Var.z().l())) && ((q0VarR == null || q0VarR.equals(z3Var.r())) && ((v0Var == null || v0Var.equals(z3Var.t())) && ((yVarO == null || yVarO == z3Var.o()) && (((jU & 1095216660480L) == 0 || androidx.compose.ui.unit.a0.j(jU, z3Var.u())) && ((nVar == null || nVar.equals(z3Var.y())) && Intrinsics.g(x1Var, z3Var.z().u0()) && ((x1Var == null || f10 == z3Var.z().getAlpha()) && ((r0VarS == null || r0VarS.equals(z3Var.s())) && (strP == null || strP.equals(z3Var.p()))))))))))) {
            if (aVar != null) {
                aVarK = aVar;
                if (aVarK.equals(z3Var.k())) {
                }
                androidx.compose.ui.text.style.t tVarC = z3Var.z().c(x1Var != null ? androidx.compose.ui.text.style.t.f37072a.a(x1Var, f10) : androidx.compose.ui.text.style.t.f37072a.b(j10));
                if (yVarO == null) {
                    yVarO = z3Var.o();
                }
                long jQ = (j11 & 1095216660480L) == 0 ? z3Var.q() : j11;
                androidx.compose.ui.text.font.v0 v0VarT = v0Var == null ? z3Var.t() : v0Var;
                if (q0VarR == null) {
                    q0VarR = z3Var.r();
                }
                if (r0VarS == null) {
                    r0VarS = z3Var.s();
                }
                if (strP == null) {
                    strP = z3Var.p();
                }
                if ((jU & 1095216660480L) == 0) {
                    jU = z3Var.u();
                }
                if (aVarK == null) {
                    aVarK = z3Var.k();
                }
                androidx.compose.ui.text.style.u uVarA = uVar == null ? z3Var.A() : uVar;
                a1.e eVarV = eVar == null ? z3Var.v() : eVar;
                if (j14 == 16) {
                    j14 = z3Var.j();
                }
                androidx.compose.ui.text.style.n nVarY = nVar == null ? z3Var.y() : nVar;
                if (h5VarX == null) {
                    h5VarX = z3Var.x();
                }
                z0 z0VarH = h(z3Var, z0Var2);
                if (iVarN == null) {
                    iVarN = z3Var.n();
                }
                return new z3(tVarC, jQ, v0VarT, q0VarR, r0VarS, yVarO, strP, jU, aVarK, uVarA, eVarV, j14, nVarY, h5VarX, z0VarH, iVarN, (DefaultConstructorMarker) null);
            }
            aVarK = aVar;
            if (uVar == null || uVar.equals(z3Var.A())) {
                if (eVar == null || eVar.equals(z3Var.v())) {
                    j14 = j13;
                    if (j14 == 16 || androidx.compose.ui.graphics.h2.y(j14, z3Var.j())) {
                        h5VarX = h5Var;
                        if (h5VarX == null || h5VarX.equals(z3Var.x())) {
                            z0Var2 = z0Var;
                            if (z0Var2 == null || z0Var2.equals(z3Var.w())) {
                                iVarN = iVar;
                                if (iVarN == null || iVarN.equals(z3Var.n())) {
                                    return z3Var;
                                }
                            }
                        }
                        iVarN = iVar;
                    }
                    z0Var2 = z0Var;
                    iVarN = iVar;
                }
                h5VarX = h5Var;
                z0Var2 = z0Var;
                iVarN = iVar;
            }
            androidx.compose.ui.text.style.t tVarC2 = z3Var.z().c(x1Var != null ? androidx.compose.ui.text.style.t.f37072a.a(x1Var, f10) : androidx.compose.ui.text.style.t.f37072a.b(j10));
            if (yVarO == null) {
            }
            if ((j11 & 1095216660480L) == 0) {
            }
            if (v0Var == null) {
            }
            if (q0VarR == null) {
            }
            if (r0VarS == null) {
            }
            if (strP == null) {
            }
            if ((jU & 1095216660480L) == 0) {
            }
            if (aVarK == null) {
            }
            if (uVar == null) {
            }
            if (eVar == null) {
            }
            if (j14 == 16) {
            }
            if (nVar == null) {
            }
            if (h5VarX == null) {
            }
            z0 z0VarH2 = h(z3Var, z0Var2);
            if (iVarN == null) {
            }
            return new z3(tVarC2, jQ, v0VarT, q0VarR, r0VarS, yVarO, strP, jU, aVarK, uVarA, eVarV, j14, nVarY, h5VarX, z0VarH2, iVarN, (DefaultConstructorMarker) null);
        }
        aVarK = aVar;
        j14 = j13;
        h5VarX = h5Var;
        z0Var2 = z0Var;
        iVarN = iVar;
        androidx.compose.ui.text.style.t tVarC22 = z3Var.z().c(x1Var != null ? androidx.compose.ui.text.style.t.f37072a.a(x1Var, f10) : androidx.compose.ui.text.style.t.f37072a.b(j10));
        if (yVarO == null) {
        }
        if ((j11 & 1095216660480L) == 0) {
        }
        if (v0Var == null) {
        }
        if (q0VarR == null) {
        }
        if (r0VarS == null) {
        }
        if (strP == null) {
        }
        if ((jU & 1095216660480L) == 0) {
        }
        if (aVarK == null) {
        }
        if (uVar == null) {
        }
        if (eVar == null) {
        }
        if (j14 == 16) {
        }
        if (nVar == null) {
        }
        if (h5VarX == null) {
        }
        z0 z0VarH22 = h(z3Var, z0Var2);
        if (iVarN == null) {
        }
        return new z3(tVarC22, jQ, v0VarT, q0VarR, r0VarS, yVarO, strP, jU, aVarK, uVarA, eVarV, j14, nVarY, h5VarX, z0VarH22, iVarN, (DefaultConstructorMarker) null);
    }

    @qd.l
    public static final z3 d(@qd.l z3 z3Var, @qd.l z3 z3Var2, float f10) {
        androidx.compose.ui.text.style.t tVarB = androidx.compose.ui.text.style.q.b(z3Var.z(), z3Var2.z(), f10);
        androidx.compose.ui.text.font.y yVar = (androidx.compose.ui.text.font.y) e(z3Var.o(), z3Var2.o(), f10);
        long jG = g(z3Var.q(), z3Var2.q(), f10);
        androidx.compose.ui.text.font.v0 v0VarT = z3Var.t();
        if (v0VarT == null) {
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            v0VarT = androidx.compose.ui.text.font.v0.f36570p;
        }
        androidx.compose.ui.text.font.v0 v0VarT2 = z3Var2.t();
        if (v0VarT2 == null) {
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            v0VarT2 = androidx.compose.ui.text.font.v0.f36570p;
        }
        androidx.compose.ui.text.font.v0 v0VarA = androidx.compose.ui.text.font.y0.a(v0VarT, v0VarT2, f10);
        androidx.compose.ui.text.font.q0 q0Var = (androidx.compose.ui.text.font.q0) e(z3Var.r(), z3Var2.r(), f10);
        androidx.compose.ui.text.font.r0 r0Var = (androidx.compose.ui.text.font.r0) e(z3Var.s(), z3Var2.s(), f10);
        String str = (String) e(z3Var.p(), z3Var2.p(), f10);
        long jG2 = g(z3Var.u(), z3Var2.u(), f10);
        androidx.compose.ui.text.style.a aVarK = z3Var.k();
        float fL = aVarK != null ? aVarK.l() : 0.0f;
        androidx.compose.ui.text.style.a aVarK2 = z3Var2.k();
        float fR = androidx.compose.ui.util.f.r(fL, aVarK2 != null ? aVarK2.l() : 0.0f, f10);
        androidx.compose.ui.text.style.u uVarA = z3Var.A();
        if (uVarA == null) {
            androidx.compose.ui.text.style.u.f37076c.getClass();
            uVarA = androidx.compose.ui.text.style.u.f37078e;
        }
        androidx.compose.ui.text.style.u uVarA2 = z3Var2.A();
        if (uVarA2 == null) {
            androidx.compose.ui.text.style.u.f37076c.getClass();
            uVarA2 = androidx.compose.ui.text.style.u.f37078e;
        }
        return new z3(tVarB, jG, v0VarA, q0Var, r0Var, yVar, str, jG2, androidx.compose.ui.text.style.a.e(fR), androidx.compose.ui.text.style.v.a(uVarA, uVarA2, f10), (a1.e) e(z3Var.v(), z3Var2.v(), f10), androidx.compose.ui.graphics.j2.q(z3Var.j(), z3Var2.j(), f10), (androidx.compose.ui.text.style.n) e(z3Var.y(), z3Var2.y(), f10), i(z3Var.x(), z3Var2.x(), f10), f(z3Var.w(), z3Var2.w(), f10), (androidx.compose.ui.graphics.drawscope.i) e(z3Var.n(), z3Var2.n(), f10), (DefaultConstructorMarker) null);
    }

    public static final <T> T e(T t10, T t11, float f10) {
        return ((double) f10) < 0.5d ? t10 : t11;
    }

    private static final z0 f(z0 z0Var, z0 z0Var2, float f10) {
        if (z0Var == null && z0Var2 == null) {
            return null;
        }
        if (z0Var == null) {
            z0.f37171a.getClass();
            z0Var = z0.f37173c;
        }
        if (z0Var2 == null) {
            z0.f37171a.getClass();
        }
        return z0Var;
    }

    public static final long g(long j10, long j11, float f10) {
        return (androidx.compose.ui.unit.a0.l(j10) == 0 || (1095216660480L & j11) == 0) ? ((androidx.compose.ui.unit.a0) e(androidx.compose.ui.unit.a0.c(j10), androidx.compose.ui.unit.a0.c(j11), f10)).w() : androidx.compose.ui.unit.b0.u(j10, j11, f10);
    }

    private static final z0 h(z3 z3Var, z0 z0Var) {
        if (z3Var.w() == null) {
            return z0Var;
        }
        if (z0Var == null) {
            return z3Var.w();
        }
        z0 z0VarW = z3Var.w();
        z0VarW.getClass();
        return z0VarW;
    }

    @qd.m
    public static final h5 i(@qd.m h5 h5Var, @qd.m h5 h5Var2, float f10) {
        if (!u.f37110b) {
            if (h5Var == null) {
                h5Var = new h5(0L, 0L, 0.0f, 7, null);
            }
            if (h5Var2 == null) {
                h5Var2 = new h5(0L, 0L, 0.0f, 7, null);
            }
            return i5.a(h5Var, h5Var2, f10);
        }
        if (h5Var == null && h5Var2 == null) {
            return null;
        }
        if (h5Var != null) {
            return h5Var2 == null ? i5.a(h5Var, b(h5Var), f10) : i5.a(h5Var, h5Var2, f10);
        }
        Intrinsics.m(h5Var2);
        return i5.a(b(h5Var2), h5Var2, f10);
    }

    @qd.l
    public static final z3 j(@qd.l z3 z3Var) {
        int iJ;
        int iN;
        float fL;
        androidx.compose.ui.text.style.t tVarB = z3Var.z().b(new a4());
        long jQ = androidx.compose.ui.unit.a0.l(z3Var.q()) == 0 ? f36306a : z3Var.q();
        androidx.compose.ui.text.font.v0 v0VarT = z3Var.t();
        if (v0VarT == null) {
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            v0VarT = androidx.compose.ui.text.font.v0.f36570p;
        }
        androidx.compose.ui.text.font.v0 v0Var = v0VarT;
        androidx.compose.ui.text.font.q0 q0VarR = z3Var.r();
        if (q0VarR != null) {
            iJ = q0VarR.j();
        } else {
            androidx.compose.ui.text.font.q0.f36507b.getClass();
            iJ = androidx.compose.ui.text.font.q0.f36508c;
        }
        androidx.compose.ui.text.font.q0 q0VarC = androidx.compose.ui.text.font.q0.c(iJ);
        androidx.compose.ui.text.font.r0 r0VarS = z3Var.s();
        if (r0VarS != null) {
            iN = r0VarS.n();
        } else {
            androidx.compose.ui.text.font.r0.f36516b.getClass();
            iN = androidx.compose.ui.text.font.r0.f36520f;
        }
        androidx.compose.ui.text.font.r0 r0VarE = androidx.compose.ui.text.font.r0.e(iN);
        androidx.compose.ui.text.font.y yVarO = z3Var.o();
        if (yVarO == null) {
            androidx.compose.ui.text.font.y.f36592b.getClass();
            yVarO = androidx.compose.ui.text.font.y.f36594d;
        }
        androidx.compose.ui.text.font.y yVar = yVarO;
        String strP = z3Var.p();
        if (strP == null) {
            strP = "";
        }
        String str = strP;
        long jU = (z3Var.u() & 1095216660480L) == 0 ? f36307b : z3Var.u();
        androidx.compose.ui.text.style.a aVarK = z3Var.k();
        if (aVarK != null) {
            fL = aVarK.l();
        } else {
            androidx.compose.ui.text.style.a.f36984b.getClass();
            fL = androidx.compose.ui.text.style.a.f36987e;
        }
        if (Float.isNaN(fL)) {
            androidx.compose.ui.text.style.a.f36984b.getClass();
            fL = androidx.compose.ui.text.style.a.f36987e;
        }
        androidx.compose.ui.text.style.a aVarE = androidx.compose.ui.text.style.a.e(fL);
        androidx.compose.ui.text.style.u uVarA = z3Var.A();
        if (uVarA == null) {
            androidx.compose.ui.text.style.u.f37076c.getClass();
            uVarA = androidx.compose.ui.text.style.u.f37078e;
        }
        androidx.compose.ui.text.style.u uVar = uVarA;
        a1.e eVarV = z3Var.v();
        if (eVarV == null) {
            eVarV = a1.e.f39c.a();
        }
        a1.e eVar = eVarV;
        long j10 = z3Var.j();
        if (j10 == 16) {
            j10 = f36308c;
        }
        long j11 = j10;
        androidx.compose.ui.text.style.n nVarY = z3Var.y();
        if (nVarY == null) {
            androidx.compose.ui.text.style.n.f37056b.getClass();
            nVarY = androidx.compose.ui.text.style.n.f37058d;
        }
        androidx.compose.ui.text.style.n nVar = nVarY;
        h5 h5VarX = z3Var.x();
        if (h5VarX == null) {
            h5.f32536d.getClass();
            h5VarX = h5.a();
        }
        h5 h5Var = h5VarX;
        z0 z0VarW = z3Var.w();
        androidx.compose.ui.graphics.drawscope.i iVarN = z3Var.n();
        if (iVarN == null) {
            iVarN = androidx.compose.ui.graphics.drawscope.m.f32414b;
        }
        return new z3(tVarB, jQ, v0Var, q0VarC, r0VarE, yVar, str, jU, aVarE, uVar, eVar, j11, nVar, h5Var, z0VarW, iVarN, (DefaultConstructorMarker) null);
    }

    private static final androidx.compose.ui.text.style.t k() {
        return f36310e;
    }
}