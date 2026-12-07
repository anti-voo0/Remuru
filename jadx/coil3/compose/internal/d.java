package coil3.compose.internal;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.layout.a0;
import androidx.compose.ui.layout.b0;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.h3;
import androidx.compose.ui.layout.i3;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.t;
import coil3.compose.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import o0.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ContentPainterModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J#\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010!\u001a\u00020\u001f*\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J#\u0010#\u001a\u00020\u001f*\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010\"J#\u0010%\u001a\u00020\u001f*\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010\"J#\u0010&\u001a\u00020\u001f*\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010\"J\u0013\u0010)\u001a\u00020(*\u00020'H\u0016¢\u0006\u0004\b)\u0010*R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcoil3/compose/internal/d;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "<init>", "(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V", "Lo0/n;", "dstSize", "hc", "(J)J", "Landroidx/compose/ui/unit/c;", "constraints", "mc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "b0", "width", "q0", "j0", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Landroidx/compose/ui/graphics/painter/e;", "kc", "()Landroidx/compose/ui/graphics/painter/e;", "pc", "(Landroidx/compose/ui/graphics/painter/e;)V", "q", "Landroidx/compose/ui/e;", "ic", "()Landroidx/compose/ui/e;", "nc", "(Landroidx/compose/ui/e;)V", "r", "Landroidx/compose/ui/layout/n;", "jc", "()Landroidx/compose/ui/layout/n;", "oc", "(Landroidx/compose/ui/layout/n;)V", "s", "F", "getAlpha", "()F", "setAlpha", "(F)V", "t", "Landroidx/compose/ui/graphics/i2;", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "", "Ib", "()Z", "shouldAutoInvalidate", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nContentPainterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentPainterModifier.kt\ncoil3/compose/internal/ContentPainterNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 utils.kt\ncoil3/compose/internal/UtilsKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,252:1\n198#2:253\n198#2:254\n198#2:255\n198#2:256\n205#2:257\n205#2:260\n209#3:258\n209#3:259\n66#4,5:261\n66#4,5:266\n57#5,4:271\n128#6,7:275\n*S KotlinDebug\n*F\n+ 1 ContentPainterModifier.kt\ncoil3/compose/internal/ContentPainterNode\n*L\n108#1:253\n121#1:254\n134#1:255\n147#1:256\n162#1:257\n190#1:260\n167#1:258\n168#1:259\n214#1:261,5\n226#1:266,5\n235#1:271,4\n242#1:275,7\n*E\n"})
public final class d extends g0.d implements t, androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f68808u = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @l
    private androidx.compose.ui.graphics.painter.e f68809p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @l
    private androidx.compose.ui.e f68810q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @l
    private n f68811r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f68812s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @m
    private i2 f68813t;

    public d(@l androidx.compose.ui.graphics.painter.e eVar, @l androidx.compose.ui.e eVar2, @l n nVar, float f10, @m i2 i2Var) {
        this.f68809p = eVar;
        this.f68810q = eVar2;
        this.f68811r = nVar;
        this.f68812s = f10;
        this.f68813t = i2Var;
    }

    private final long hc(long j10) {
        if (o0.n.v(j10)) {
            o0.n.f114514b.getClass();
            return o0.n.f114515c;
        }
        long jI = this.f68809p.i();
        if (jI == o0.d.f114479d) {
            return j10;
        }
        float fT = o0.n.t(jI);
        if (Float.isInfinite(fT) || Float.isNaN(fT)) {
            fT = o0.n.t(j10);
        }
        float fM = o0.n.m(jI);
        if (Float.isInfinite(fM) || Float.isNaN(fM)) {
            fM = o0.n.m(j10);
        }
        long jA = o.a(fT, fM);
        long jA2 = this.f68811r.a(jA, j10);
        float fM2 = h3.m(jA2);
        if (Float.isInfinite(fM2) || Float.isNaN(fM2)) {
            return j10;
        }
        float fO = h3.o(jA2);
        return (Float.isInfinite(fO) || Float.isNaN(fO)) ? j10 : i3.i(jA, jA2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lc(t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final long mc(long j10) {
        float fR;
        int iQ;
        float fE;
        boolean zN = androidx.compose.ui.unit.c.n(j10);
        boolean zL = androidx.compose.ui.unit.c.l(j10);
        if (zN && zL) {
            return j10;
        }
        androidx.compose.ui.graphics.painter.e eVar = this.f68809p;
        boolean z10 = androidx.compose.ui.unit.c.j(j10) && androidx.compose.ui.unit.c.i(j10);
        long jI = eVar.i();
        if (jI == o0.d.f114479d) {
            return z10 ? ((eVar instanceof coil3.compose.g) && ((g.c) ((coil3.compose.g) eVar).E().getValue()).a() == null) ? j10 : androidx.compose.ui.unit.c.d(j10, androidx.compose.ui.unit.c.p(j10), 0, androidx.compose.ui.unit.c.o(j10), 0, 10, null) : j10;
        }
        if (z10 && (zN || zL)) {
            fR = androidx.compose.ui.unit.c.p(j10);
            iQ = androidx.compose.ui.unit.c.o(j10);
        } else {
            float fT = o0.n.t(jI);
            float fM = o0.n.m(jI);
            fR = (Float.isInfinite(fT) || Float.isNaN(fT)) ? androidx.compose.ui.unit.c.r(j10) : i.f(j10, fT);
            if (!Float.isInfinite(fM) && !Float.isNaN(fM)) {
                fE = i.e(j10, fM);
                long jHc = hc(o.a(fR, fE));
                return androidx.compose.ui.unit.c.d(j10, androidx.compose.ui.unit.d.i(j10, MathKt.L0(o0.n.t(jHc))), 0, androidx.compose.ui.unit.d.h(j10, MathKt.L0(o0.n.m(jHc))), 0, 10, null);
            }
            iQ = androidx.compose.ui.unit.c.q(j10);
        }
        fE = iQ;
        long jHc2 = hc(o.a(fR, fE));
        return androidx.compose.ui.unit.c.d(j10, androidx.compose.ui.unit.d.i(j10, MathKt.L0(o0.n.t(jHc2))), 0, androidx.compose.ui.unit.d.h(j10, MathKt.L0(o0.n.m(jHc2))), 0, 10, null);
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@l androidx.compose.ui.graphics.drawscope.c cVar) throws Throwable {
        androidx.compose.ui.graphics.drawscope.c cVar2;
        long jHc = hc(cVar.e());
        long jA = this.f68810q.a(i.r(jHc), i.r(cVar.e()), cVar.getLayoutDirection());
        float f10 = (int) (jA >> 32);
        float f11 = (int) (jA & 4294967295L);
        cVar.j5().j().c(f10, f11);
        try {
            cVar2 = cVar;
            try {
                this.f68809p.g(cVar2, jHc, this.f68812s, this.f68813t);
                cVar2.j5().j().c(-f10, -f11);
                cVar2.d6();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                cVar2.j5().j().c(-f10, -f11);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            cVar2 = cVar;
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@l b0 b0Var, @l a0 a0Var, int i10) {
        if (this.f68809p.i() == o0.d.f114479d) {
            return a0Var.U0(i10);
        }
        long jMc = mc(androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        return Math.max(androidx.compose.ui.unit.c.r(jMc), a0Var.U0(i10));
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@l b0 b0Var, @l a0 a0Var, int i10) {
        if (this.f68809p.i() == o0.d.f114479d) {
            return a0Var.Y0(i10);
        }
        long jMc = mc(androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        return Math.max(androidx.compose.ui.unit.c.r(jMc), a0Var.Y0(i10));
    }

    @m
    public final i2 g() {
        return this.f68813t;
    }

    public final float getAlpha() {
        return this.f68812s;
    }

    @Override // androidx.compose.ui.node.g0
    @l
    public g1 i(@l h1 h1Var, @l e1 e1Var, long j10) {
        final t2 t2VarZ0 = e1Var.Z0(mc(j10));
        return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: coil3.compose.internal.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d.lc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @l
    public final androidx.compose.ui.e ic() {
        return this.f68810q;
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@l b0 b0Var, @l a0 a0Var, int i10) {
        if (this.f68809p.i() == o0.d.f114479d) {
            return a0Var.r0(i10);
        }
        long jMc = mc(androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        return Math.max(androidx.compose.ui.unit.c.q(jMc), a0Var.r0(i10));
    }

    @l
    public final n jc() {
        return this.f68811r;
    }

    public final void k(@m i2 i2Var) {
        this.f68813t = i2Var;
    }

    @l
    public final androidx.compose.ui.graphics.painter.e kc() {
        return this.f68809p;
    }

    public final void nc(@l androidx.compose.ui.e eVar) {
        this.f68810q = eVar;
    }

    public final void oc(@l n nVar) {
        this.f68811r = nVar;
    }

    public final void pc(@l androidx.compose.ui.graphics.painter.e eVar) {
        this.f68809p = eVar;
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@l b0 b0Var, @l a0 a0Var, int i10) {
        if (this.f68809p.i() == o0.d.f114479d) {
            return a0Var.K0(i10);
        }
        long jMc = mc(androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        return Math.max(androidx.compose.ui.unit.c.q(jMc), a0Var.K0(i10));
    }

    public final void setAlpha(float f10) {
        this.f68812s = f10;
    }
}