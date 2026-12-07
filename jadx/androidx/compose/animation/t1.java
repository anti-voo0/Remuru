package androidx.compose.animation;

import androidx.compose.animation.core.l5;
import androidx.compose.animation.g2;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.o4;
import androidx.compose.ui.unit.c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedContentNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0017\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010#\u001a\u00020\u000f*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010\u00152\u0006\u0010)\u001a\u00020\u0015H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010\u0011J\u000f\u0010-\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010\u0011J\u000f\u0010.\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010\u0011J#\u00103\u001a\u00020\u001a*\u00020\u00192\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J+\u00107\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00106\u001a\u0002052\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u00020\u001a*\u00020>2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b?\u0010@J\u0013\u0010A\u001a\u00020\u000f*\u00020\u001dH\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000fH\u0016¢\u0006\u0004\bC\u0010\u0011R\u0018\u0010F\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR*\u0010P\u001a\u00020\b2\u0006\u0010J\u001a\u00020\b8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u000bR(\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010J\u001a\u0004\u0018\u00010\u001e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010Z\u001a\u00020U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010o\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010\u000eR\u0014\u0010q\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u000eR\u0014\u0010u\u001a\u00020r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0016\u0010|\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{¨\u0006}"}, d2 = {"Landroidx/compose/animation/t1;", "Landroidx/compose/ui/layout/f;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/modifier/j;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/animation/x;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/animation/x1;", "state", "<init>", "(Landroidx/compose/animation/x1;)V", "Landroidx/compose/ui/layout/j0;", "zc", "()Landroidx/compose/ui/layout/j0;", "", "Cc", "()V", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/t2;", "placeable", "Lo0/j;", "currentBounds", "pc", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Lo0/j;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/g1;", "oc", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/graphics/drawscope/c;", "Landroidx/compose/ui/graphics/layer/c;", "layer", "bounds", "Landroidx/compose/animation/e1;", "visualDebugConfig", "tc", "(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/layer/c;Lo0/j;Landroidx/compose/animation/e1;)V", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Dc", "(Landroidx/compose/ui/text/font/y$b;)V", "targetBoundsBeforeDisposed", "F2", "(Lo0/j;)Lo0/j;", "Pb", "Qb", "Rb", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/animation/x2;", "targetData", "qc", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/x2;Lo0/j;)V", "Landroidx/compose/ui/unit/v;", "lookaheadSize", "", "T8", "(J)Z", "Landroidx/compose/ui/layout/h;", "b3", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "X7", "p", "Lo0/j;", "boundsBeforeDetached", "q", "Z", "isPlaced", "value", "r", "Landroidx/compose/animation/x1;", "yc", "()Landroidx/compose/animation/x1;", "Bc", "sharedElementEntry", "s", "Landroidx/compose/ui/graphics/layer/c;", "Ac", "(Landroidx/compose/ui/graphics/layer/c;)V", "Landroidx/compose/ui/modifier/i;", "t", "Landroidx/compose/ui/modifier/i;", "V1", "()Landroidx/compose/ui/modifier/i;", "providedValues", "Landroidx/compose/ui/text/o4;", "u", "Landroidx/compose/ui/text/o4;", "textMeasurer", "Landroidx/compose/animation/g1;", "v", "Landroidx/compose/animation/g1;", "lookaheadAnimationVisualDebugHelper", "w", "Landroidx/compose/ui/text/font/y$b;", "currentResolver", "Landroidx/compose/ui/unit/e;", "x", "Landroidx/compose/ui/unit/e;", "currentDensity", "Landroidx/compose/ui/unit/x;", "y", "Landroidx/compose/ui/unit/x;", "currentLayoutDirection", "uc", "approachCoordinates", "wc", "rootCoords", "Landroidx/compose/animation/t;", "vc", "()Landroidx/compose/animation/t;", "boundsAnimation", "Landroidx/compose/animation/w1;", "xc", "()Landroidx/compose/animation/w1;", "sharedElement", "ga", "()Lo0/j;", "lastBoundsInSharedTransitionScope", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSharedContentNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 4 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,565:1\n1#2:566\n61#3,3:567\n33#4,4:570\n33#4,4:598\n33#4,4:602\n33#4,4:606\n71#5:574\n65#5:575\n73#5:578\n69#5:579\n60#6:576\n70#6:580\n80#6:583\n80#6:585\n85#6:588\n90#6:591\n85#6:594\n90#6:597\n22#7:577\n26#7:581\n30#8:582\n30#8:584\n61#9:586\n54#9:587\n63#9:589\n59#9:590\n61#9:592\n54#9:593\n63#9:595\n59#9:596\n127#10:610\n*S KotlinDebug\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n*L\n249#1:567,3\n338#1:570,4\n421#1:598,4\n433#1:602,4\n474#1:606,4\n348#1:574\n348#1:575\n348#1:578\n348#1:579\n348#1:576\n348#1:580\n358#1:583\n361#1:585\n353#1:588\n353#1:591\n413#1:594\n413#1:597\n348#1:577\n349#1:581\n358#1:582\n361#1:584\n353#1:586\n353#1:587\n353#1:589\n353#1:590\n413#1:592\n413#1:593\n413#1:595\n413#1:596\n494#1:610\n*E\n"})
public final class t1 extends g0.d implements androidx.compose.ui.layout.f, androidx.compose.ui.node.t, androidx.compose.ui.modifier.j, androidx.compose.ui.node.s1, x, androidx.compose.ui.node.h {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f7595z = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private o0.j f7596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private x1 f7598r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f7599s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.modifier.i f7600t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private o4 f7601u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private g1 f7602v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private y.b f7603w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f7604x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.x f7605y;

    /* JADX INFO: compiled from: SharedContentNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7607c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7607c = t2Var;
        }

        public final void d(t2.a aVar) {
            t1.this.f7597q = true;
            t1.this.f7596p = null;
            g2.a aVarM = t1.kc(t1.this).m();
            if (!t1.this.yc().u()) {
                t2.a.P(aVar, this.f7607c, 0, 0, 0.0f, 4, null);
                return;
            }
            if (!aVarM.d()) {
                t2.a.P(aVar, this.f7607c, 0, 0, 0.0f, 4, null);
                return;
            }
            x2 x2VarE = aVarM.e();
            if (x2VarE == null) {
                throw new IllegalArgumentException(("Match State is configured, but target data is null. State = " + aVarM).toString());
            }
            o0.j jVarC = aVarM.c();
            if (jVarC == null) {
                throw new IllegalArgumentException(("Match State is configured, but current bounds is null. State = " + aVarM).toString());
            }
            if (t1.kc(t1.this).l().o()) {
                t1.this.qc(aVar, this.f7607c, x2VarE, jVarC);
            } else {
                t1.this.pc(aVar, this.f7607c, jVarC);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedContentNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedContentNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode$draw$2\n+ 2 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,565:1\n33#2,4:566\n*S KotlinDebug\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode$draw$2\n*L\n464#1:566,4\n*E\n"})
    static final class b extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.c f7608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0.j f7609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w1 f7610d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.graphics.drawscope.c cVar, o0.j jVar, w1 w1Var) {
            super(1);
            this.f7608b = cVar;
            this.f7609c = jVar;
            this.f7610d = w1Var;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            this.f7608b.d6();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedContentNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.c f7611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t1 f7612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e1 f7613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f7614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ x2 f7615f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ o0.j f7616g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f7617h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.ui.graphics.drawscope.c cVar, t1 t1Var, e1 e1Var, float f10, x2 x2Var, o0.j jVar, long j10) {
            super(1);
            this.f7611b = cVar;
            this.f7612c = t1Var;
            this.f7613d = e1Var;
            this.f7614e = f10;
            this.f7615f = x2Var;
            this.f7616g = jVar;
            this.f7617h = j10;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            androidx.compose.ui.graphics.drawscope.c cVar = this.f7611b;
            cVar.d6();
            if (this.f7612c.yc().u()) {
                g1 g1Var = this.f7612c.f7602v;
                Intrinsics.m(g1Var);
                t1 t1Var = this.f7612c;
                e1 e1Var = this.f7613d;
                float f10 = this.f7614e;
                x2 x2Var = this.f7615f;
                o0.j jVar = this.f7616g;
                long j10 = this.f7617h;
                if (!t1.kc(t1Var).l().o()) {
                    g1Var.h(cVar, j10, e1Var.e(), f10, t1.kc(t1Var).i(), t1Var.f7601u);
                    return;
                }
                if (!t1.kc(t1Var).f()) {
                    long jC = e1Var.c();
                    boolean zE = e1Var.e();
                    Object objI = t1.kc(t1Var).i();
                    o4 o4Var = t1Var.f7601u;
                    Intrinsics.m(o4Var);
                    g1Var.n(cVar, jC, zE, objI, o4Var, f10);
                    return;
                }
                if (t1.kc(t1Var).g().size() <= 2) {
                    if (x2Var == null || jVar == null) {
                        return;
                    }
                    g1Var.j(cVar, j10, h2.d(x2Var).E(), x2Var.c(), jVar, fVar.d0(), e1Var.e(), f10, t1.kc(t1Var).i(), t1Var.f7601u);
                    return;
                }
                long jA = e1Var.a();
                boolean zE2 = e1Var.e();
                Object objI2 = t1.kc(t1Var).i();
                int size = t1.kc(t1Var).g().size() - 1;
                o4 o4Var2 = t1Var.f7601u;
                Intrinsics.m(o4Var2);
                g1Var.l(cVar, jA, zE2, objI2, size, o4Var2, 3 * f10);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedContentNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t1 f7619c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.ui.layout.t2 t2Var, t1 t1Var) {
            super(1);
            this.f7618b = t2Var;
            this.f7619c = t1Var;
        }

        public final void d(t2.a aVar) {
            t2.a.P(aVar, this.f7618b, 0, 0, 0.0f, 4, null);
            t1.kc(this.f7619c).r(aVar, this.f7619c.yc());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public t1(@qd.l x1 x1Var) {
        this.f7598r = x1Var;
        this.f7599s = x1Var.g();
        this.f7600t = androidx.compose.ui.modifier.k.d(new Pair(v1.a(), x1Var));
    }

    private final void Ac(androidx.compose.ui.graphics.layer.c cVar) {
        if (cVar == null) {
            androidx.compose.ui.graphics.layer.c cVar2 = this.f7599s;
            if (cVar2 != null) {
                androidx.compose.ui.node.k.A(this).q0().c(cVar2);
            }
        } else {
            this.f7598r.A(cVar);
        }
        this.f7599s = cVar;
    }

    private final void Cc() {
        P9(v1.a(), this.f7598r);
        this.f7598r.C((x1) L(v1.a()));
        Ac(androidx.compose.ui.node.k.A(this).q0().b());
        this.f7597q = false;
        this.f7598r.y(this);
    }

    private final void Dc(y.b bVar) {
        if (this.f7601u == null || !Intrinsics.g(this.f7603w, bVar)) {
            androidx.compose.ui.unit.e eVar = this.f7604x;
            Intrinsics.m(eVar);
            androidx.compose.ui.unit.x xVar = this.f7605y;
            Intrinsics.m(xVar);
            this.f7601u = new o4(bVar, eVar, xVar, 0, 8, null);
            this.f7603w = bVar;
        }
    }

    public static final w1 kc(t1 t1Var) {
        return t1Var.f7598r.m();
    }

    private final androidx.compose.ui.layout.g1 oc(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.t2 t2Var) {
        long jW1;
        if (this.f7598r.m().m().d()) {
            jW1 = this.f7598r.i().a(zc().b(), (((long) t2Var.t1()) & 4294967295L) | (((long) t2Var.w1()) << 32));
        } else {
            jW1 = (((long) t2Var.w1()) << 32) | (((long) t2Var.t1()) & 4294967295L);
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jW1 >> 32), (int) (jW1 & 4294967295L), null, new a(t2Var), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pc(t2.a aVar, androidx.compose.ui.layout.t2 t2Var, o0.j jVar) {
        long jG;
        if (this.f7598r.d().h()) {
            t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
            return;
        }
        androidx.compose.ui.layout.j0 j0VarX = aVar.X();
        if (j0VarX != null) {
            androidx.compose.ui.layout.j0 j0VarWc = wc();
            o0.g.f114490b.getClass();
            jG = androidx.compose.ui.unit.s.g(o0.g.v(jVar.E(), j0VarWc.w0(j0VarX, o0.g.f114491c)));
        } else {
            androidx.compose.ui.unit.r.f37255b.getClass();
            jG = androidx.compose.ui.unit.r.f37256c;
        }
        t2.a.P(aVar, t2Var, (int) (jG >> 32), (int) (jG & 4294967295L), 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.z0 rc(o0.j jVar, o0.j jVar2) {
        return androidx.compose.animation.core.o.r(0.0f, 0.0f, l5.h(o0.j.f114495e), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.z0 sc(o0.j jVar, o0.j jVar2) {
        return androidx.compose.animation.core.o.r(0.0f, 0.0f, l5.h(o0.j.f114495e), 3, null);
    }

    private final void tc(androidx.compose.ui.graphics.drawscope.c cVar, androidx.compose.ui.graphics.layer.c cVar2, o0.j jVar, e1 e1Var) {
        if (this.f7602v == null) {
            this.f7602v = new g1();
        }
        if (this.f7604x == null) {
            this.f7604x = (androidx.compose.ui.unit.e) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.m());
            this.f7605y = (androidx.compose.ui.unit.x) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.u());
        }
        long jM = ((androidx.compose.ui.graphics.h2) androidx.compose.ui.node.i.a(this, d0.a())).M();
        float fVa = cVar.va((float) 2.5d);
        x2 x2VarE = this.f7598r.m().m().e();
        Dc((y.b) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.o()));
        androidx.compose.ui.graphics.drawscope.f.G5(cVar, cVar2, 0L, new c(cVar, this, e1Var, fVa, x2VarE, jVar, jM), 1, null);
    }

    private final androidx.compose.ui.layout.j0 uc() {
        return androidx.compose.ui.node.k.x(this);
    }

    private final t vc() {
        return this.f7598r.d();
    }

    private final androidx.compose.ui.layout.j0 wc() {
        return this.f7598r.m().l().n();
    }

    private final w1 xc() {
        return this.f7598r.m();
    }

    private final androidx.compose.ui.layout.j0 zc() {
        return this.f7598r.m().l().O(androidx.compose.ui.node.k.x(this));
    }

    public final void Bc(@qd.l x1 x1Var) {
        if (Intrinsics.g(x1Var, this.f7598r)) {
            return;
        }
        this.f7598r.v(false);
        this.f7598r = x1Var;
        x1Var.v(Lb());
        if (Lb()) {
            Cc();
        }
    }

    @Override // androidx.compose.animation.x
    @qd.m
    public o0.j F2(@qd.l o0.j jVar) {
        this.f7598r.c(jVar);
        return null;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        androidx.compose.ui.node.t1.a(this, this.f7598r.m().k());
        Cc();
        this.f7598r.v(true);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        androidx.compose.ui.layout.j0 j0VarL = this.f7598r.m().l().l();
        if (j0VarL != null) {
            this.f7596p = (j0VarL.z() && this.f7597q) ? o0.k.c(o0.g.v(androidx.compose.ui.layout.k0.h(androidx.compose.ui.node.k.x(this)), androidx.compose.ui.layout.k0.h(j0VarL)), androidx.compose.ui.unit.w.h(androidx.compose.ui.node.k.x(this).b())) : null;
        }
        Ac(null);
        this.f7598r.C(null);
        this.f7598r.y(null);
        this.f7598r.v(false);
        this.f7597q = false;
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        this.f7596p = null;
        androidx.compose.ui.graphics.layer.c cVar = this.f7599s;
        if (cVar != null) {
            androidx.compose.ui.node.k.A(this).q0().c(cVar);
        }
        Ac(androidx.compose.ui.node.k.A(this).q0().b());
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        w1 w1VarM = this.f7598r.m();
        o0.j jVarC = w1VarM.m().c();
        x1 x1Var = this.f7598r;
        x1Var.z((!x1Var.o() || jVarC == null) ? null : this.f7598r.h().a(this.f7598r.s(), jVarC, cVar.getLayoutDirection(), androidx.compose.ui.node.k.z(this).a()));
        androidx.compose.ui.graphics.layer.c cVarG = this.f7598r.g();
        if (cVarG != null) {
            androidx.compose.ui.graphics.drawscope.f.G5(cVar, cVarG, 0L, new b(cVar, jVarC, w1VarM), 1, null);
            if (this.f7598r.p()) {
                androidx.compose.ui.graphics.layer.e.a(cVar, cVarG);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + w1VarM.i() + ",target: " + this.f7598r.d().h() + ", is attached: " + Lb()).toString());
    }

    @Override // androidx.compose.ui.layout.f
    public boolean T8(long j10) {
        return this.f7598r.u() && this.f7598r.m().h() && this.f7598r.m().l().o();
    }

    @Override // androidx.compose.ui.modifier.j
    @qd.l
    public androidx.compose.ui.modifier.i V1() {
        return this.f7600t;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        this.f7598r.m().y();
        androidx.compose.ui.node.t1.a(this, this.f7598r.m().k());
    }

    @Override // androidx.compose.ui.layout.f
    @qd.l
    public androidx.compose.ui.layout.g1 b3(@qd.l androidx.compose.ui.layout.h hVar, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        o0.j jVarK = this.f7598r.d().k();
        if (jVarK == null) {
            jVarK = this.f7598r.m().w();
        }
        if (jVarK != null) {
            long jD = androidx.compose.ui.unit.w.d(jVarK.z());
            int i10 = (int) (jD >> 32);
            int i11 = (int) (jD & 4294967295L);
            if (i10 == Integer.MAX_VALUE || i11 == Integer.MAX_VALUE) {
                throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + this.f7598r.d().k() + ", current bounds: " + this.f7598r.m().m().c()).toString());
            }
            c.a aVar = androidx.compose.ui.unit.c.f37204b;
            if (i10 < 0) {
                i10 = 0;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            j10 = aVar.c(i10, i11);
        }
        return oc(hVar, e1Var.Z0(j10));
    }

    @Override // androidx.compose.animation.x
    @qd.m
    public o0.j ga() {
        if (Lb()) {
            return !this.f7597q ? this.f7596p : o0.k.c(androidx.compose.ui.layout.j0.F0(wc(), androidx.compose.ui.node.k.x(this), 0L, false, 6, null), androidx.compose.ui.unit.w.h(androidx.compose.ui.node.k.x(this).b()));
        }
        return null;
    }

    @Override // androidx.compose.ui.layout.f, androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new d(t2VarZ0, this), 4, null);
    }

    public final void qc(@qd.l t2.a aVar, @qd.l androidx.compose.ui.layout.t2 t2Var, @qd.l x2 x2Var, @qd.l o0.j jVar) {
        long jB;
        androidx.compose.ui.layout.j0 j0VarX = aVar.X();
        if (j0VarX == null) {
            t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
            return;
        }
        boolean zB = this.f7598r.m().m().b();
        androidx.compose.ui.layout.j0 j0VarWc = wc();
        o0.g.f114490b.getClass();
        long jW0 = j0VarWc.w0(j0VarX, o0.g.f114491c);
        h2.d(x2Var);
        if (zB) {
            t.b(this.f7598r.d(), jVar, h2.d(x2Var), null, 4, null);
        } else {
            this.f7598r.d().a(jVar, h2.d(x2Var), new s1());
        }
        o0.j jVarK = this.f7598r.d().k();
        o0.g gVarD = jVarK != null ? o0.g.d(h2.c(x2Var, jVarK)) : null;
        if (this.f7598r.d().h() || !zB) {
            long jB2 = gVarD != null ? gVarD.B() : jW0;
            this.f7598r.m().m().i(gVarD == null ? o0.k.c(jW0, androidx.compose.ui.unit.w.h(j0VarX.b())) : o0.k.c(gVarD.B(), jVarK.z()));
            jB = jB2;
        } else {
            jB = gVarD != null ? gVarD.B() : jVar.E();
        }
        long jV = o0.g.v(jB, jW0);
        t2.a.P(aVar, t2Var, Math.round(Float.intBitsToFloat((int) (jV >> 32))), Math.round(Float.intBitsToFloat((int) (jV & 4294967295L))), 0.0f, 4, null);
    }

    @qd.l
    public final x1 yc() {
        return this.f7598r;
    }
}