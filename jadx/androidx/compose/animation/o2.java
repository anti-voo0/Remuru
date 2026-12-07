package androidx.compose.animation;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.t5;
import androidx.compose.ui.layout.h3;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SkipToLookaheadSizeNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J#\u0010\u001a\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J#\u0010\u001b\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0017R/\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Landroidx/compose/animation/o2;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/animation/q1;", "scaleToBounds", "Lkotlin/Function0;", "", "isEnabled", "<init>", "(Landroidx/compose/animation/q1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "b0", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "Y", "width", "j0", "q0", "<set-?>", "p", "Landroidx/compose/runtime/e5;", "hc", "()Landroidx/compose/animation/q1;", "kc", "(Landroidx/compose/animation/q1;)V", "q", "ic", "()Lkotlin/jvm/functions/Function0;", "jc", "(Lkotlin/jvm/functions/Function0;)V", "r", "Landroidx/compose/ui/unit/c;", "lookaheadConstraints", "Landroidx/compose/ui/unit/v;", "s", "J", "lookaheadSize", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSkipToLookaheadSizeNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkipToLookaheadSizeNode.kt\nandroidx/compose/animation/SkipToLookaheadSizeNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,199:1\n85#2:200\n117#2,2:201\n85#2:203\n117#2,2:204\n1#3:206\n30#4:207\n80#5:208\n85#5:210\n90#5:212\n85#5:214\n85#5:216\n90#5:218\n90#5:220\n54#6:209\n59#6:211\n54#6:213\n54#6:215\n59#6:217\n59#6:219\n*S KotlinDebug\n*F\n+ 1 SkipToLookaheadSizeNode.kt\nandroidx/compose/animation/SkipToLookaheadSizeNode\n*L\n46#1:200\n46#1:201,2\n47#1:203\n47#1:204,2\n65#1:207\n65#1:208\n71#1:210\n71#1:212\n111#1:214\n124#1:216\n137#1:218\n150#1:220\n71#1:209\n71#1:211\n111#1:213\n124#1:215\n137#1:217\n150#1:219\n*E\n"})
public final class o2 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f7446t = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final e5 f7447p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final e5 f7448q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.c f7449r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f7450s = s.e();

    /* JADX INFO: compiled from: SkipToLookaheadSizeNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7451b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7451b = t2Var;
        }

        public final void d(t2.a aVar) {
            t2.a.P(aVar, this.f7451b, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SkipToLookaheadSizeNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSkipToLookaheadSizeNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkipToLookaheadSizeNode.kt\nandroidx/compose/animation/SkipToLookaheadSizeNode$measure$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactorKt\n+ 5 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactor\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n*L\n1#1,199:1\n54#2:200\n59#2:202\n54#2:208\n59#2:213\n85#3:201\n90#3:203\n53#3,3:205\n85#3:209\n60#3:211\n90#3:214\n70#3:216\n80#3:219\n31#4:204\n41#5:210\n46#5:215\n22#6:212\n22#6:217\n30#7:218\n61#8,3:220\n*S KotlinDebug\n*F\n+ 1 SkipToLookaheadSizeNode.kt\nandroidx/compose/animation/SkipToLookaheadSizeNode$measure$2\n*L\n78#1:200\n78#1:202\n89#1:208\n90#1:213\n78#1:201\n78#1:203\n79#1:205,3\n89#1:209\n89#1:211\n90#1:214\n90#1:216\n88#1:219\n79#1:204\n89#1:210\n90#1:215\n89#1:212\n90#1:217\n88#1:218\n86#1:220,3\n*E\n"})
    static final class b extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f7454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.h1 f7455e;

        /* JADX INFO: compiled from: SkipToLookaheadSizeNode.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nSkipToLookaheadSizeNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkipToLookaheadSizeNode.kt\nandroidx/compose/animation/SkipToLookaheadSizeNode$measure$2$1\n+ 2 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactor\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,199:1\n41#2:200\n46#2:203\n60#3:201\n70#3:204\n22#4:202\n22#4:205\n*S KotlinDebug\n*F\n+ 1 SkipToLookaheadSizeNode.kt\nandroidx/compose/animation/SkipToLookaheadSizeNode$measure$2$1\n*L\n96#1:200\n97#1:203\n96#1:201\n97#1:204\n96#1:202\n97#1:205\n*E\n"})
        static final class a extends Lambda implements Function1<j3, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f7456b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j10) {
                super(1);
                this.f7456b = j10;
            }

            public final void d(j3 j3Var) {
                j3Var.A(Float.intBitsToFloat((int) (this.f7456b >> 32)));
                j3Var.D(Float.intBitsToFloat((int) (this.f7456b & 4294967295L)));
                j3Var.D2(t5.a(0.0f, 0.0f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
                d(j3Var);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.layout.t2 t2Var, long j10, androidx.compose.ui.layout.h1 h1Var) {
            super(1);
            this.f7453c = t2Var;
            this.f7454d = j10;
            this.f7455e = h1Var;
        }

        public final void d(t2.a aVar) {
            long jFloatToRawIntBits;
            q1 q1VarHc = o2.this.hc();
            if (q1VarHc == null) {
                t2.a.P(aVar, this.f7453c, 0, 0, 0.0f, 4, null);
                return;
            }
            androidx.compose.ui.layout.n nVarB = q1VarHc.b();
            if (((int) (o2.this.f7450s >> 32)) == 0 || ((int) (o2.this.f7450s & 4294967295L)) == 0) {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
                h3.e(jFloatToRawIntBits);
            } else {
                jFloatToRawIntBits = nVarB.a(androidx.compose.ui.unit.w.h(o2.this.f7450s), androidx.compose.ui.unit.w.h(this.f7454d));
            }
            long jA = q1VarHc.a().a((((long) MathKt.L0(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) * ((int) (o2.this.f7450s >> 32)))) << 32) | (((long) MathKt.L0(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) * ((int) (o2.this.f7450s & 4294967295L)))) & 4294967295L), this.f7454d, this.f7455e.getLayoutDirection());
            t2.a.F0(aVar, this.f7453c, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f, new a(jFloatToRawIntBits), 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public o2(@qd.m q1 q1Var, @qd.l Function0<Boolean> function0) {
        this.f7447p = y8.g(q1Var, null, 2, null);
        this.f7448q = y8.g(function0, null, 2, null);
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return (b0Var.M7() || !s.f(this.f7450s)) ? a0Var.U0(i10) : (int) (this.f7450s >> 32);
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return (b0Var.M7() || !s.f(this.f7450s)) ? a0Var.Y0(i10) : (int) (this.f7450s >> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final q1 hc() {
        return (q1) this.f7447p.getValue();
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.layout.t2 t2VarZ0;
        if (h1Var.M7()) {
            this.f7449r = androidx.compose.ui.unit.c.a(j10);
        }
        if (!ic().invoke().booleanValue()) {
            androidx.compose.ui.layout.t2 t2VarZ02 = e1Var.Z0(j10);
            return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ02.w1(), t2VarZ02.t1(), null, new a(t2VarZ02), 4, null);
        }
        if (h1Var.M7()) {
            t2VarZ0 = e1Var.Z0(j10);
            this.f7450s = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
        } else {
            androidx.compose.ui.unit.c cVar = this.f7449r;
            Intrinsics.m(cVar);
            t2VarZ0 = e1Var.Z0(cVar.x());
        }
        long jF = androidx.compose.ui.unit.d.f(j10, this.f7450s);
        return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jF >> 32), (int) (4294967295L & jF), null, new b(t2VarZ0, jF, h1Var), 4, null);
    }

    @qd.l
    public final Function0<Boolean> ic() {
        return (Function0) this.f7448q.getValue();
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return (b0Var.M7() || !s.f(this.f7450s)) ? a0Var.r0(i10) : (int) (this.f7450s & 4294967295L);
    }

    public final void jc(@qd.l Function0<Boolean> function0) {
        this.f7448q.setValue(function0);
    }

    public final void kc(@qd.m q1 q1Var) {
        this.f7447p.setValue(q1Var);
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return (b0Var.M7() || !s.f(this.f7450s)) ? a0Var.K0(i10) : (int) (this.f7450s & 4294967295L);
    }
}