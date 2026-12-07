package androidx.compose.animation;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.o4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimateBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BW\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\"\u001a\u00020\u0011*\u00020\u001f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\u00020'*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020\u0017*\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108RR\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000e0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010@R\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010T\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\u0019R$\u0010\\\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010c¨\u0006e"}, d2 = {"Landroidx/compose/animation/w;", "Landroidx/compose/ui/layout/f;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/layout/b1;", "lookaheadScope", "Landroidx/compose/animation/y;", "boundsTransform", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "animatedSize", "Landroidx/compose/ui/unit/c;", "constraints", "onChooseMeasureConstraints", "", "animateMotionFrameOfReference", "<init>", "(Landroidx/compose/ui/layout/b1;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function2;Z)V", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "", "vc", "(Landroidx/compose/ui/text/font/y$b;)V", "lookaheadSize", "T8", "(J)Z", "Pb", "()V", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/j0;", "lookaheadCoordinates", "ub", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Z", "Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/layout/g1;", "b3", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Landroidx/compose/ui/layout/b1;", "mc", "()Landroidx/compose/ui/layout/b1;", "tc", "(Landroidx/compose/ui/layout/b1;)V", "q", "Landroidx/compose/animation/y;", "ic", "()Landroidx/compose/animation/y;", "pc", "(Landroidx/compose/animation/y;)V", "r", "Lkotlin/jvm/functions/Function2;", "nc", "()Lkotlin/jvm/functions/Function2;", "uc", "(Lkotlin/jvm/functions/Function2;)V", "s", "Z", "hc", "()Z", "oc", "(Z)V", "t", "directManipulationParentsDirty", "Landroidx/compose/animation/z;", "u", "Landroidx/compose/animation/z;", "boundsAnimation", "Landroidx/compose/ui/text/o4;", "v", "Landroidx/compose/ui/text/o4;", "textMeasurer", "w", "Landroidx/compose/ui/text/font/y$b;", "lc", "()Landroidx/compose/ui/text/font/y$b;", "sc", "currentResolver", "Landroidx/compose/ui/unit/e;", "x", "Landroidx/compose/ui/unit/e;", "jc", "()Landroidx/compose/ui/unit/e;", "qc", "(Landroidx/compose/ui/unit/e;)V", "currentDensity", "Landroidx/compose/ui/unit/x;", "y", "Landroidx/compose/ui/unit/x;", "kc", "()Landroidx/compose/ui/unit/x;", "rc", "(Landroidx/compose/ui/unit/x;)V", "currentLayoutDirection", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,555:1\n141#2:556\n61#3:557\n54#3:558\n63#3:560\n59#3:561\n85#4:559\n90#4:562\n127#5:563\n127#5:564\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode\n*L\n277#1:556\n293#1:557\n293#1:558\n293#1:560\n293#1:561\n293#1:559\n293#1:562\n344#1:563\n358#1:564\n*E\n"})
public final class w extends g0.d implements androidx.compose.ui.layout.f, androidx.compose.ui.node.h, androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f7641z = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.layout.b1 f7642p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private y f7643q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> f7644r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f7645s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f7646t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final z f7647u = new z();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private o4 f7648v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private y.b f7649w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f7650x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.x f7651y;

    /* JADX INFO: compiled from: AnimateBoundsModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode$approachMeasure$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,555:1\n1#2:556\n71#3:557\n65#3:558\n73#3:561\n69#3:562\n60#4:559\n70#4:563\n22#5:560\n26#5:564\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode$approachMeasure$1\n*L\n313#1:557\n313#1:558\n313#1:561\n313#1:562\n313#1:559\n313#1:563\n313#1:560\n314#1:564\n*E\n"})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7653c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7653c = t2Var;
        }

        public final void d(t2.a aVar) {
            o0.g gVarD;
            long jE;
            long jV;
            o0.j jVarH = w.this.f7647u.h();
            androidx.compose.ui.layout.b1 b1VarMc = w.this.mc();
            w wVar = w.this;
            androidx.compose.ui.layout.j0 j0VarX = aVar.X();
            if (j0VarX != null) {
                androidx.compose.ui.layout.j0 j0VarT = b1VarMc.T(aVar);
                o0.g.f114490b.getClass();
                gVarD = o0.g.d(j0VarT.S(j0VarX, o0.g.f114491c, wVar.hc()));
            } else {
                gVarD = null;
            }
            if (jVarH != null) {
                w.this.f7647u.m(jVarH.E(), jVarH.z());
                jE = jVarH.E();
            } else {
                o0.j jVarC = w.this.f7647u.c();
                if (jVarC != null) {
                    jE = jVarC.E();
                } else {
                    o0.g.f114490b.getClass();
                    jE = o0.g.f114491c;
                }
            }
            if (gVarD != null) {
                jV = o0.g.v(jE, gVarD.B());
            } else {
                o0.g.f114490b.getClass();
                jV = o0.g.f114491c;
            }
            t2.a.P(aVar, this.f7653c, Math.round(Float.intBitsToFloat((int) (jV >> 32))), Math.round(Float.intBitsToFloat((int) (jV & 4294967295L))), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public w(@qd.l androidx.compose.ui.layout.b1 b1Var, @qd.l y yVar, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> function2, boolean z10) {
        this.f7642p = b1Var;
        this.f7643q = yVar;
        this.f7644r = function2;
        this.f7645s = z10;
    }

    private final void vc(y.b bVar) {
        if (this.f7648v == null || !Intrinsics.g(this.f7649w, bVar)) {
            androidx.compose.ui.unit.e eVar = this.f7650x;
            Intrinsics.m(eVar);
            androidx.compose.ui.unit.x xVar = this.f7651y;
            Intrinsics.m(xVar);
            this.f7648v = new o4(bVar, eVar, xVar, 0, 8, null);
            this.f7649w = bVar;
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f7646t = true;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
    }

    @Override // androidx.compose.ui.layout.f
    public boolean T8(long j10) {
        this.f7647u.p(androidx.compose.ui.unit.w.h(j10));
        return !this.f7647u.i();
    }

    @Override // androidx.compose.ui.layout.f
    @qd.l
    public androidx.compose.ui.layout.g1 b3(@qd.l androidx.compose.ui.layout.h hVar, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        long jH = this.f7647u.d() == o0.d.f114479d ? androidx.compose.ui.unit.w.h(hVar.i3()) : this.f7647u.d();
        o0.j jVarH = this.f7647u.h();
        if (jVarH != null) {
            jH = jVarH.z();
        }
        long jD = androidx.compose.ui.unit.w.d(jH);
        long jX = this.f7644r.invoke(androidx.compose.ui.unit.v.b(jD), androidx.compose.ui.unit.c.a(j10)).x();
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(jX);
        long jF = androidx.compose.ui.unit.d.f(jX, jD);
        return androidx.compose.ui.layout.h1.h8(hVar, (int) (jF >> 32), (int) (jF & 4294967295L), null, new a(t2VarZ0), 4, null);
    }

    public final boolean hc() {
        return this.f7645s;
    }

    @qd.l
    public final y ic() {
        return this.f7643q;
    }

    @qd.m
    public final androidx.compose.ui.unit.e jc() {
        return this.f7650x;
    }

    @qd.m
    public final androidx.compose.ui.unit.x kc() {
        return this.f7651y;
    }

    @qd.m
    public final y.b lc() {
        return this.f7649w;
    }

    @qd.l
    public final androidx.compose.ui.layout.b1 mc() {
        return this.f7642p;
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> nc() {
        return this.f7644r;
    }

    public final void oc(boolean z10) {
        this.f7645s = z10;
    }

    public final void pc(@qd.l y yVar) {
        this.f7643q = yVar;
    }

    public final void qc(@qd.m androidx.compose.ui.unit.e eVar) {
        this.f7650x = eVar;
    }

    public final void rc(@qd.m androidx.compose.ui.unit.x xVar) {
        this.f7651y = xVar;
    }

    public final void sc(@qd.m y.b bVar) {
        this.f7649w = bVar;
    }

    public final void tc(@qd.l androidx.compose.ui.layout.b1 b1Var) {
        this.f7642p = b1Var;
    }

    @Override // androidx.compose.ui.layout.f
    public boolean ub(@qd.l t2.a aVar, @qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f7647u.o(this.f7642p, aVar, Bb(), this.f7646t, this.f7645s, this.f7643q);
        this.f7646t = this.f7645s;
        return !this.f7647u.i();
    }

    public final void uc(@qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> function2) {
        this.f7644r = function2;
    }
}