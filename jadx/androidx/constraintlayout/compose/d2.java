package androidx.constraintlayout.compose;

import android.os.Build;
import android.view.View;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.d5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.e8;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u007f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u001e\b\u0004\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001au\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u001e\b\u0004\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u008d\u0001\u0010\"\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\n\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010 2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u001e\b\u0004\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a¤\u0001\u0010)\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010 2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u000e\u001a\u00020\r2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u0084\u0001\u0010+\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u000e\u001a\u00020\r2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a¥\u0001\u00103\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020/2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u000e\u001a\u00020\r2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0001¢\u0006\u0004\b3\u00104\u001ac\u0010>\u001a\u00020=2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u0011052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u00002\u0006\u0010\b\u001a\u0002082\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b>\u0010?\u001a!\u0010@\u001a\u00020\u00112\u0006\u0010:\u001a\u0002092\b\u0010.\u001a\u0004\u0018\u00010-H\u0001¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010B\u001a\u0002092\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\bB\u0010C\u001a;\u0010E\u001a\u00020\u0005*\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0006\u0010D\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020/H\u0001¢\u0006\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0002\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010G\u001a\u00020/8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/constraintlayout/compose/a0;", "start", "end", "", "progress", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/constraintlayout/compose/d3;", "transition", "Landroidx/constraintlayout/compose/h0;", "debugFlags", "", "optimizationLevel", "Landroidx/constraintlayout/compose/c1;", "invalidationStrategy", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/e2;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;FLandroidx/compose/ui/g0;Landroidx/constraintlayout/compose/d3;IILandroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/constraintlayout/compose/i2;", "motionScene", "", "transitionName", "a", "(Landroidx/constraintlayout/compose/i2;FLandroidx/compose/ui/g0;Ljava/lang/String;IILandroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "constraintSetName", "Landroidx/compose/animation/core/n;", "animationSpec", "Lkotlin/Function0;", "finishedAnimationListener", "c", "(Landroidx/constraintlayout/compose/i2;Ljava/lang/String;Landroidx/compose/animation/core/n;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;IILandroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/runtime/e5;", "contentTracker", "Landroidx/compose/ui/node/h2;", "Landroidx/constraintlayout/compose/o;", "compositionSource", "f", "(Landroidx/constraintlayout/compose/i2;Ljava/lang/String;Landroidx/compose/animation/core/n;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/e5;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "e", "(Landroidx/constraintlayout/compose/i2;FLjava/lang/String;IILandroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "Landroidx/constraintlayout/compose/o1;", "informationReceiver", "", "showBounds", "showPaths", "showKeyPositions", "d", "(Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/d3;FLandroidx/constraintlayout/compose/o1;IZZZLandroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/runtime/d9;", "constraintSetStart", "constraintSetEnd", "Landroidx/constraintlayout/compose/f3;", "Landroidx/compose/runtime/b5;", "motionProgress", "Landroidx/constraintlayout/compose/g2;", "measurer", "Landroidx/compose/ui/layout/f1;", "v", "(Landroidx/compose/runtime/d9;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Landroidx/compose/runtime/b5;Landroidx/constraintlayout/compose/g2;ILandroidx/constraintlayout/compose/c1;)Landroidx/compose/ui/layout/f1;", "m", "(Landroidx/compose/runtime/b5;Landroidx/constraintlayout/compose/o1;Landroidx/compose/runtime/h0;I)V", "t", "(FLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/b5;", "scaleFactor", "u", "(Landroidx/compose/ui/g0;Landroidx/constraintlayout/compose/g2;FZZZ)Landroidx/compose/ui/g0;", "animateToEnd", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1651:1\n1225#2,6:1652\n1225#2,3:1658\n1228#2,3:1662\n1225#2,6:1665\n1225#2,6:1671\n1225#2,6:1677\n1225#2,6:1683\n1225#2,6:1689\n1225#2,6:1695\n1225#2,6:1701\n1225#2,6:1707\n1225#2,6:1713\n1225#2,6:1719\n1225#2,6:1725\n1225#2,6:1731\n1225#2,6:1737\n1225#2,6:1743\n1225#2,6:1749\n1225#2,6:1755\n1225#2,6:1761\n1225#2,6:1767\n1225#2,6:1773\n1225#2,6:1779\n1225#2,6:1787\n1225#2,6:1793\n1225#2,6:1799\n1225#2,6:1805\n1225#2,6:1812\n1225#2,6:1818\n1225#2,6:1824\n1225#2,6:1830\n1#3:1661\n77#4:1785\n77#4:1786\n77#4:1811\n81#5:1836\n107#5,2:1837\n81#5:1839\n107#5,2:1840\n81#5:1842\n107#5,2:1843\n*S KotlinDebug\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt\n*L\n146#1:1652,6\n147#1:1658,3\n147#1:1662,3\n256#1:1665,6\n257#1:1671,6\n382#1:1677,6\n383#1:1683,6\n435#1:1689,6\n438#1:1695,6\n443#1:1701,6\n448#1:1707,6\n457#1:1713,6\n458#1:1719,6\n461#1:1725,6\n465#1:1731,6\n467#1:1737,6\n469#1:1743,6\n472#1:1749,6\n474#1:1755,6\n526#1:1761,6\n529#1:1767,6\n534#1:1773,6\n582#1:1779,6\n593#1:1787,6\n594#1:1793,6\n596#1:1799,6\n609#1:1805,6\n676#1:1812,6\n1028#1:1818,6\n1048#1:1824,6\n1049#1:1830,6\n591#1:1785\n592#1:1786\n655#1:1811\n457#1:1836\n457#1:1837,2\n458#1:1839\n458#1:1840,2\n467#1:1842\n467#1:1843,2\n*E\n"})
public final class d2 {

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/constraintlayout/compose/e2;", "", "d", "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function3<e2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1 f37823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37824d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37825e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(e5<Unit> e5Var, c1 c1Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            super(3);
            this.f37822b = e5Var;
            this.f37823c = c1Var;
            this.f37824d = h2Var;
            this.f37825e = function3;
        }

        @androidx.compose.runtime.q
        public final void d(e2 e2Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(284503157, i10, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:154)");
            }
            this.f37822b.setValue(Unit.f107790a);
            if (this.f37823c.d() == null && this.f37824d.a() == androidx.constraintlayout.compose.o.Unknown) {
                this.f37824d.b(androidx.constraintlayout.compose.o.Content);
            }
            this.f37825e.r(e2Var, h0Var, Integer.valueOf(i10 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(e2 e2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(e2Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/constraintlayout/compose/e2;", "", "d", "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function3<e2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1 f37827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37829e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(e5<Unit> e5Var, c1 c1Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            super(3);
            this.f37826b = e5Var;
            this.f37827c = c1Var;
            this.f37828d = h2Var;
            this.f37829e = function3;
        }

        @androidx.compose.runtime.q
        public final void d(e2 e2Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-23317463, i10, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:264)");
            }
            this.f37826b.setValue(Unit.f107790a);
            if (this.f37827c.d() == null && this.f37828d.a() == androidx.constraintlayout.compose.o.Unknown) {
                this.f37828d.b(androidx.constraintlayout.compose.o.Content);
            }
            this.f37829e.r(e2Var, h0Var, Integer.valueOf(i10 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(e2 e2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(e2Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/constraintlayout/compose/e2;", "", "d", "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function3<e2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1 f37831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37833e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(e5<Unit> e5Var, c1 c1Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            super(3);
            this.f37830b = e5Var;
            this.f37831c = c1Var;
            this.f37832d = h2Var;
            this.f37833e = function3;
        }

        @androidx.compose.runtime.q
        public final void d(e2 e2Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1064705982, i10, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:390)");
            }
            this.f37830b.setValue(Unit.f107790a);
            if (this.f37831c.d() == null && this.f37832d.a() == androidx.constraintlayout.compose.o.Unknown) {
                this.f37832d.b(androidx.constraintlayout.compose.o.Content);
            }
            this.f37833e.r(e2Var, h0Var, Integer.valueOf(i10 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(e2 e2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(e2Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e2 f37835c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, e2 e2Var) {
            super(2);
            this.f37834b = function3;
            this.f37835c = e2Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1008059664, i10, -1, "androidx.constraintlayout.compose.MotionLayoutCore.<anonymous> (MotionLayout.kt:677)");
            }
            this.f37834b.r(this.f37835c, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class e extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f37836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a0 f37837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d3 f37838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f37839e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ o1 f37840f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f37841g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f37842h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f37843i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f37844j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f37845k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37846l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37847m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ c1 f37848n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37849o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f37850p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f37851q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(a0 a0Var, a0 a0Var2, d3 d3Var, float f10, o1 o1Var, int i10, boolean z10, boolean z11, boolean z12, androidx.compose.ui.g0 g0Var, e5<Unit> e5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, c1 c1Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i11, int i12) {
            super(2);
            this.f37836b = a0Var;
            this.f37837c = a0Var2;
            this.f37838d = d3Var;
            this.f37839e = f10;
            this.f37840f = o1Var;
            this.f37841g = i10;
            this.f37842h = z10;
            this.f37843i = z11;
            this.f37844j = z12;
            this.f37845k = g0Var;
            this.f37846l = e5Var;
            this.f37847m = h2Var;
            this.f37848n = c1Var;
            this.f37849o = function3;
            this.f37850p = i11;
            this.f37851q = i12;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.d(this.f37836b, this.f37837c, this.f37838d, this.f37839e, this.f37840f, this.f37841g, this.f37842h, this.f37843i, this.f37844j, this.f37845k, this.f37846l, this.f37847m, this.f37848n, this.f37849o, h0Var, n6.a(this.f37850p | 1), n6.a(this.f37851q));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class f extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2 f37852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f37854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f37855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37856f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f37857g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f37858h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37859i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37860j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ c1 f37861k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37862l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f37863m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f37864n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f37865o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(i2 i2Var, String str, androidx.compose.animation.core.n<Float> nVar, androidx.compose.ui.g0 g0Var, Function0<Unit> function0, int i10, int i11, e5<Unit> e5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, c1 c1Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i12, int i13, int i14) {
            super(2);
            this.f37852b = i2Var;
            this.f37853c = str;
            this.f37854d = nVar;
            this.f37855e = g0Var;
            this.f37856f = function0;
            this.f37857g = i10;
            this.f37858h = i11;
            this.f37859i = e5Var;
            this.f37860j = h2Var;
            this.f37861k = c1Var;
            this.f37862l = function3;
            this.f37863m = i12;
            this.f37864n = i13;
            this.f37865o = i14;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.f(this.f37852b, this.f37853c, this.f37854d, this.f37855e, this.f37856f, this.f37857g, this.f37858h, this.f37859i, this.f37860j, this.f37861k, this.f37862l, h0Var, n6.a(this.f37863m | 1), n6.a(this.f37864n), this.f37865o);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    static final class g extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<a0> f37866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a0 f37867c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(kotlinx.coroutines.channels.p<a0> pVar, a0 a0Var) {
            super(0);
            this.f37866b = pVar;
            this.f37867c = a0Var;
        }

        public final void d() {
            this.f37866b.n(this.f37867c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$3$1", f = "MotionLayout.kt", i = {}, l = {475, 485}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f37869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<a0> f37870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f37871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f37872e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37873f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f37874g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e5<a0> f37875h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e5<a0> f37876i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(kotlinx.coroutines.channels.p<a0> pVar, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, androidx.compose.animation.core.n<Float> nVar, Function0<Unit> function0, e5<Boolean> e5Var, e5<a0> e5Var2, e5<a0> e5Var3, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f37870c = pVar;
            this.f37871d = cVar;
            this.f37872e = nVar;
            this.f37873f = function0;
            this.f37874g = e5Var;
            this.f37875h = e5Var2;
            this.f37876i = e5Var3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f37870c, this.f37871d, this.f37872e, this.f37873f, this.f37874g, this.f37875h, this.f37876i, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025 A[PHI: r0 r1
          0x0025: PHI (r0v3 kotlinx.coroutines.channels.r<androidx.constraintlayout.compose.a0>) = 
          (r0v14 kotlinx.coroutines.channels.r<androidx.constraintlayout.compose.a0>)
          (r0v17 kotlinx.coroutines.channels.r<androidx.constraintlayout.compose.a0>)
         binds: [B:13:0x0038, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
          0x0025: PHI (r1v0 java.lang.Object) = (r1v12 java.lang.Object), (r1v15 java.lang.Object) binds: [B:13:0x0038, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b3 -> B:39:0x00b4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c7 -> B:12:0x0030). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.r<a0> it;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37869b;
            if (i10 == 0) {
                ResultKt.n(obj);
                it = this.f37870c.iterator();
                this.f37868a = it;
                this.f37869b = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kotlinx.coroutines.channels.r) this.f37868a;
                ResultKt.n(obj);
                d2.l(this.f37874g, !d2.k(r1));
                Function0<Unit> function0 = this.f37873f;
                if (function0 != null) {
                    function0.invoke();
                }
                this.f37868a = it;
                this.f37869b = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                    kotlinx.coroutines.channels.r<a0> rVar = it;
                    if (((Boolean) objC).booleanValue()) {
                        return Unit.f107790a;
                    }
                    a0 next = rVar.next();
                    a0 a0Var = (a0) kotlinx.coroutines.channels.t.h(this.f37870c.B());
                    if (a0Var != null) {
                        next = a0Var;
                    }
                    float f10 = d2.k(this.f37874g) ? 1.0f : 0.0f;
                    if (Intrinsics.g(next, d2.k(this.f37874g) ? (a0) this.f37875h.getValue() : (a0) this.f37876i.getValue())) {
                        it = rVar;
                        this.f37868a = it;
                        this.f37869b = 1;
                        objC = it.c(this);
                        if (objC != coroutineSingletons) {
                        }
                    } else {
                        if (d2.k(this.f37874g)) {
                            this.f37876i.setValue(next);
                        } else {
                            this.f37875h.setValue(next);
                        }
                        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f37871d;
                        Float f11 = new Float(f10);
                        androidx.compose.animation.core.n<Float> nVar = this.f37872e;
                        this.f37868a = rVar;
                        this.f37869b = 2;
                        if (androidx.compose.animation.core.c.i(cVar, f11, nVar, null, null, this, 12, null) != coroutineSingletons) {
                            it = rVar;
                            d2.l(this.f37874g, !d2.k(r1));
                            Function0<Unit> function02 = this.f37873f;
                            if (function02 != null) {
                            }
                            this.f37868a = it;
                            this.f37869b = 1;
                            objC = it.c(this);
                            if (objC != coroutineSingletons) {
                            }
                        }
                    }
                }
                return coroutineSingletons;
            }
            it = (kotlinx.coroutines.channels.r) this.f37868a;
            ResultKt.n(obj);
            objC = obj;
            kotlinx.coroutines.channels.r<a0> rVar2 = it;
            if (((Boolean) objC).booleanValue()) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class i extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2 f37877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f37879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f37880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f37882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f37883h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37884i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37885j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ c1 f37886k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37887l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f37888m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f37889n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f37890o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(i2 i2Var, String str, androidx.compose.animation.core.n<Float> nVar, androidx.compose.ui.g0 g0Var, Function0<Unit> function0, int i10, int i11, e5<Unit> e5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, c1 c1Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i12, int i13, int i14) {
            super(2);
            this.f37877b = i2Var;
            this.f37878c = str;
            this.f37879d = nVar;
            this.f37880e = g0Var;
            this.f37881f = function0;
            this.f37882g = i10;
            this.f37883h = i11;
            this.f37884i = e5Var;
            this.f37885j = h2Var;
            this.f37886k = c1Var;
            this.f37887l = function3;
            this.f37888m = i12;
            this.f37889n = i13;
            this.f37890o = i14;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.f(this.f37877b, this.f37878c, this.f37879d, this.f37880e, this.f37881f, this.f37882g, this.f37883h, this.f37884i, this.f37885j, this.f37886k, this.f37887l, h0Var, n6.a(this.f37888m | 1), n6.a(this.f37889n), this.f37890o);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class j extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2 f37891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f37892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f37893d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37894e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37895f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f37896g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37897h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37898i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ c1 f37899j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37900k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f37901l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(i2 i2Var, float f10, String str, int i10, int i11, androidx.compose.ui.g0 g0Var, e5<Unit> e5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, c1 c1Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i12) {
            super(2);
            this.f37891b = i2Var;
            this.f37892c = f10;
            this.f37893d = str;
            this.f37894e = i10;
            this.f37895f = i11;
            this.f37896g = g0Var;
            this.f37897h = e5Var;
            this.f37898i = h2Var;
            this.f37899j = c1Var;
            this.f37900k = function3;
            this.f37901l = i12;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.e(this.f37891b, this.f37892c, this.f37893d, this.f37894e, this.f37895f, this.f37896g, this.f37897h, this.f37898i, this.f37899j, this.f37900k, h0Var, n6.a(this.f37901l | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class k extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2 f37902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f37903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f37904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f37907g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37908h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37909i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ c1 f37910j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function3<e2, androidx.compose.runtime.h0, Integer, Unit> f37911k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f37912l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(i2 i2Var, float f10, String str, int i10, int i11, androidx.compose.ui.g0 g0Var, e5<Unit> e5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, c1 c1Var, Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, int i12) {
            super(2);
            this.f37902b = i2Var;
            this.f37903c = f10;
            this.f37904d = str;
            this.f37905e = i10;
            this.f37906f = i11;
            this.f37907g = g0Var;
            this.f37908h = e5Var;
            this.f37909i = h2Var;
            this.f37910j = c1Var;
            this.f37911k = function3;
            this.f37912l = i12;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.e(this.f37902b, this.f37903c, this.f37904d, this.f37905e, this.f37906f, this.f37907g, this.f37908h, this.f37909i, this.f37910j, this.f37911k, h0Var, n6.a(this.f37912l | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0})
    static final class l extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f37913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37914c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(e5<Unit> e5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var) {
            super(1);
            this.f37913b = e5Var;
            this.f37914c = h2Var;
        }

        public final void d(Object obj) {
            this.f37913b.setValue(Unit.f107790a);
            if (this.f37914c.a() == androidx.constraintlayout.compose.o.Unknown) {
                this.f37914c.b(androidx.constraintlayout.compose.o.Content);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            d(obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {1, 8, 0})
    static final class m extends Lambda implements Function1<androidx.compose.ui.semantics.k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f37915b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(g2 g2Var) {
            super(1);
            this.f37915b = g2Var;
        }

        public final void d(androidx.compose.ui.semantics.k0 k0Var) {
            c3.m(k0Var, this.f37915b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.semantics.k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class n extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b5 f37916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o1 f37917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37918d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(b5 b5Var, o1 o1Var, int i10) {
            super(2);
            this.f37916b = b5Var;
            this.f37917c = o1Var;
            this.f37918d = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.m(this.f37916b, this.f37917c, h0Var, n6.a(this.f37918d | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class o extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b5 f37919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o1 f37920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37921d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(b5 b5Var, o1 o1Var, int i10) {
            super(2);
            this.f37919b = b5Var;
            this.f37920c = o1Var;
            this.f37921d = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            d2.m(this.f37919b, this.f37920c, h0Var, n6.a(this.f37921d | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {1, 8, 0})
    static final class p extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f37922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f37923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f37924d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f37925e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(g2 g2Var, boolean z10, boolean z11, boolean z12) {
            super(1);
            this.f37922b = g2Var;
            this.f37923c = z10;
            this.f37924d = z11;
            this.f37925e = z12;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            this.f37922b.z(fVar, this.f37923c, this.f37924d, this.f37925e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {1, 8, 0})
    static final class q implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d9<Unit> f37926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f37927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a0 f37928c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0 f37929d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f3 f37930e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37931f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b5 f37932g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f37933h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ c1 f37934i;

        /* JADX INFO: compiled from: MotionLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt$motionLayoutMeasurePolicy$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1651:1\n1#2:1652\n*E\n"})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g2 f37935b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<androidx.compose.ui.layout.e1> f37936c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> f37937d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(g2 g2Var, List<? extends androidx.compose.ui.layout.e1> list, Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map) {
                super(1);
                this.f37935b = g2Var;
                this.f37936c = list;
                this.f37937d = map;
            }

            public final void d(t2.a aVar) {
                this.f37935b.r(aVar, this.f37936c, this.f37937d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        q(d9<Unit> d9Var, g2 g2Var, a0 a0Var, a0 a0Var2, f3 f3Var, int i10, b5 b5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, c1 c1Var) {
            this.f37926a = d9Var;
            this.f37927b = g2Var;
            this.f37928c = a0Var;
            this.f37929d = a0Var2;
            this.f37930e = f3Var;
            this.f37931f = i10;
            this.f37932g = b5Var;
            this.f37933h = h2Var;
            this.f37934i = c1Var;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f37926a.getValue();
            g2 g2Var = this.f37927b;
            androidx.compose.ui.unit.x layoutDirection = h1Var.getLayoutDirection();
            a0 a0Var = this.f37928c;
            a0 a0Var2 = this.f37929d;
            f3 f3Var = this.f37930e;
            int i10 = this.f37931f;
            float fD = this.f37932g.d();
            androidx.constraintlayout.compose.o oVar = (androidx.constraintlayout.compose.o) this.f37933h.a();
            if (oVar == null) {
                oVar = androidx.constraintlayout.compose.o.Unknown;
            }
            long jM = g2Var.M(j10, layoutDirection, a0Var, a0Var2, f3Var, list, linkedHashMap, i10, fD, oVar, this.f37934i.e());
            this.f37933h.b(androidx.constraintlayout.compose.o.Unknown);
            return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jM >> 32), (int) (jM & 4294967295L), null, new a(this.f37927b, list, linkedHashMap), 4, null);
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @s0
    @androidx.compose.runtime.q
    public static final void a(@qd.l i2 i2Var, float f10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m String str, int i10, int i11, @qd.m c1 c1Var, @qd.l Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        int i14;
        c1 c1VarA;
        if ((i13 & 4) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        androidx.compose.ui.g0 g0Var2 = g0Var;
        if ((i13 & 8) != 0) {
            str = "default";
        }
        String str2 = str;
        if ((i13 & 16) != 0) {
            h0.f38025b.getClass();
            i14 = h0.f38029f;
        } else {
            i14 = i10;
        }
        int i15 = (i13 & 32) != 0 ? 257 : i11;
        if ((i13 & 64) != 0) {
            c1.f37661e.getClass();
            c1VarA = c1.a();
        } else {
            c1VarA = c1Var;
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = t8.k(Unit.f107790a, t8.o());
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        Object objR02 = h0Var.r0();
        Object obj = objR02;
        if (objR02 == aVar.a()) {
            androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
            h2Var.b(androidx.constraintlayout.compose.o.Unknown);
            h0Var.h0(h2Var);
            obj = h2Var;
        }
        androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj;
        e(i2Var, f10, str2, i15, i14, g0Var2, e5Var, h2Var2, c1VarA, androidx.compose.runtime.internal.a0.e(-23317463, true, new b(e5Var, c1VarA, h2Var2, function3), h0Var, 54), h0Var, (i12 & 14) | 806879232 | (i12 & org.objectweb.asm.w.Y1) | ((i12 >> 3) & 896) | ((i12 >> 6) & 7168) | (i12 & 57344) | ((i12 << 9) & org.objectweb.asm.w.f117652d) | (androidx.compose.ui.node.h2.f34609b << 21) | (234881024 & (i12 << 6)));
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @s0
    @androidx.compose.runtime.q
    public static final void b(@qd.l a0 a0Var, @qd.l a0 a0Var2, float f10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m d3 d3Var, int i10, int i11, @qd.m c1 c1Var, @qd.l Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        int i14;
        c1 c1VarA;
        androidx.compose.ui.g0 g0Var2 = (i13 & 8) != 0 ? androidx.compose.ui.g0.O : g0Var;
        d3 d3Var2 = (i13 & 16) != 0 ? null : d3Var;
        if ((i13 & 32) != 0) {
            h0.f38025b.getClass();
            i14 = h0.f38029f;
        } else {
            i14 = i10;
        }
        int i15 = (i13 & 64) != 0 ? 257 : i11;
        if ((i13 & 128) != 0) {
            c1.f37661e.getClass();
            c1VarA = c1.a();
        } else {
            c1VarA = c1Var;
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = t8.k(Unit.f107790a, t8.o());
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        Object objR02 = h0Var.r0();
        Object obj = objR02;
        if (objR02 == aVar.a()) {
            androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
            h2Var.b(androidx.constraintlayout.compose.o.Unknown);
            h0Var.h0(h2Var);
            obj = h2Var;
        }
        androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj;
        d(a0Var, a0Var2, d3Var2, f10, null, i15, h0.i(i14), h0.k(i14), h0.j(i14), g0Var2, e5Var, h2Var2, c1VarA, androidx.compose.runtime.internal.a0.e(284503157, true, new a(e5Var, c1VarA, h2Var2, function3), h0Var, 54), h0Var, (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | ((i12 >> 6) & 896) | ((i12 << 3) & 7168) | ((i12 >> 3) & org.objectweb.asm.w.f117652d) | ((i12 << 18) & androidx.media3.common.z.J), (androidx.compose.ui.node.h2.f34609b << 3) | 3078 | ((i12 >> 15) & 896));
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @s0
    @androidx.compose.runtime.q
    public static final void c(@qd.l i2 i2Var, @qd.m String str, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function0<Unit> function0, int i10, int i11, @qd.m c1 c1Var, @qd.l Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        int i14;
        c1 c1VarA;
        androidx.compose.ui.g0 g0Var2 = (i13 & 8) != 0 ? androidx.compose.ui.g0.O : g0Var;
        Function0<Unit> function02 = (i13 & 16) != 0 ? null : function0;
        if ((i13 & 32) != 0) {
            h0.f38025b.getClass();
            i14 = h0.f38029f;
        } else {
            i14 = i10;
        }
        int i15 = (i13 & 64) != 0 ? 257 : i11;
        if ((i13 & 128) != 0) {
            c1.f37661e.getClass();
            c1VarA = c1.a();
        } else {
            c1VarA = c1Var;
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = t8.k(Unit.f107790a, t8.o());
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        Object objR02 = h0Var.r0();
        Object obj = objR02;
        if (objR02 == aVar.a()) {
            androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
            h2Var.b(androidx.constraintlayout.compose.o.Unknown);
            h0Var.h0(h2Var);
            obj = h2Var;
        }
        androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj;
        f(i2Var, str, nVar, g0Var2, function02, i14, i15, e5Var, h2Var2, c1VarA, androidx.compose.runtime.internal.a0.e(1064705982, true, new c(e5Var, c1VarA, h2Var2, function3), h0Var, 54), h0Var, (i12 & 14) | 12582912 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (androidx.compose.ui.node.h2.f34609b << 24) | ((i12 << 6) & androidx.media3.common.z.J), 6, 0);
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @s0
    @androidx.compose.runtime.q
    @PublishedApi
    public static final void d(@qd.l a0 a0Var, @qd.l a0 a0Var2, @qd.m d3 d3Var, float f10, @qd.m o1 o1Var, int i10, boolean z10, boolean z11, boolean z12, @qd.l androidx.compose.ui.g0 g0Var, @qd.l e5<Unit> e5Var, @qd.l androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, @qd.l c1 c1Var, @qd.l Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        a0 a0Var3;
        int i13;
        a0 a0Var4;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        boolean z13;
        boolean z14;
        boolean z15;
        d3 d3Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-657259923);
        if ((i11 & 6) == 0) {
            a0Var3 = a0Var;
            i13 = (h0VarA0.M(a0Var3) ? 4 : 2) | i11;
        } else {
            a0Var3 = a0Var;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            a0Var4 = a0Var2;
            i13 |= h0VarA0.M(a0Var4) ? 32 : 16;
        } else {
            a0Var4 = a0Var2;
        }
        if ((i11 & i5.R0) == 0) {
            i13 |= h0VarA0.M(d3Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.R(f10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= (32768 & i11) == 0 ? h0VarA0.M(o1Var) : h0VarA0.t0(o1Var) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= h0VarA0.T(i10) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= h0VarA0.P(z10) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= h0VarA0.P(z11) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= h0VarA0.P(z12) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.M(g0Var) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.M(e5Var) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= (i12 & 64) == 0 ? h0VarA0.M(h2Var) : h0VarA0.t0(h2Var) ? 32 : 16;
        }
        if ((i12 & i5.R0) == 0) {
            i14 |= h0VarA0.t0(c1Var) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        int i15 = i14;
        if ((i13 & 306783379) == 306783378 && (i15 & 1171) == 1170 && h0VarA0.n()) {
            h0VarA0.E();
            h0Var2 = h0VarA0;
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-657259923, i13, i15, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:577)");
            }
            int i16 = i13 >> 9;
            b5 b5VarT = t(f10, h0VarA0, i16 & 14);
            f3 f3Var = d3Var instanceof f3 ? (f3) d3Var : null;
            if (f3Var == null) {
                f3.f37989b.getClass();
                f3Var = f3.f37991d;
            }
            f3 f3Var2 = f3Var;
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = e8.b(0L);
                h0VarA0.h0(objR0);
            }
            d5 d5Var = (d5) objR0;
            d5Var.j();
            if (o1Var != null) {
                o1Var.D(d5Var);
            }
            m(b5VarT, o1Var, h0VarA0, i16 & org.objectweb.asm.w.Y1);
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = new g2(eVar);
                h0VarA0.h0(objR02);
            }
            g2 g2Var = (g2) objR02;
            Object objR03 = h0VarA0.r0();
            if (objR03 == aVar.a()) {
                objR03 = new e2(g2Var, b5VarT);
                h0VarA0.h0(objR03);
            }
            e2 e2Var = (e2) objR03;
            boolean z16 = ((i13 & 14) == 4) | ((i13 & org.objectweb.asm.w.Y1) == 32) | ((i13 & 896) == 256);
            Object objR04 = h0VarA0.r0();
            if (z16 || objR04 == aVar.a()) {
                g2Var.J(a0Var3, a0Var4, xVar, f3Var2, b5VarT.d());
                objR04 = Boolean.TRUE;
                h0VarA0.h0(objR04);
            }
            ((Boolean) objR04).getClass();
            h0VarA0.N(-487863565);
            if (c1Var.d() != null) {
                m.a aVar2 = androidx.compose.runtime.snapshots.m.f31262e;
                boolean z17 = ((i15 & 14) == 4) | ((i15 & org.objectweb.asm.w.Y1) == 32 || ((i15 & 64) != 0 && h0VarA0.t0(h2Var)));
                Object objR05 = h0VarA0.r0();
                if (z17 || objR05 == aVar.a()) {
                    objR05 = new l(e5Var, h2Var);
                    h0VarA0.h0(objR05);
                }
                m.a.p(aVar2, (Function1) objR05, null, c1Var.d(), 2, null);
            }
            h0VarA0.J();
            h0Var2 = h0VarA0;
            q qVar = new q(e5Var, g2Var, a0Var, a0Var2, f3Var2, i10, b5VarT, h2Var, c1Var);
            g2Var.d(o1Var);
            b2 b2VarB = o1Var != null ? o1Var.b() : null;
            float fH = g2Var.h();
            if (b2VarB == null || b2VarB == b2.UNKNOWN) {
                z13 = z10;
                z14 = z11;
                z15 = z12;
            } else {
                z13 = b2VarB == b2.SHOW_ALL;
                z14 = z13;
                z15 = z14;
            }
            h0Var2.N(-487805395);
            boolean z18 = Build.VERSION.SDK_INT >= 30 && androidx.constraintlayout.compose.b.a((View) h0Var2.f0(AndroidCompositionLocals_androidKt.i()));
            h0Var2.J();
            androidx.compose.ui.g0 g0VarU = u(g0Var, g2Var, fH, z18 ? true : z13, z14, z15);
            if (d3Var == null) {
                f3.f37989b.getClass();
                d3Var2 = f3.f37991d;
            } else {
                d3Var2 = d3Var;
            }
            androidx.compose.ui.g0 g0VarC = y1.c(g0VarU, d3Var2, b5VarT, g2Var);
            boolean zT0 = h0Var2.t0(g2Var);
            Object objR06 = h0Var2.r0();
            if (zT0 || objR06 == aVar.a()) {
                objR06 = new m(g2Var);
                h0Var2.h0(objR06);
            }
            androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0VarC, false, (Function1) objR06, 1, null), androidx.compose.runtime.internal.a0.e(1008059664, true, new d(function3, e2Var), h0Var2, 54), qVar, h0Var2, 48, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new e(a0Var, a0Var2, d3Var, f10, o1Var, i10, z10, z11, z12, g0Var, e5Var, h2Var, c1Var, function3, i11, i12));
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @s0
    @androidx.compose.runtime.q
    @PublishedApi
    public static final void e(@qd.l i2 i2Var, float f10, @qd.l String str, int i10, int i11, @qd.l androidx.compose.ui.g0 g0Var, @qd.l e5<Unit> e5Var, @qd.l androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, @qd.l c1 c1Var, @qd.l Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i12) {
        int i13;
        float f11;
        int i14;
        int i15;
        Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1160212844);
        if ((i12 & 6) == 0) {
            i13 = (h0VarA0.M(i2Var) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            f11 = f10;
            i13 |= h0VarA0.R(f11) ? 32 : 16;
        } else {
            f11 = f10;
        }
        if ((i12 & i5.R0) == 0) {
            i13 |= h0VarA0.M(str) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 = i10;
            i13 |= h0VarA0.T(i14) ? 2048 : 1024;
        } else {
            i14 = i10;
        }
        if ((i12 & 24576) == 0) {
            i15 = i11;
            i13 |= h0VarA0.T(i15) ? 16384 : 8192;
        } else {
            i15 = i11;
        }
        if ((196608 & i12) == 0) {
            i13 |= h0VarA0.M(g0Var) ? 131072 : 65536;
        }
        if ((1572864 & i12) == 0) {
            i13 |= h0VarA0.M(e5Var) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i13 |= (16777216 & i12) == 0 ? h0VarA0.M(h2Var) : h0VarA0.t0(h2Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            i13 |= h0VarA0.t0(c1Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i12) == 0) {
            function32 = function3;
            i13 |= h0VarA0.t0(function32) ? 536870912 : 268435456;
        } else {
            function32 = function3;
        }
        if ((i13 & 306783379) == 306783378 && h0VarA0.n()) {
            h0VarA0.E();
            h0Var2 = h0VarA0;
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1160212844, i13, -1, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:523)");
            }
            int i16 = i13 & 14;
            boolean z10 = ((i13 & 896) == 256) | (i16 == 4);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = i2Var.u(str);
                h0VarA0.h0(objR0);
            }
            d3 d3Var = (d3) objR0;
            boolean zM = (i16 == 4) | h0VarA0.M(d3Var);
            Object objR02 = h0VarA0.r0();
            if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = i2Var.j(d3Var != null ? d3Var.a() : "start");
                h0VarA0.h0(objR02);
            }
            a0 a0Var = (a0) objR02;
            boolean zM2 = (i16 == 4) | h0VarA0.M(d3Var);
            Object objR03 = h0VarA0.r0();
            if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = i2Var.j(d3Var != null ? d3Var.b() : "end");
                h0VarA0.h0(objR03);
            }
            a0 a0Var2 = (a0) objR03;
            if (a0Var == null || a0Var2 == null) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o7 o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new j(i2Var, f10, str, i10, i11, g0Var, e5Var, h2Var, c1Var, function3, i12));
                    return;
                }
                return;
            }
            o1 o1Var = i2Var instanceof o1 ? (o1) i2Var : null;
            h0Var2 = h0VarA0;
            boolean zI = h0.i(i15);
            boolean zK = h0.k(i11);
            boolean zJ = h0.j(i11);
            int i17 = ((i13 << 6) & 465920) | ((i13 << 12) & androidx.media3.common.z.J);
            int i18 = i13 >> 18;
            d(a0Var, a0Var2, d3Var, f11, o1Var, i14, zI, zK, zJ, g0Var, e5Var, h2Var, c1Var, function32, h0Var2, i17, (i18 & 14) | (androidx.compose.ui.node.h2.f34609b << 3) | (i18 & org.objectweb.asm.w.Y1) | (i18 & 896) | (i18 & 7168));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC02 = h0Var2.c0();
        if (o7VarC02 != null) {
            ((m6) o7VarC02).a(new k(i2Var, f10, str, i10, i11, g0Var, e5Var, h2Var, c1Var, function3, i12));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:274:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @s0
    @androidx.compose.runtime.q
    @PublishedApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.l i2 i2Var, @qd.m String str, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function0<Unit> function0, int i10, int i11, @qd.l e5<Unit> e5Var, @qd.l androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, @qd.l c1 c1Var, @qd.l Function3<? super e2, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13, int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        Function0<Unit> function02;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Object objR0;
        h0.a aVar;
        boolean zU;
        Object objR02;
        d3 d3Var;
        boolean zU2;
        Object objR03;
        a0 a0Var;
        boolean zU3;
        Object objR04;
        o7 o7VarC0;
        int i24;
        int i25;
        d3 d3Var2;
        o1 o1Var;
        int i26;
        o1 o1Var2;
        androidx.compose.animation.core.c cVar;
        Function0<Unit> function03;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.ui.g0 g0Var3;
        Function0<Unit> function04;
        int i27;
        Object hVar;
        int i28;
        kotlinx.coroutines.channels.p pVar;
        o7 o7VarC02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1132252061);
        if ((i14 & 1) != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(i2Var) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i14 & 2) != 0) {
            i15 |= 48;
        } else if ((i12 & 48) == 0) {
            i15 |= h0VarA0.M(str) ? 32 : 16;
        }
        if ((i14 & 4) != 0) {
            i15 |= i5.R0;
        } else if ((i12 & i5.R0) == 0) {
            i15 |= h0VarA0.t0(nVar) ? 256 : 128;
        }
        int i29 = i14 & 8;
        if (i29 != 0) {
            i15 |= 3072;
        } else {
            if ((i12 & 3072) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i16 = i14 & 16;
            if (i16 == 0) {
                i15 |= 24576;
            } else {
                if ((i12 & 24576) == 0) {
                    function02 = function0;
                    i15 |= h0VarA0.t0(function02) ? 16384 : 8192;
                }
                i17 = i14 & 32;
                if (i17 != 0) {
                    i15 |= n.c.f61245m;
                    i18 = i10;
                } else {
                    i18 = i10;
                    if ((i12 & n.c.f61245m) == 0) {
                        i15 |= h0VarA0.T(i18) ? 131072 : 65536;
                    }
                }
                i19 = i14 & 64;
                if (i19 != 0) {
                    i15 |= 1572864;
                    i20 = i11;
                } else {
                    i20 = i11;
                    if ((i12 & 1572864) == 0) {
                        i15 |= h0VarA0.T(i20) ? 1048576 : 524288;
                    }
                }
                if ((i14 & 128) != 0) {
                    i15 |= 12582912;
                } else {
                    if ((i12 & 12582912) == 0) {
                        i15 |= h0VarA0.M(e5Var) ? 8388608 : 4194304;
                    }
                    if ((i14 & 256) == 0) {
                        i15 |= 100663296;
                    } else if ((i12 & 100663296) == 0) {
                        i15 |= (134217728 & i12) == 0 ? h0VarA0.M(h2Var) : h0VarA0.t0(h2Var) ? 67108864 : 33554432;
                    }
                    if ((i14 & 512) != 0) {
                        if ((i12 & 805306368) == 0) {
                            i15 |= h0VarA0.t0(c1Var) ? 536870912 : 268435456;
                        }
                        if ((i14 & 1024) != 0) {
                            i21 = i16;
                            i22 = i13 | 6;
                        } else if ((i13 & 6) == 0) {
                            i21 = i16;
                            i22 = i13 | (h0VarA0.t0(function3) ? 4 : 2);
                        } else {
                            i21 = i16;
                            i22 = i13;
                        }
                        if ((i15 & 306783379) == 306783378 && (i22 & 3) == 2 && h0VarA0.n()) {
                            h0VarA0.E();
                            i27 = i18;
                            g0Var3 = g0Var2;
                            h0Var2 = h0VarA0;
                            function04 = function02;
                        } else {
                            androidx.compose.ui.g0 g0Var4 = i29 == 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i21 != 0) {
                                function02 = null;
                            }
                            if (i17 == 0) {
                                h0.f38025b.getClass();
                                i23 = h0.f38029f;
                            } else {
                                i23 = i18;
                            }
                            if (i19 != 0) {
                                i20 = 257;
                            }
                            int i30 = i20;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1132252061, i15, i22, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:433)");
                            }
                            objR0 = h0VarA0.r0();
                            aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = e8.b(0L);
                                h0VarA0.h0(objR0);
                            }
                            d5 d5Var = (d5) objR0;
                            int i31 = i22;
                            int i32 = i15 & 14;
                            zU = (i32 != 4) | h0VarA0.U(d5Var.j());
                            objR02 = h0VarA0.r0();
                            if (!zU || objR02 == aVar.a()) {
                                objR02 = i2Var.u("default");
                                h0VarA0.h0(objR02);
                            }
                            d3Var = (d3) objR02;
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            zU2 = (i32 != 4) | h0VarA0.U(d5Var.j());
                            objR03 = h0VarA0.r0();
                            if (!zU2 || objR03 == aVar.a()) {
                                objR03 = i2Var.j(d3Var == null ? d3Var.a() : "start");
                                h0VarA0.h0(objR03);
                            }
                            a0Var = (a0) objR03;
                            int i33 = i15;
                            zU3 = h0VarA0.U(d5Var.j()) | (i32 != 4);
                            objR04 = h0VarA0.r0();
                            if (!zU3 || objR04 == aVar.a()) {
                                objR04 = i2Var.j(d3Var == null ? d3Var.b() : "end");
                                h0VarA0.h0(objR04);
                            }
                            a0 a0Var2 = (a0) objR04;
                            if (a0Var != null || a0Var2 == null) {
                                Function0<Unit> function05 = function02;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                o7VarC0 = h0VarA0.c0();
                                if (o7VarC0 == null) {
                                    ((m6) o7VarC0).a(new f(i2Var, str, nVar, g0Var5, function05, i23, i30, e5Var, h2Var, c1Var, function3, i12, i13, i14));
                                    return;
                                }
                                return;
                            }
                            boolean z10 = i32 == 4;
                            Object objR05 = h0VarA0.r0();
                            if (z10 || objR05 == aVar.a()) {
                                e5 e5VarL = t8.l(a0Var, null, 2, null);
                                h0VarA0.h0(e5VarL);
                                objR05 = e5VarL;
                            }
                            e5 e5Var2 = (e5) objR05;
                            boolean z11 = i32 == 4;
                            Object objR06 = h0VarA0.r0();
                            if (z11 || objR06 == aVar.a()) {
                                e5 e5VarL2 = t8.l(a0Var2, null, 2, null);
                                h0VarA0.h0(e5VarL2);
                                objR06 = e5VarL2;
                            }
                            e5 e5Var3 = (e5) objR06;
                            boolean z12 = (i32 == 4) | ((i33 & org.objectweb.asm.w.Y1) == 32);
                            Object objR07 = h0VarA0.r0();
                            if (z12 || objR07 == aVar.a()) {
                                a0 a0VarJ = str != null ? i2Var.j(str) : null;
                                h0VarA0.h0(a0VarJ);
                                objR07 = a0VarJ;
                            }
                            a0 a0Var3 = (a0) objR07;
                            Object objR08 = h0VarA0.r0();
                            if (objR08 == aVar.a()) {
                                i24 = i33;
                                objR08 = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
                                h0VarA0.h0(objR08);
                            } else {
                                i24 = i33;
                            }
                            androidx.compose.animation.core.c cVar2 = (androidx.compose.animation.core.c) objR08;
                            boolean z13 = i32 == 4;
                            Object objR09 = h0VarA0.r0();
                            if (z13 || objR09 == aVar.a()) {
                                i25 = i32;
                                objR09 = t8.l(Boolean.TRUE, null, 2, null);
                                h0VarA0.h0(objR09);
                            } else {
                                i25 = i32;
                            }
                            e5 e5Var4 = (e5) objR09;
                            Object objR010 = h0VarA0.r0();
                            if (objR010 == aVar.a()) {
                                d3Var2 = d3Var;
                                o1Var = null;
                                objR010 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
                                h0VarA0.h0(objR010);
                            } else {
                                d3Var2 = d3Var;
                                o1Var = null;
                            }
                            kotlinx.coroutines.channels.p pVar2 = (kotlinx.coroutines.channels.p) objR010;
                            h0VarA0.N(-488018941);
                            if (a0Var3 != null) {
                                boolean zT0 = h0VarA0.t0(pVar2) | h0VarA0.M(a0Var3);
                                Object objR011 = h0VarA0.r0();
                                if (zT0 || objR011 == aVar.a()) {
                                    objR011 = new g(pVar2, a0Var3);
                                    h0VarA0.h0(objR011);
                                }
                                androidx.compose.runtime.y1.m((Function0) objR011, h0VarA0, 0);
                                boolean zT02 = h0VarA0.t0(pVar2) | h0VarA0.M(e5Var4) | h0VarA0.M(e5Var2) | h0VarA0.M(e5Var3) | h0VarA0.t0(cVar2) | h0VarA0.t0(nVar) | ((i24 & 57344) == 16384);
                                Object objR012 = h0VarA0.r0();
                                if (zT02 || objR012 == aVar.a()) {
                                    i28 = i25;
                                    cVar = cVar2;
                                    Function0<Unit> function06 = function02;
                                    o1Var2 = null;
                                    pVar = pVar2;
                                    i26 = i24;
                                    hVar = new h(pVar, cVar, nVar, function06, e5Var4, e5Var2, e5Var3, null);
                                    function03 = function06;
                                    h0VarA0.h0(hVar);
                                } else {
                                    i28 = i25;
                                    hVar = objR012;
                                    function03 = function02;
                                    o1Var2 = null;
                                    cVar = cVar2;
                                    pVar = pVar2;
                                    i26 = i24;
                                }
                                androidx.compose.runtime.y1.h(i2Var, pVar, (Function2) hVar, h0VarA0, i28);
                            } else {
                                i26 = i24;
                                o1Var2 = o1Var;
                                cVar = cVar2;
                                function03 = function02;
                            }
                            h0VarA0.J();
                            a0 a0Var4 = (a0) e5Var2.getValue();
                            a0 a0Var5 = (a0) e5Var3.getValue();
                            float fFloatValue = ((Number) cVar.v()).floatValue();
                            o1 o1Var3 = i2Var instanceof o1 ? (o1) i2Var : o1Var2;
                            boolean zI = h0.i(i23);
                            boolean zK = h0.k(i23);
                            boolean zJ = h0.j(i23);
                            int i34 = ((i26 >> 3) & org.objectweb.asm.w.f117652d) | ((i26 << 18) & androidx.media3.common.z.J);
                            int i35 = i26 >> 21;
                            h0Var2 = h0VarA0;
                            d(a0Var4, a0Var5, d3Var2, fFloatValue, o1Var3, i30, zI, zK, zJ, g0Var5, e5Var, h2Var, c1Var, function3, h0Var2, i34, (i35 & 896) | (i35 & 14) | (androidx.compose.ui.node.h2.f34609b << 3) | (i35 & org.objectweb.asm.w.Y1) | ((i31 << 9) & 7168));
                            i20 = i30;
                            g0Var3 = g0Var5;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function04 = function03;
                            i27 = i23;
                        }
                        o7VarC02 = h0Var2.c0();
                        if (o7VarC02 != null) {
                            ((m6) o7VarC02).a(new i(i2Var, str, nVar, g0Var3, function04, i27, i20, e5Var, h2Var, c1Var, function3, i12, i13, i14));
                            return;
                        }
                        return;
                    }
                    i15 |= 805306368;
                    if ((i14 & 1024) != 0) {
                    }
                    if ((i15 & 306783379) == 306783378) {
                        if (i29 == 0) {
                        }
                        if (i21 != 0) {
                        }
                        if (i17 == 0) {
                        }
                        if (i19 != 0) {
                        }
                        int i302 = i20;
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        objR0 = h0VarA0.r0();
                        aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                        }
                        d5 d5Var2 = (d5) objR0;
                        int i312 = i22;
                        int i322 = i15 & 14;
                        zU = (i322 != 4) | h0VarA0.U(d5Var2.j());
                        objR02 = h0VarA0.r0();
                        if (!zU) {
                            objR02 = i2Var.u("default");
                            h0VarA0.h0(objR02);
                            d3Var = (d3) objR02;
                            androidx.compose.ui.g0 g0Var52 = g0Var4;
                            zU2 = (i322 != 4) | h0VarA0.U(d5Var2.j());
                            objR03 = h0VarA0.r0();
                            if (!zU2) {
                                objR03 = i2Var.j(d3Var == null ? d3Var.a() : "start");
                                h0VarA0.h0(objR03);
                                a0Var = (a0) objR03;
                                int i332 = i15;
                                zU3 = h0VarA0.U(d5Var2.j()) | (i322 != 4);
                                objR04 = h0VarA0.r0();
                                if (!zU3) {
                                    objR04 = i2Var.j(d3Var == null ? d3Var.b() : "end");
                                    h0VarA0.h0(objR04);
                                    a0 a0Var22 = (a0) objR04;
                                    if (a0Var != null) {
                                    }
                                    Function0<Unit> function052 = function02;
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    o7VarC0 = h0VarA0.c0();
                                    if (o7VarC0 == null) {
                                    }
                                }
                            }
                        }
                    }
                    o7VarC02 = h0Var2.c0();
                    if (o7VarC02 != null) {
                    }
                }
                if ((i14 & 256) == 0) {
                }
                if ((i14 & 512) != 0) {
                }
                if ((i14 & 1024) != 0) {
                }
                if ((i15 & 306783379) == 306783378) {
                }
                o7VarC02 = h0Var2.c0();
                if (o7VarC02 != null) {
                }
            }
            function02 = function0;
            i17 = i14 & 32;
            if (i17 != 0) {
            }
            i19 = i14 & 64;
            if (i19 != 0) {
            }
            if ((i14 & 128) != 0) {
            }
            if ((i14 & 256) == 0) {
            }
            if ((i14 & 512) != 0) {
            }
            if ((i14 & 1024) != 0) {
            }
            if ((i15 & 306783379) == 306783378) {
            }
            o7VarC02 = h0Var2.c0();
            if (o7VarC02 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 16;
        if (i16 == 0) {
        }
        function02 = function0;
        i17 = i14 & 32;
        if (i17 != 0) {
        }
        i19 = i14 & 64;
        if (i19 != 0) {
        }
        if ((i14 & 128) != 0) {
        }
        if ((i14 & 256) == 0) {
        }
        if ((i14 & 512) != 0) {
        }
        if ((i14 & 1024) != 0) {
        }
        if ((i15 & 306783379) == 306783378) {
        }
        o7VarC02 = h0Var2.c0();
        if (o7VarC02 != null) {
        }
    }

    private static final a0 g(e5<a0> e5Var) {
        return (a0) e5Var.getValue();
    }

    private static final void h(e5<a0> e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    private static final a0 i(e5<a0> e5Var) {
        return (a0) e5Var.getValue();
    }

    private static final void j(e5<a0> e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(e5<Boolean> e5Var) {
        return ((Boolean) e5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    @androidx.compose.runtime.q
    public static final void m(@qd.l b5 b5Var, @qd.m o1 o1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1501096015);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(b5Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(o1Var) : h0VarA0.t0(o1Var) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1501096015, i11, -1, "androidx.constraintlayout.compose.UpdateWithForcedIfNoUserChange (MotionLayout.kt:1019)");
            }
            if (o1Var == null) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o7 o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new n(b5Var, o1Var, i10));
                    return;
                }
                return;
            }
            float fD = b5Var.d();
            float fC = o1Var.c();
            Object objR0 = h0VarA0.r0();
            Object obj = objR0;
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
                h2Var.b(Float.valueOf(fD));
                h0VarA0.h0(h2Var);
                obj = h2Var;
            }
            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj;
            if (Float.isNaN(fC) || !Intrinsics.e((Float) h2Var2.a(), fD)) {
                o1Var.y();
            } else {
                b5Var.A(fC);
            }
            h2Var2.b(Float.valueOf(fD));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC02 = h0VarA0.c0();
        if (o7VarC02 != null) {
            ((m6) o7VarC02).a(new o(b5Var, o1Var, i10));
        }
    }

    public static final a0 n(e5 e5Var) {
        return (a0) e5Var.getValue();
    }

    public static final void o(e5 e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    public static final a0 p(e5 e5Var) {
        return (a0) e5Var.getValue();
    }

    public static final void q(e5 e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final b5 t(float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1721363510, i10, -1, "androidx.constraintlayout.compose.createAndUpdateMotionProgress (MotionLayout.kt:1046)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = a6.b(f10);
            h0Var.h0(objR0);
        }
        b5 b5Var = (b5) objR0;
        Object objR02 = h0Var.r0();
        Object obj = objR02;
        if (objR02 == aVar.a()) {
            Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.f108333a = f10;
            h0Var.h0(floatRef);
            obj = floatRef;
        }
        Ref.FloatRef floatRef2 = (Ref.FloatRef) obj;
        if (floatRef2.f108333a != f10) {
            floatRef2.f108333a = f10;
            b5Var.A(f10);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return b5Var;
    }

    @s0
    @qd.l
    public static final androidx.compose.ui.g0 u(@qd.l androidx.compose.ui.g0 g0Var, @qd.l g2 g2Var, float f10, boolean z10, boolean z11, boolean z12) {
        if (!Float.isNaN(f10)) {
            g0Var = androidx.compose.ui.draw.c0.b(g0Var, f10, f10);
        }
        return (z10 || z12 || z11) ? androidx.compose.ui.draw.q.b(g0Var, new p(g2Var, z10, z11, z12)) : g0Var;
    }

    @s0
    @qd.l
    public static final androidx.compose.ui.layout.f1 v(@qd.l d9<Unit> d9Var, @qd.l androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, @qd.l a0 a0Var, @qd.l a0 a0Var2, @qd.l f3 f3Var, @qd.l b5 b5Var, @qd.l g2 g2Var, int i10, @qd.l c1 c1Var) {
        return new q(d9Var, g2Var, a0Var, a0Var2, f3Var, i10, b5Var, h2Var, c1Var);
    }
}