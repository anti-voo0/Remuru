package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J#\u0010\u001c\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J#\u0010\u001d\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0018\u00106\u001a\u00020\u000f*\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Landroidx/compose/foundation/layout/w9;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/unit/i;", "minWidth", "minHeight", "maxWidth", "maxHeight", "", "enforceIncoming", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "width", "q0", "b0", "j0", "p", "F", "lc", "()F", "sc", "(F)V", "q", "kc", "rc", "r", "jc", "qc", "s", "ic", "pc", "t", "Z", "hc", "()Z", "oc", "(Z)V", "Landroidx/compose/ui/unit/e;", "mc", "(Landroidx/compose/ui/unit/e;)J", "targetConstraints", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n102#2:1135\n102#2:1137\n102#2:1139\n102#2:1150\n102#2:1161\n102#2:1163\n102#2:1165\n102#2:1167\n105#3:1136\n105#3:1138\n101#3,10:1140\n101#3,10:1151\n110#3:1162\n105#3:1164\n110#3:1166\n105#3:1168\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeNode\n*L\n789#1:1135\n795#1:1137\n801#1:1139\n809#1:1150\n834#1:1161\n840#1:1163\n846#1:1165\n852#1:1167\n790#1:1136\n796#1:1138\n802#1:1140,10\n810#1:1151,10\n837#1:1162\n843#1:1164\n849#1:1166\n855#1:1168\n*E\n"})
final class w9 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f10639p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f10640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f10641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f10642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f10643t;

    public /* synthetic */ w9(float f10, float f11, float f12, float f13, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long mc(androidx.compose.ui.unit.e eVar) {
        int iF8;
        int iF82;
        int iF83;
        int i10 = 0;
        if (Float.isNaN(this.f10641r)) {
            iF8 = Integer.MAX_VALUE;
        } else {
            iF8 = eVar.f8(this.f10641r);
            if (iF8 < 0) {
                iF8 = 0;
            }
        }
        if (Float.isNaN(this.f10642s)) {
            iF82 = Integer.MAX_VALUE;
        } else {
            iF82 = eVar.f8(this.f10642s);
            if (iF82 < 0) {
                iF82 = 0;
            }
        }
        if (Float.isNaN(this.f10639p)) {
            iF83 = 0;
        } else {
            iF83 = eVar.f8(this.f10639p);
            if (iF83 < 0) {
                iF83 = 0;
            }
            if (iF83 > iF8) {
                iF83 = iF8;
            }
            if (iF83 == Integer.MAX_VALUE) {
            }
        }
        if (!Float.isNaN(this.f10640q)) {
            int iF84 = eVar.f8(this.f10640q);
            if (iF84 < 0) {
                iF84 = 0;
            }
            if (iF84 > iF82) {
                iF84 = iF82;
            }
            if (iF84 != Integer.MAX_VALUE) {
                i10 = iF84;
            }
        }
        return androidx.compose.ui.unit.d.a(iF83, iF8, i10, iF82);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        long jMc = mc(b0Var);
        if (androidx.compose.ui.unit.c.n(jMc)) {
            return androidx.compose.ui.unit.c.p(jMc);
        }
        if (!this.f10643t) {
            i10 = androidx.compose.ui.unit.d.h(jMc, i10);
        }
        return androidx.compose.ui.unit.d.i(jMc, a0Var.U0(i10));
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        long jMc = mc(b0Var);
        if (androidx.compose.ui.unit.c.n(jMc)) {
            return androidx.compose.ui.unit.c.p(jMc);
        }
        if (!this.f10643t) {
            i10 = androidx.compose.ui.unit.d.h(jMc, i10);
        }
        return androidx.compose.ui.unit.d.i(jMc, a0Var.Y0(i10));
    }

    public final boolean hc() {
        return this.f10643t;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        int iR;
        int iP;
        int iQ;
        int iO;
        long jA;
        long jMc = mc(h1Var);
        if (this.f10643t) {
            jA = androidx.compose.ui.unit.d.g(j10, jMc);
        } else {
            if (Float.isNaN(this.f10639p)) {
                iR = androidx.compose.ui.unit.c.r(j10);
                int iP2 = androidx.compose.ui.unit.c.p(jMc);
                if (iR > iP2) {
                    iR = iP2;
                }
            } else {
                iR = androidx.compose.ui.unit.c.r(jMc);
            }
            if (Float.isNaN(this.f10641r)) {
                iP = androidx.compose.ui.unit.c.p(j10);
                int iR2 = androidx.compose.ui.unit.c.r(jMc);
                if (iP < iR2) {
                    iP = iR2;
                }
            } else {
                iP = androidx.compose.ui.unit.c.p(jMc);
            }
            if (Float.isNaN(this.f10640q)) {
                iQ = androidx.compose.ui.unit.c.q(j10);
                int iO2 = androidx.compose.ui.unit.c.o(jMc);
                if (iQ > iO2) {
                    iQ = iO2;
                }
            } else {
                iQ = androidx.compose.ui.unit.c.q(jMc);
            }
            if (Float.isNaN(this.f10642s)) {
                iO = androidx.compose.ui.unit.c.o(j10);
                int iQ2 = androidx.compose.ui.unit.c.q(jMc);
                if (iO < iQ2) {
                    iO = iQ2;
                }
            } else {
                iO = androidx.compose.ui.unit.c.o(jMc);
            }
            jA = androidx.compose.ui.unit.d.a(iR, iP, iQ, iO);
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(jA);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.v9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w9.nc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final float ic() {
        return this.f10642s;
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        long jMc = mc(b0Var);
        if (androidx.compose.ui.unit.c.l(jMc)) {
            return androidx.compose.ui.unit.c.o(jMc);
        }
        if (!this.f10643t) {
            i10 = androidx.compose.ui.unit.d.i(jMc, i10);
        }
        return androidx.compose.ui.unit.d.h(jMc, a0Var.r0(i10));
    }

    public final float jc() {
        return this.f10641r;
    }

    public final float kc() {
        return this.f10640q;
    }

    public final float lc() {
        return this.f10639p;
    }

    public final void oc(boolean z10) {
        this.f10643t = z10;
    }

    public final void pc(float f10) {
        this.f10642s = f10;
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        long jMc = mc(b0Var);
        if (androidx.compose.ui.unit.c.l(jMc)) {
            return androidx.compose.ui.unit.c.o(jMc);
        }
        if (!this.f10643t) {
            i10 = androidx.compose.ui.unit.d.i(jMc, i10);
        }
        return androidx.compose.ui.unit.d.h(jMc, a0Var.K0(i10));
    }

    public final void qc(float f10) {
        this.f10641r = f10;
    }

    public final void rc(float f10) {
        this.f10640q = f10;
    }

    public final void sc(float f10) {
        this.f10639p = f10;
    }

    private w9(float f10, float f11, float f12, float f13, boolean z10) {
        this.f10639p = f10;
        this.f10640q = f11;
        this.f10641r = f12;
        this.f10642s = f13;
        this.f10643t = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w9(float f10, float f11, float f12, float f13, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f12 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 8) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f13 = androidx.compose.ui.unit.i.f37238e;
        }
        float f14 = f12;
        float f15 = f10;
        this(f15, f11, f14, f13, z10);
    }
}