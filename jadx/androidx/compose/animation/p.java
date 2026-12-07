package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.y3;
import androidx.compose.foundation.layout.f9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.e6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a]\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aa\u0010\u0013\u001a\u00020\f*\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aa\u0010\u0016\u001a\u00020\f*\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001ac\u0010\u001a\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001ag\u0010\u001c\u001a\u00020\f*\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001ag\u0010\u001e\u001a\u00020\f*\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001ao\u0010\"\u001a\u00020\f\"\u0004\b\u0000\u0010 *\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\"\u0010#\u001am\u0010%\u001a\u00020\f\"\u0004\b\u0000\u0010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b%\u0010&\u001a\u0093\u0001\u0010,\u001a\u00020\f\"\u0004\b\u0000\u0010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00000'2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b,\u0010-\u001a;\u0010/\u001a\u00020(\"\u0004\b\u0000\u0010 *\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010.\u001a\u00028\u0000H\u0003¢\u0006\u0004\b/\u00100\"\u001e\u00103\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020(0!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00066²\u0006\u001e\u00104\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00000'8\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "visible", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "", "label", "Lkotlin/Function1;", "Landroidx/compose/animation/q;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "j", "(ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/f9;", "i", "(Landroidx/compose/foundation/layout/f9;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/s0;", "g", "(Landroidx/compose/foundation/layout/s0;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/animation/core/y1;", "visibleState", "d", "(Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "h", "(Landroidx/compose/foundation/layout/f9;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "f", "(Landroidx/compose/foundation/layout/s0;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "T", "Landroidx/compose/animation/core/n3;", "e", "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "transition", "k", "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "Lkotlin/Function2;", "Landroidx/compose/animation/i0;", "shouldDisposeBlock", "Landroidx/compose/animation/k1;", "onLookaheadMeasured", "a", "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/k1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "targetState", "o", "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/i0;", "n", "(Landroidx/compose/animation/core/n3;)Z", "exitFinished", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,877:1\n1047#2,6:878\n1047#2,6:884\n1047#2,6:890\n1047#2,6:896\n1047#2,6:902\n1047#2,6:908\n1047#2,6:914\n1047#2,6:920\n1047#2,6:928\n1047#2,6:937\n1047#2,6:943\n1047#2,6:949\n1047#2,6:955\n1047#2,6:986\n1788#3,2:926\n1790#3,3:934\n81#4,6:961\n88#4,6:976\n96#4:985\n391#5,9:967\n400#5,3:982\n85#6:992\n85#6:993\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n*L\n134#1:878,6\n208#1:884,6\n281#1:890,6\n380#1:896,6\n452#1:902,6\n526#1:908,6\n684#1:914,6\n696#1:920,6\n725#1:928,6\n744#1:937,6\n760#1:943,6\n774#1:949,6\n785#1:955,6\n861#1:986,6\n725#1:926,2\n725#1:934,3\n761#1:961,6\n761#1:976,6\n761#1:985\n761#1:967,9\n761#1:982,3\n738#1:992\n741#1:993\n*E\n"})
public final class p {

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,877:1\n30#2:878\n80#3:879\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n*L\n777#1:878\n777#1:879\n*E\n"})
    static final class a extends Lambda implements Function3<androidx.compose.ui.layout.h1, androidx.compose.ui.layout.e1, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k1 f7457b;

        /* JADX INFO: renamed from: androidx.compose.animation.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        static final class C0044a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.layout.t2 f7458b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0044a(androidx.compose.ui.layout.t2 t2Var) {
                super(1);
                this.f7458b = t2Var;
            }

            public final void d(t2.a aVar) {
                t2.a.P(aVar, this.f7458b, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k1 k1Var) {
            super(3);
            this.f7457b = k1Var;
        }

        public final androidx.compose.ui.layout.g1 d(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, long j10) {
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
            k1 k1Var = this.f7457b;
            if (h1Var.M7()) {
                k1Var.a((((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L));
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new C0044a(t2VarZ0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.layout.g1 r(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
            return d(h1Var, e1Var, cVar.x());
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<T> f7459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f7460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0 f7462e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f7463f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<i0, i0, Boolean> f7464g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ k1 f7465h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7466i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f7467j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f7468k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(n3<T> n3Var, Function1<? super T, Boolean> function1, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, Function2<? super i0, ? super i0, Boolean> function2, k1 k1Var, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7459b = n3Var;
            this.f7460c = function1;
            this.f7461d = g0Var;
            this.f7462e = n0Var;
            this.f7463f = p0Var;
            this.f7464g = function2;
            this.f7465h = k1Var;
            this.f7466i = function3;
            this.f7467j = i10;
            this.f7468k = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.a(this.f7459b, this.f7460c, this.f7461d, this.f7462e, this.f7463f, this.f7464g, this.f7465h, this.f7466i, h0Var, n6.a(this.f7467j | 1), this.f7468k);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/e6;", "", "", "<anonymous>", "(Landroidx/compose/runtime/e6;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", f = "AnimatedVisibility.kt", i = {}, l = {746}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<e6<Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n3<i0> f7471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d9<Function2<i0, i0, Boolean>> f7472d;

        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function0<Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n3<i0> f7473b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n3<i0> n3Var) {
                super(0);
                this.f7473b = n3Var;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(p.n(this.f7473b));
            }
        }

        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
        static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e6<Boolean> f7474a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n3<i0> f7475b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d9<Function2<i0, i0, Boolean>> f7476c;

            /* JADX WARN: Multi-variable type inference failed */
            b(e6<Boolean> e6Var, n3<i0> n3Var, d9<? extends Function2<? super i0, ? super i0, Boolean>> d9Var) {
                this.f7474a = e6Var;
                this.f7475b = n3Var;
                this.f7476c = d9Var;
            }

            public final Object a(boolean z10, Continuation<? super Unit> continuation) {
                this.f7474a.setValue(Boolean.valueOf(z10 ? ((Boolean) this.f7476c.getValue().invoke(this.f7475b.p(), this.f7475b.y())).booleanValue() : false));
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(n3<i0> n3Var, d9<? extends Function2<? super i0, ? super i0, Boolean>> d9Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f7471c = n3Var;
            this.f7472d = d9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f7471c, this.f7472d, continuation);
            cVar.f7470b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7469a;
            if (i10 == 0) {
                ResultKt.n(obj);
                e6 e6Var = (e6) this.f7470b;
                kotlinx.coroutines.flow.i iVarZ = t8.z(new a(this.f7471c));
                b bVar = new b(e6Var, this.f7471c, this.f7472d);
                this.f7469a = 1;
                if (((kotlinx.coroutines.flow.a) iVarZ).collect(bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e6<Boolean> e6Var, Continuation<? super Unit> continuation) {
            return ((c) create(e6Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f7477b = new d(1);

        d() {
            super(1);
        }

        public final Boolean d(boolean z10) {
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return bool2;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f9 f7478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.y1<Boolean> f7479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7480d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0 f7481e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f7482f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f7483g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7484h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7485i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f7486j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(f9 f9Var, androidx.compose.animation.core.y1<Boolean> y1Var, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, String str, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7478b = f9Var;
            this.f7479c = y1Var;
            this.f7480d = g0Var;
            this.f7481e = n0Var;
            this.f7482f = p0Var;
            this.f7483g = str;
            this.f7484h = function3;
            this.f7485i = i10;
            this.f7486j = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.h(this.f7478b, this.f7479c, this.f7480d, this.f7481e, this.f7482f, this.f7483g, this.f7484h, h0Var, n6.a(this.f7485i | 1), this.f7486j);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f7487b = new f(1);

        f() {
            super(1);
        }

        public final Boolean d(boolean z10) {
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return bool2;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.s0 f7488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.y1<Boolean> f7489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7490d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0 f7491e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f7492f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f7493g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7494h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7495i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f7496j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(androidx.compose.foundation.layout.s0 s0Var, androidx.compose.animation.core.y1<Boolean> y1Var, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, String str, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7488b = s0Var;
            this.f7489c = y1Var;
            this.f7490d = g0Var;
            this.f7491e = n0Var;
            this.f7492f = p0Var;
            this.f7493g = str;
            this.f7494h = function3;
            this.f7495i = i10;
            this.f7496j = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.f(this.f7488b, this.f7489c, this.f7490d, this.f7491e, this.f7492f, this.f7493g, this.f7494h, h0Var, n6.a(this.f7495i | 1), this.f7496j);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class h extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<T> f7497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f7498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0 f7500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f7501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7502g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7503h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7504i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(n3<T> n3Var, Function1<? super T, Boolean> function1, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7497b = n3Var;
            this.f7498c = function1;
            this.f7499d = g0Var;
            this.f7500e = n0Var;
            this.f7501f = p0Var;
            this.f7502g = function3;
            this.f7503h = i10;
            this.f7504i = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.e(this.f7497b, this.f7498c, this.f7499d, this.f7500e, this.f7501f, this.f7502g, h0Var, n6.a(this.f7503h | 1), this.f7504i);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class i extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n0 f7507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p0 f7508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f7509f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7510g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7511h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7512i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(boolean z10, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, String str, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7505b = z10;
            this.f7506c = g0Var;
            this.f7507d = n0Var;
            this.f7508e = p0Var;
            this.f7509f = str;
            this.f7510g = function3;
            this.f7511h = i10;
            this.f7512i = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.j(this.f7505b, this.f7506c, this.f7507d, this.f7508e, this.f7509f, this.f7510g, h0Var, n6.a(this.f7511h | 1), this.f7512i);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f7513b = new j(1);

        j() {
            super(1);
        }

        public final Boolean d(boolean z10) {
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return bool2;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class k extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f9 f7514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f7515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0 f7517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f7518f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f7519g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7520h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7521i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f7522j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(f9 f9Var, boolean z10, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, String str, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7514b = f9Var;
            this.f7515c = z10;
            this.f7516d = g0Var;
            this.f7517e = n0Var;
            this.f7518f = p0Var;
            this.f7519g = str;
            this.f7520h = function3;
            this.f7521i = i10;
            this.f7522j = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.i(this.f7514b, this.f7515c, this.f7516d, this.f7517e, this.f7518f, this.f7519g, this.f7520h, h0Var, n6.a(this.f7521i | 1), this.f7522j);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f7523b = new l(1);

        l() {
            super(1);
        }

        public final Boolean d(boolean z10) {
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return bool2;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class m extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.s0 f7524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f7525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0 f7527e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f7528f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f7529g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7530h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7531i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f7532j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(androidx.compose.foundation.layout.s0 s0Var, boolean z10, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, String str, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7524b = s0Var;
            this.f7525c = z10;
            this.f7526d = g0Var;
            this.f7527e = n0Var;
            this.f7528f = p0Var;
            this.f7529g = str;
            this.f7530h = function3;
            this.f7531i = i10;
            this.f7532j = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.g(this.f7524b, this.f7525c, this.f7526d, this.f7527e, this.f7528f, this.f7529g, this.f7530h, h0Var, n6.a(this.f7531i | 1), this.f7532j);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class n extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f7533b = new n(1);

        n() {
            super(1);
        }

        public final Boolean d(boolean z10) {
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return bool2;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class o extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.y1<Boolean> f7534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n0 f7536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p0 f7537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f7538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7539g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7540h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7541i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        o(androidx.compose.animation.core.y1<Boolean> y1Var, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, String str, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.f7534b = y1Var;
            this.f7535c = g0Var;
            this.f7536d = n0Var;
            this.f7537e = p0Var;
            this.f7538f = str;
            this.f7539g = function3;
            this.f7540h = i10;
            this.f7541i = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.d(this.f7534b, this.f7535c, this.f7536d, this.f7537e, this.f7538f, this.f7539g, h0Var, n6.a(this.f7540h | 1), this.f7541i);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.p$p, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class C0045p extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0045p f7542b = new C0045p(1);

        C0045p() {
            super(1);
        }

        public final Boolean d(boolean z10) {
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return bool2;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,877:1\n30#2:878\n80#3:879\n85#3:882\n90#3:885\n61#4:880\n54#4:881\n63#4:883\n59#4:884\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n*L\n690#1:878\n690#1:879\n686#1:882\n686#1:885\n686#1:880\n686#1:881\n686#1:883\n686#1:884\n*E\n"})
    static final class q extends Lambda implements Function3<androidx.compose.ui.layout.h1, androidx.compose.ui.layout.e1, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f7543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n3<T> f7544c;

        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.layout.t2 f7545b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.layout.t2 t2Var) {
                super(1);
                this.f7545b = t2Var;
            }

            public final void d(t2.a aVar) {
                t2.a.P(aVar, this.f7545b, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        q(Function1<? super T, Boolean> function1, n3<T> n3Var) {
            super(3);
            this.f7543b = function1;
            this.f7544c = n3Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final androidx.compose.ui.layout.g1 d(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, long j10) {
            long jW1;
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
            if (!h1Var.M7() || this.f7543b.invoke((T) this.f7544c.y()).booleanValue()) {
                jW1 = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
            } else {
                androidx.compose.ui.unit.v.f37266b.getClass();
                jW1 = androidx.compose.ui.unit.v.f37267c;
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jW1 >> 32), (int) (jW1 & 4294967295L), null, new a(t2VarZ0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.layout.g1 r(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
            return d(h1Var, e1Var, cVar.x());
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/i0;", "current", "target", "", "d", "(Landroidx/compose/animation/i0;Landroidx/compose/animation/i0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class r extends Lambda implements Function2<i0, i0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f7546b = new r(2);

        r() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(i0 i0Var, i0 i0Var2) {
            return Boolean.valueOf(i0Var == i0Var2 && i0Var2 == i0.PostExit);
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class s extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<T> f7547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f7548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f7549d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0 f7550e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f7551f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> f7552g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7553h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(n3<T> n3Var, Function1<? super T, Boolean> function1, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i10) {
            super(2);
            this.f7547b = n3Var;
            this.f7548c = function1;
            this.f7549d = g0Var;
            this.f7550e = n0Var;
            this.f7551f = p0Var;
            this.f7552g = function3;
            this.f7553h = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            p.k(this.f7547b, this.f7548c, this.f7549d, this.f7550e, this.f7551f, this.f7552g, h0Var, n6.a(this.f7553h | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 43359, key = 1912839215, startOffset = 39661)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final <T> void a(@qd.l n3<T> n3Var, @qd.l Function1<? super T, Boolean> function1, @qd.l androidx.compose.ui.g0 g0Var, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l Function2<? super i0, ? super i0, Boolean> function2, @qd.m k1 k1Var, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        int i12;
        androidx.compose.runtime.h0 h0Var2;
        k1 k1Var2;
        i0 i0Var;
        Throwable th;
        androidx.compose.ui.g0 g0VarA;
        k1 k1Var3 = k1Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1912839215);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(n3Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.M(n0Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.M(p0Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.t0(function2) ? 131072 : 65536;
        }
        int i13 = i11 & 64;
        int i14 = 1572864;
        if (i13 != 0) {
            i12 |= i14;
        } else if ((1572864 & i10) == 0) {
            i14 = (i10 & 2097152) == 0 ? h0VarA0.M(k1Var3) : h0VarA0.t0(k1Var3) ? 1048576 : 524288;
            i12 |= i14;
        }
        if ((12582912 & i10) == 0) {
            i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
        }
        int i15 = i12;
        boolean z10 = true;
        if (h0VarA0.r((4793491 & i15) != 4793490, i15 & 1)) {
            if (i13 != 0) {
                k1Var3 = null;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1912839215, i15, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:716)");
            }
            if (function1.invoke((Object) n3Var.y()).booleanValue() || function1.invoke((Object) n3Var.p()).booleanValue() || n3Var.E() || n3Var.q()) {
                h0VarA0.N(-232386135);
                int i16 = i15 & 14;
                int i17 = i16 | 48;
                int i18 = i17 & 14;
                boolean z11 = ((i18 ^ 6) > 4 && h0VarA0.M(n3Var)) || (i17 & 6) == 4;
                Object objR0 = h0VarA0.r0();
                if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = n3Var.p();
                    h0VarA0.h0(objR0);
                }
                if (n3Var.E()) {
                    objR0 = n3Var.p();
                }
                h0VarA0.N(1844425648);
                k1 k1Var4 = k1Var3;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:725)");
                }
                int i19 = i15 & 126;
                i0 i0VarO = o(n3Var, function1, objR0, h0VarA0, i19);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                Object objY = n3Var.y();
                h0VarA0.N(1844425648);
                if (androidx.compose.runtime.j0.G()) {
                    i0Var = i0VarO;
                    androidx.compose.runtime.j0.Q(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:725)");
                } else {
                    i0Var = i0VarO;
                }
                i0 i0VarO2 = o(n3Var, function1, objY, h0VarA0, i19);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                k1Var2 = k1Var4;
                n3 n3VarX = y3.x(n3Var, i0Var, i0VarO2, "EnterExitTransition", h0VarA0, i18 | 3072);
                n0 n0VarS = l0.S(n3VarX, n0Var, h0VarA0, (i15 >> 6) & org.objectweb.asm.w.Y1);
                p0 p0VarV = l0.V(n3VarX, p0Var, h0VarA0, (i15 >> 9) & org.objectweb.asm.w.Y1);
                d9 d9VarW = t8.w(function2, h0VarA0, (i15 >> 15) & 14);
                Boolean boolInvoke = function2.invoke(n3VarX.p(), n3VarX.y());
                boolean zM = h0VarA0.M(n3VarX) | h0VarA0.M(d9VarW);
                Object objR02 = h0VarA0.r0();
                if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    th = null;
                    objR02 = new c(n3VarX, d9VarW, null);
                    h0VarA0.h0(objR02);
                } else {
                    th = null;
                }
                d9 d9VarT = t8.t(boolInvoke, (Function2) objR02, h0VarA0, 0);
                if (n(n3VarX) && c(d9VarT)) {
                    h0VarA0.N(-229368781);
                    h0VarA0.J();
                    h0Var2 = h0VarA0;
                } else {
                    h0VarA0.N(-230699766);
                    boolean z12 = i16 == 4;
                    Object objR03 = h0VarA0.r0();
                    if (z12 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR03 = new androidx.compose.animation.r(n3VarX);
                        h0VarA0.h0(objR03);
                    }
                    androidx.compose.animation.r rVar = (androidx.compose.animation.r) objR03;
                    Throwable th2 = th;
                    androidx.compose.ui.g0 g0VarH = l0.h(n3VarX, n0VarS, p0VarV, false, null, "Built-in", h0VarA0, 199680, 8);
                    h0Var2 = h0VarA0;
                    if (k1Var2 != null) {
                        h0Var2.N(-230087268);
                        g0.a aVar = androidx.compose.ui.g0.O;
                        if ((3670016 & i15) != 1048576 && ((i15 & 2097152) == 0 || !h0Var2.t0(k1Var2))) {
                            z10 = false;
                        }
                        Object objR04 = h0Var2.r0();
                        if (z10 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR04 = new a(k1Var2);
                            h0Var2.h0(objR04);
                        }
                        g0VarA = androidx.compose.ui.layout.v0.a(aVar, (Function3) objR04);
                        h0Var2.J();
                    } else {
                        h0Var2.N(-7404393);
                        h0Var2.J();
                        g0VarA = androidx.compose.ui.g0.O;
                    }
                    androidx.compose.ui.g0 g0VarW3 = g0Var.w3(g0VarH.w3(g0VarA));
                    Object objR05 = h0Var2.r0();
                    if (objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR05 = new androidx.compose.animation.o(rVar);
                        h0Var2.h0(objR05);
                    }
                    androidx.compose.animation.o oVar = (androidx.compose.animation.o) objR05;
                    int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var2, 0));
                    androidx.compose.runtime.z0 z0VarU = h0Var2.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var2, g0VarW3);
                    g.a aVar2 = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                    if (h0Var2.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw th2;
                    }
                    h0Var2.A();
                    if (h0Var2.Y()) {
                        h0Var2.z0(function0B);
                    } else {
                        h0Var2.v();
                    }
                    q9.o(h0Var2, oVar, aVar2.f());
                    q9.o(h0Var2, z0VarU, aVar2.h());
                    q9.i(h0Var2, Integer.valueOf(iHashCode), aVar2.c());
                    q9.l(h0Var2, aVar2.a());
                    q9.o(h0Var2, g0VarN, aVar2.g());
                    function3.r(rVar, h0Var2, Integer.valueOf((i15 >> 18) & org.objectweb.asm.w.Y1));
                    h0Var2.y();
                    h0Var2.J();
                }
                h0Var2.J();
            } else {
                h0VarA0.N(-229362829);
                h0VarA0.J();
                k1Var2 = k1Var3;
                h0Var2 = h0VarA0;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
            k1Var2 = k1Var3;
        }
        o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new b(n3Var, function1, g0Var, n0Var, p0Var, function2, k1Var2, function3, i10, i11));
        }
    }

    private static final Function2<i0, i0, Boolean> b(d9<? extends Function2<? super i0, ? super i0, Boolean>> d9Var) {
        return (Function2) d9Var.getValue();
    }

    private static final boolean c(d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 21418, key = 657024243, startOffset = 20944)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.l androidx.compose.animation.core.y1<Boolean> y1Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m n0 n0Var, @qd.m p0 p0Var, @qd.m String str, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        n0 n0Var2;
        int i14;
        p0 p0Var2;
        int i15;
        String str2;
        androidx.compose.ui.g0 g0Var3;
        n0 n0Var3;
        p0 p0Var3;
        o7 o7VarC0;
        int i16;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(657024243);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(y1Var) : h0VarA0.t0(y1Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    n0Var2 = n0Var;
                    i12 |= h0VarA0.M(n0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        p0Var2 = p0Var;
                        i12 |= h0VarA0.M(p0Var2) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            i12 |= h0VarA0.M(str) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                        }
                        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                            if (i17 != 0) {
                                g0Var4 = androidx.compose.ui.g0.O;
                                i16 = i15;
                            } else {
                                i16 = i15;
                                g0Var4 = g0Var2;
                            }
                            n0 n0VarC = i13 != 0 ? l0.p(null, 0.0f, 3, null).c(l0.l(null, null, false, null, 15, null)) : n0Var2;
                            p0 p0VarD = i14 != 0 ? l0.r(null, 0.0f, 3, null).d(l0.B(null, null, false, null, 15, null)) : p0Var2;
                            String str3 = i16 != 0 ? "AnimatedVisibility" : str;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(657024243, i12, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:377)");
                            }
                            n3 n3VarD = y3.D(y1Var, str3, h0VarA0, androidx.compose.animation.core.y1.f7022e | (i12 & 14) | ((i12 >> 9) & org.objectweb.asm.w.Y1), 0);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = n.f7533b;
                                h0VarA0.h0(objR0);
                            }
                            Function1 function1 = (Function1) objR0;
                            int i18 = i12 << 3;
                            k(n3VarD, function1, g0Var4, n0VarC, p0VarD, function3, h0VarA0, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i12 & org.objectweb.asm.w.f117652d));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            str2 = str3;
                            g0Var3 = g0Var4;
                            n0Var3 = n0VarC;
                            p0Var3 = p0VarD;
                        } else {
                            h0VarA0.E();
                            str2 = str;
                            g0Var3 = g0Var2;
                            n0Var3 = n0Var2;
                            p0Var3 = p0Var2;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new o(y1Var, g0Var3, n0Var3, p0Var3, str2, function3, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    if ((196608 & i10) == 0) {
                    }
                    if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                p0Var2 = p0Var;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((196608 & i10) == 0) {
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            n0Var2 = n0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            p0Var2 = p0Var;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        n0Var2 = n0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        p0Var2 = p0Var;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 34656, key = -1699747442, startOffset = 34294)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void e(@qd.l n3<T> n3Var, @qd.l Function1<? super T, Boolean> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.m n0 n0Var, @qd.m p0 p0Var, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        n0 n0Var2;
        int i14;
        n0 n0Var3;
        p0 p0Var2;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1699747442);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(n3Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    n0Var2 = n0Var;
                    i12 |= h0VarA0.M(n0Var2) ? 2048 : 1024;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        i12 |= h0VarA0.M(p0Var) ? 16384 : 8192;
                    }
                    if ((196608 & i10) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        n0Var3 = n0Var2;
                        p0Var2 = p0Var;
                    } else {
                        androidx.compose.ui.g0 g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        n0 n0VarC = i13 != 0 ? l0.p(null, 0.0f, 3, null).c(l0.l(null, null, false, null, 15, null)) : n0Var2;
                        p0 p0VarD = i14 != 0 ? l0.B(null, null, false, null, 15, null).d(l0.r(null, 0.0f, 3, null)) : p0Var;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1699747442, i12, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:594)");
                        }
                        n0 n0Var4 = n0VarC;
                        k(n3Var, function1, g0Var3, n0Var4, p0VarD, function3, h0VarA0, i12 & 524286);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var2 = g0Var3;
                        n0Var3 = n0Var4;
                        p0Var2 = p0VarD;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new h(n3Var, function1, g0Var2, n0Var3, p0Var2, function3, i10, i11));
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                if ((196608 & i10) == 0) {
                }
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            n0Var2 = n0Var;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        n0Var2 = n0Var;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 30389, key = -1238803325, startOffset = 29888)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.l androidx.compose.foundation.layout.s0 s0Var, @qd.l androidx.compose.animation.core.y1<Boolean> y1Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m n0 n0Var, @qd.m p0 p0Var, @qd.m String str, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        n0 n0VarC;
        int i14;
        p0 p0Var2;
        int i15;
        androidx.compose.ui.g0 g0Var3;
        n0 n0Var2;
        p0 p0Var3;
        String str2;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1238803325);
        if ((i10 & 48) == 0) {
            i12 = ((i10 & 64) == 0 ? h0VarA0.M(y1Var) : h0VarA0.t0(y1Var) ? 32 : 16) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    n0VarC = n0Var;
                    i12 |= h0VarA0.M(n0VarC) ? 2048 : 1024;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        p0Var2 = p0Var;
                        i12 |= h0VarA0.M(p0Var2) ? 16384 : 8192;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.M(str) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                n0VarC = l0.n(null, null, false, null, 15, null).c(l0.p(null, 0.0f, 3, null));
                            }
                            p0 p0VarD = i14 != 0 ? l0.D(null, null, false, null, 15, null).d(l0.r(null, 0.0f, 3, null)) : p0Var2;
                            String str3 = i15 != 0 ? "AnimatedVisibility" : str;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1238803325, i12, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:523)");
                            }
                            int i17 = i12 >> 3;
                            n3 n3VarD = y3.D(y1Var, str3, h0VarA0, androidx.compose.animation.core.y1.f7022e | (i17 & 14) | ((i12 >> 12) & org.objectweb.asm.w.Y1), 0);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = f.f7487b;
                                h0VarA0.h0(objR0);
                            }
                            n0 n0Var3 = n0VarC;
                            k(n3VarD, (Function1) objR0, g0Var4, n0Var3, p0VarD, function3, h0VarA0, (i12 & 896) | 48 | (i12 & 7168) | (i12 & 57344) | (458752 & i17));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            str2 = str3;
                            g0Var3 = g0Var4;
                            n0Var2 = n0Var3;
                            p0Var3 = p0VarD;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            n0Var2 = n0VarC;
                            p0Var3 = p0Var2;
                            str2 = str;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new g(s0Var, y1Var, g0Var3, n0Var2, p0Var3, str2, function3, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    if ((1572864 & i10) == 0) {
                    }
                    if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                p0Var2 = p0Var;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            n0VarC = n0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            p0Var2 = p0Var;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        n0VarC = n0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        p0Var2 = p0Var;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 15949, key = 1799879339, startOffset = 15486)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l androidx.compose.foundation.layout.s0 s0Var, boolean z10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m n0 n0Var, @qd.m p0 p0Var, @qd.m String str, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        n0 n0VarC;
        int i14;
        p0 p0Var2;
        int i15;
        androidx.compose.ui.g0 g0Var3;
        n0 n0Var2;
        p0 p0Var3;
        String str2;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1799879339);
        if ((i10 & 48) == 0) {
            i12 = (h0VarA0.P(z10) ? 32 : 16) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    n0VarC = n0Var;
                    i12 |= h0VarA0.M(n0VarC) ? 2048 : 1024;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        p0Var2 = p0Var;
                        i12 |= h0VarA0.M(p0Var2) ? 16384 : 8192;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.M(str) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                n0VarC = l0.p(null, 0.0f, 3, null).c(l0.n(null, null, false, null, 15, null));
                            }
                            p0 p0VarD = i14 != 0 ? l0.r(null, 0.0f, 3, null).d(l0.D(null, null, false, null, 15, null)) : p0Var2;
                            String str3 = i15 != 0 ? "AnimatedVisibility" : str;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1799879339, i12, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:278)");
                            }
                            int i17 = i12 >> 3;
                            n3 n3VarI = y3.I(Boolean.valueOf(z10), str3, h0VarA0, (i17 & 14) | ((i12 >> 12) & org.objectweb.asm.w.Y1), 0);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = l.f7523b;
                                h0VarA0.h0(objR0);
                            }
                            n0 n0Var3 = n0VarC;
                            k(n3VarI, (Function1) objR0, g0Var4, n0Var3, p0VarD, function3, h0VarA0, (i12 & 896) | 48 | (i12 & 7168) | (i12 & 57344) | (458752 & i17));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            str2 = str3;
                            g0Var3 = g0Var4;
                            n0Var2 = n0Var3;
                            p0Var3 = p0VarD;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            n0Var2 = n0VarC;
                            p0Var3 = p0Var2;
                            str2 = str;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new m(s0Var, z10, g0Var3, n0Var2, p0Var3, str2, function3, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    if ((1572864 & i10) == 0) {
                    }
                    if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                p0Var2 = p0Var;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            n0VarC = n0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            p0Var2 = p0Var;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        n0VarC = n0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        p0Var2 = p0Var;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 25856, key = 1763490971, startOffset = 25354)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.l f9 f9Var, @qd.l androidx.compose.animation.core.y1<Boolean> y1Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m n0 n0Var, @qd.m p0 p0Var, @qd.m String str, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        n0 n0VarC;
        int i14;
        p0 p0Var2;
        int i15;
        androidx.compose.ui.g0 g0Var3;
        n0 n0Var2;
        p0 p0Var3;
        String str2;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1763490971);
        if ((i10 & 48) == 0) {
            i12 = ((i10 & 64) == 0 ? h0VarA0.M(y1Var) : h0VarA0.t0(y1Var) ? 32 : 16) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    n0VarC = n0Var;
                    i12 |= h0VarA0.M(n0VarC) ? 2048 : 1024;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        p0Var2 = p0Var;
                        i12 |= h0VarA0.M(p0Var2) ? 16384 : 8192;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.M(str) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                n0VarC = l0.j(null, null, false, null, 15, null).c(l0.p(null, 0.0f, 3, null));
                            }
                            p0 p0VarD = i14 != 0 ? l0.z(null, null, false, null, 15, null).d(l0.r(null, 0.0f, 3, null)) : p0Var2;
                            String str3 = i15 != 0 ? "AnimatedVisibility" : str;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1763490971, i12, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:449)");
                            }
                            int i17 = i12 >> 3;
                            n3 n3VarD = y3.D(y1Var, str3, h0VarA0, androidx.compose.animation.core.y1.f7022e | (i17 & 14) | ((i12 >> 12) & org.objectweb.asm.w.Y1), 0);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = C0045p.f7542b;
                                h0VarA0.h0(objR0);
                            }
                            n0 n0Var3 = n0VarC;
                            k(n3VarD, (Function1) objR0, g0Var4, n0Var3, p0VarD, function3, h0VarA0, (i12 & 896) | 48 | (i12 & 7168) | (i12 & 57344) | (458752 & i17));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            str2 = str3;
                            g0Var3 = g0Var4;
                            n0Var2 = n0Var3;
                            p0Var3 = p0VarD;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            n0Var2 = n0VarC;
                            p0Var3 = p0Var2;
                            str2 = str;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new e(f9Var, y1Var, g0Var3, n0Var2, p0Var3, str2, function3, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    if ((1572864 & i10) == 0) {
                    }
                    if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                p0Var2 = p0Var;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            n0VarC = n0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            p0Var2 = p0Var;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        n0VarC = n0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        p0Var2 = p0Var;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 11582, key = 234057107, startOffset = 11116)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l f9 f9Var, boolean z10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m n0 n0Var, @qd.m p0 p0Var, @qd.m String str, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        n0 n0VarC;
        int i14;
        p0 p0Var2;
        int i15;
        androidx.compose.ui.g0 g0Var3;
        n0 n0Var2;
        p0 p0Var3;
        String str2;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(234057107);
        if ((i10 & 48) == 0) {
            i12 = (h0VarA0.P(z10) ? 32 : 16) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    n0VarC = n0Var;
                    i12 |= h0VarA0.M(n0VarC) ? 2048 : 1024;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        p0Var2 = p0Var;
                        i12 |= h0VarA0.M(p0Var2) ? 16384 : 8192;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.M(str) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                n0VarC = l0.p(null, 0.0f, 3, null).c(l0.j(null, null, false, null, 15, null));
                            }
                            p0 p0VarD = i14 != 0 ? l0.r(null, 0.0f, 3, null).d(l0.z(null, null, false, null, 15, null)) : p0Var2;
                            String str3 = i15 != 0 ? "AnimatedVisibility" : str;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(234057107, i12, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:205)");
                            }
                            int i17 = i12 >> 3;
                            n3 n3VarI = y3.I(Boolean.valueOf(z10), str3, h0VarA0, (i17 & 14) | ((i12 >> 12) & org.objectweb.asm.w.Y1), 0);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = j.f7513b;
                                h0VarA0.h0(objR0);
                            }
                            n0 n0Var3 = n0VarC;
                            k(n3VarI, (Function1) objR0, g0Var4, n0Var3, p0VarD, function3, h0VarA0, (i12 & 896) | 48 | (i12 & 7168) | (i12 & 57344) | (458752 & i17));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            str2 = str3;
                            g0Var3 = g0Var4;
                            n0Var2 = n0Var3;
                            p0Var3 = p0VarD;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            n0Var2 = n0VarC;
                            p0Var3 = p0Var2;
                            str2 = str;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new k(f9Var, z10, g0Var3, n0Var2, p0Var3, str2, function3, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    if ((1572864 & i10) == 0) {
                    }
                    if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                p0Var2 = p0Var;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            n0VarC = n0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            p0Var2 = p0Var;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        n0VarC = n0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        p0Var2 = p0Var;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if (h0VarA0.r((599185 & i12) != 599184, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 7196, key = -1448730565, startOffset = 6758)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(boolean z10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m n0 n0Var, @qd.m p0 p0Var, @qd.m String str, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) throws Throwable {
        boolean z11;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        n0 n0Var2;
        int i14;
        p0 p0Var2;
        int i15;
        String str2;
        androidx.compose.ui.g0 g0Var3;
        n0 n0Var3;
        p0 p0Var3;
        o7 o7VarC0;
        int i16;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1448730565);
        if ((i10 & 6) == 0) {
            z11 = z10;
            i12 = (h0VarA0.P(z11) ? 4 : 2) | i10;
        } else {
            z11 = z10;
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    n0Var2 = n0Var;
                    i12 |= h0VarA0.M(n0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        p0Var2 = p0Var;
                        i12 |= h0VarA0.M(p0Var2) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            i12 |= h0VarA0.M(str) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                        }
                        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                            if (i17 != 0) {
                                g0Var4 = androidx.compose.ui.g0.O;
                                i16 = i15;
                            } else {
                                i16 = i15;
                                g0Var4 = g0Var2;
                            }
                            n0 n0VarC = i13 != 0 ? l0.p(null, 0.0f, 3, null).c(l0.l(null, null, false, null, 15, null)) : n0Var2;
                            p0 p0VarD = i14 != 0 ? l0.B(null, null, false, null, 15, null).d(l0.r(null, 0.0f, 3, null)) : p0Var2;
                            String str3 = i16 != 0 ? "AnimatedVisibility" : str;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1448730565, i12, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                            }
                            n3 n3VarI = y3.I(Boolean.valueOf(z11), str3, h0VarA0, (i12 & 14) | ((i12 >> 9) & org.objectweb.asm.w.Y1), 0);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = d.f7477b;
                                h0VarA0.h0(objR0);
                            }
                            Function1 function1 = (Function1) objR0;
                            int i18 = i12 << 3;
                            k(n3VarI, function1, g0Var4, n0VarC, p0VarD, function3, h0VarA0, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i12 & org.objectweb.asm.w.f117652d));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            str2 = str3;
                            g0Var3 = g0Var4;
                            n0Var3 = n0VarC;
                            p0Var3 = p0VarD;
                        } else {
                            h0VarA0.E();
                            str2 = str;
                            g0Var3 = g0Var2;
                            n0Var3 = n0Var2;
                            p0Var3 = p0Var2;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new i(z11, g0Var3, n0Var3, p0Var3, str2, function3, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    if ((196608 & i10) == 0) {
                    }
                    if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                p0Var2 = p0Var;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((196608 & i10) == 0) {
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            n0Var2 = n0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            p0Var2 = p0Var;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        n0Var2 = n0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        p0Var2 = p0Var;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 39458, key = 1706321816, startOffset = 38491)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final <T> void k(@qd.l n3<T> n3Var, @qd.l Function1<? super T, Boolean> function1, @qd.l androidx.compose.ui.g0 g0Var, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l Function3<? super androidx.compose.animation.q, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
        int i11;
        p0 p0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1706321816);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(n3Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(n0Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            p0Var2 = p0Var;
            i11 |= h0VarA0.M(p0Var2) ? 16384 : 8192;
        } else {
            p0Var2 = p0Var;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i11 |= h0VarA0.t0(function3) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1706321816, i11, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:678)");
            }
            int i12 = i11 & org.objectweb.asm.w.Y1;
            int i13 = i11 & 14;
            boolean z10 = (i12 == 32) | (i13 == 4);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new q(function1, n3Var);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.v0.a(g0Var, (Function3) objR0);
            Object objR02 = h0VarA0.r0();
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = r.f7546b;
                h0VarA0.h0(objR02);
            }
            a(n3Var, function1, g0VarA, n0Var, p0Var2, (Function2) objR02, null, function3, h0VarA0, i12 | 196608 | i13 | (i11 & 7168) | (57344 & i11) | ((i11 << 6) & 29360128), 64);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new s(n3Var, function1, g0Var, n0Var, p0Var, function3, i10));
        }
    }

    public static final Function2 l(d9 d9Var) {
        return (Function2) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(n3<i0> n3Var) {
        Object objP = n3Var.p();
        i0 i0Var = i0.PostExit;
        return objP == i0Var && n3Var.y() == i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 46350, key = 361571134, startOffset = 45365)
    @androidx.compose.runtime.q
    private static final <T> i0 o(n3<T> n3Var, Function1<? super T, Boolean> function1, T t10, androidx.compose.runtime.h0 h0Var, int i10) {
        i0 i0Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(361571134, i10, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:848)");
        }
        h0Var.v0(-422486745, n3Var);
        if (n3Var.E()) {
            h0Var.N(-212166497);
            h0Var.J();
            i0Var = function1.invoke(t10).booleanValue() ? i0.Visible : function1.invoke((Object) n3Var.p()).booleanValue() ? i0.PostExit : i0.PreEnter;
        } else {
            h0Var.N(-211892364);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = y8.g(Boolean.FALSE, null, 2, null);
                h0Var.h0(objR0);
            }
            e5 e5Var = (e5) objR0;
            if (function1.invoke((Object) n3Var.p()).booleanValue()) {
                e5Var.setValue(Boolean.TRUE);
            }
            i0Var = function1.invoke(t10).booleanValue() ? i0.Visible : ((Boolean) e5Var.getValue()).booleanValue() ? i0.PostExit : i0.PreEnter;
            h0Var.J();
        }
        h0Var.E0();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return i0Var;
    }
}