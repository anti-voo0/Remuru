package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.a5;
import androidx.compose.foundation.gestures.d1;
import androidx.compose.ui.input.key.b;
import androidx.compose.ui.input.pointer.w;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BO\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010\u001aJO\u0010.\u001a\u00020\u00182=\u0010-\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00180&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180+\u0012\u0006\u0012\u0004\u0018\u00010,0%H\u0096@¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020\"H\u0016¢\u0006\u0004\b1\u0010\u001aJ\u0017\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u00107JU\u00108\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010\u001dJ\u000f\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b;\u0010\u001dJ\u0017\u0010=\u001a\u00020\r2\u0006\u00103\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\r2\u0006\u00103\u001a\u00020<H\u0016¢\u0006\u0004\b?\u0010>J'\u0010F\u001a\u00020\u00182\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0013\u0010I\u001a\u00020\u0018*\u00020HH\u0016¢\u0006\u0004\bI\u0010JR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010Q\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\bO\u0010M\u001a\u0004\bP\u00107R\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hRH\u0010o\u001a4\u0012\u0013\u0012\u00110j¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(k\u0012\u0013\u0012\u00110j¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(l\u0012\u0004\u0012\u00020\r\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR4\u0010q\u001a \b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0+\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006~"}, d2 = {"Landroidx/compose/foundation/gestures/a5;", "Landroidx/compose/foundation/gestures/e2;", "Landroidx/compose/ui/input/key/h;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/foundation/gestures/t3;", "Landroidx/compose/foundation/gestures/b5;", "state", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/gestures/k0;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V", "Landroidx/compose/ui/unit/d0;", "velocity", "", "Cd", "(J)V", "Bd", "xd", "()V", "zd", "Hd", "Ed", "vd", "Lo0/g;", "delta", "S1", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/d1$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "yc", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "Qc", "Landroidx/compose/foundation/gestures/d1$d;", "event", "Rc", "(Landroidx/compose/foundation/gestures/d1$d;)V", "ld", "()Z", "Gd", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V", "Pb", "r0", "Landroidx/compose/ui/input/key/c;", "G9", "(Landroid/view/KeyEvent;)Z", "p3", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Y", "Landroidx/compose/foundation/f5;", "Z", "Landroidx/compose/foundation/gestures/y2;", "p0", "Ib", "shouldAutoInvalidate", "Landroidx/compose/ui/input/nestedscroll/b;", "p1", "Landroidx/compose/ui/input/nestedscroll/b;", "nestedScrollDispatcher", "Landroidx/compose/foundation/gestures/p4;", "Q1", "Landroidx/compose/foundation/gestures/p4;", "defaultFlingBehavior", "Landroidx/compose/foundation/gestures/g5;", "p2", "Landroidx/compose/foundation/gestures/g5;", "scrollingLogic", "Landroidx/compose/foundation/gestures/v4;", "w2", "Landroidx/compose/foundation/gestures/v4;", "nestedScrollConnection", "Landroidx/compose/ui/focus/x0;", "x2", "Landroidx/compose/ui/focus/x0;", "focusTargetModifierNode", "Landroidx/compose/foundation/gestures/n0;", "y2", "Landroidx/compose/foundation/gestures/n0;", "contentInViewNode", "", "x", "y", "z2", "Lkotlin/jvm/functions/Function2;", "scrollByAction", "A2", "scrollByOffsetAction", "Landroidx/compose/foundation/gestures/j3;", "B2", "Landroidx/compose/foundation/gestures/j3;", "mouseWheelScrollingLogic", "Landroidx/compose/foundation/gestures/q5;", "C2", "Landroidx/compose/foundation/gestures/q5;", "trackpadScrollingLogic", "Landroidx/compose/foundation/gestures/o4;", "D2", "Landroidx/compose/foundation/gestures/o4;", "scrollableContainerNode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1170:1\n59#2:1171\n54#2:1177\n90#3:1172\n53#3,3:1174\n85#3:1178\n53#3,3:1180\n30#4:1173\n30#4:1179\n103#5:1183\n35#5,5:1184\n104#5:1189\n1#6:1190\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n*L\n522#1:1171\n533#1:1177\n522#1:1172\n531#1:1174,3\n533#1:1178\n542#1:1180,3\n531#1:1173\n542#1:1179\n572#1:1183\n572#1:1184,5\n572#1:1189\n*E\n"})
public final class a5 extends e2 implements androidx.compose.ui.input.key.h, androidx.compose.ui.node.k2, t3 {
    public static final int E2 = 8;

    @qd.m
    private Function2<? super o0.g, ? super Continuation<? super o0.g>, ? extends Object> A2;

    @qd.m
    private j3 B2;

    @qd.m
    private q5 C2;

    @qd.m
    private o4 D2;

    @qd.l
    private final p4 Q1;

    @qd.m
    private androidx.compose.foundation.f5 Y;

    @qd.m
    private y2 Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final boolean f8285p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.nestedscroll.b f8286p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @qd.l
    private final g5 f8287p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @qd.l
    private final v4 f8288w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.focus.x0 f8289x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @qd.l
    private final n0 f8290y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @qd.m
    private Function2<? super Float, ? super Float, Boolean> f8291z2;

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", f = "Scrollable.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> f8294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g5 f8295d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, g5 g5Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8294c = function2;
            this.f8295d = g5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(m3 m3Var, g5 g5Var, d1.b bVar) {
            long jY = o0.g.y(g5Var.F(bVar.a()), bVar.b() ? -1.0f : 1.0f);
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            m3Var.a(jY, androidx.compose.ui.input.nestedscroll.g.f33760c);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8294c, this.f8295d, continuation);
            aVar.f8293b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8292a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final m3 m3Var = (m3) this.f8293b;
                Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f8294c;
                final g5 g5Var = this.f8295d;
                Function1<? super d1.b, Unit> function1 = new Function1() { // from class: androidx.compose.foundation.gestures.z4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return a5.a.n(m3Var, g5Var, (d1.b) obj2);
                    }
                };
                this.f8292a = 1;
                if (function2.invoke(function1, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
            return ((a) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b extends AdaptedFunctionReference implements Function2<androidx.compose.ui.unit.d0, Continuation<? super Unit>, Object>, SuspendFunction {
        b(Object obj) {
            super(2, obj, a5.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
        }

        public final Object e(long j10, Continuation<? super Unit> continuation) {
            return a5.sd((a5) this.f108257a, j10, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(androidx.compose.ui.unit.d0 d0Var, Continuation<? super Unit> continuation) {
            return e(d0Var.v(), continuation);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class c extends AdaptedFunctionReference implements Function2<androidx.compose.ui.unit.d0, Continuation<? super Unit>, Object>, SuspendFunction {
        c(Object obj) {
            super(2, obj, a5.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4);
        }

        public final Object e(long j10, Continuation<? super Unit> continuation) {
            return a5.td((a5) this.f108257a, j10, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(androidx.compose.ui.unit.d0 d0Var, Continuation<? super Unit> continuation) {
            return e(d0Var.v(), continuation);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", f = "Scrollable.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d1.d f8297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a5 f8298c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(d1.d dVar, a5 a5Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f8297b = dVar;
            this.f8298c = a5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f8297b, this.f8298c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8296a;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f8297b.b() ? -1.0f : 1.0f;
                g5 g5Var = this.f8298c.f8287p2;
                long jS = androidx.compose.ui.unit.d0.s(this.f8297b.a(), f10);
                this.f8296a = 1;
                if (g5Var.w(jS, false, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", f = "Scrollable.kt", i = {}, l = {552}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8299a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f8301c;

        /* JADX INFO: compiled from: Scrollable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", f = "Scrollable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f8302a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f8303b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f8304c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8304c = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8304c, continuation);
                aVar.f8303b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f8302a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                m3 m3Var = (m3) this.f8303b;
                long j10 = this.f8304c;
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                m3Var.b(j10, androidx.compose.ui.input.nestedscroll.g.f33760c);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
                return ((a) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f8301c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a5.this.new e(this.f8301c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8299a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g5 g5Var = a5.this.f8287p2;
                androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.UserInput;
                a aVar = new a(this.f8301c, null);
                this.f8299a = 1;
                if (g5Var.B(z4Var, aVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onTrackpadScrollStopped$1", f = "Scrollable.kt", i = {}, l = {HttpStatus.SC_CONFLICT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8305a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f8307c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j10, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f8307c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a5.this.new f(this.f8307c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8305a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g5 g5Var = a5.this.f8287p2;
                long j10 = this.f8307c;
                this.f8305a = 1;
                if (g5Var.w(j10, false, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onWheelScrollStopped$1", f = "Scrollable.kt", i = {}, l = {403}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8308a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f8310c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j10, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f8310c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a5.this.new g(this.f8310c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8308a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g5 g5Var = a5.this.f8287p2;
                long j10 = this.f8310c;
                this.f8308a = 1;
                if (g5Var.w(j10, true, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", f = "Scrollable.kt", i = {}, l = {v.e.f39443v}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode$setScrollSemanticsActions$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1170:1\n30#2:1171\n53#3,3:1172\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode$setScrollSemanticsActions$1$1\n*L\n606#1:1171\n606#1:1172,3\n*E\n"})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8311a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f8313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f8314d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(float f10, float f11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f8313c = f10;
            this.f8314d = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a5.this.new h(this.f8313c, this.f8314d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8311a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g5 g5Var = a5.this.f8287p2;
                float f10 = this.f8313c;
                float f11 = this.f8314d;
                long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(f11);
                this.f8311a = 1;
                if (t4.n(g5Var, (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo0/g;", "offset", "<anonymous>", "(Lo0/g;)Lo0/g;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", i = {}, l = {v.e.f39447z}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<o0.g, Continuation<? super o0.g>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f8316b;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = a5.this.new i(continuation);
            iVar.f8316b = ((o0.g) obj).B();
            return iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(o0.g gVar, Continuation<? super o0.g> continuation) {
            return j(gVar.B(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8315a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            long j10 = this.f8316b;
            g5 g5Var = a5.this.f8287p2;
            this.f8315a = 1;
            Object objN = t4.n(g5Var, j10, this);
            return objN == coroutineSingletons ? coroutineSingletons : objN;
        }

        public final Object j(long j10, Continuation<? super o0.g> continuation) {
            return ((i) create(o0.g.d(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public a5(@qd.l b5 b5Var, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m y2 y2Var, @qd.l u3 u3Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m k0 k0Var) {
        super(t4.f(), z10, jVar, u3Var);
        this.Y = f5Var;
        this.Z = y2Var;
        androidx.compose.ui.input.nestedscroll.b bVar = new androidx.compose.ui.input.nestedscroll.b();
        this.f8286p1 = bVar;
        p4 p4VarA = e5.a();
        this.Q1 = p4VarA;
        androidx.compose.foundation.f5 f5Var2 = this.Y;
        y2 y2Var2 = this.Z;
        g5 g5Var = new g5(b5Var, f5Var2, y2Var2 == null ? p4VarA : y2Var2, u3Var, z11, bVar, this, new Function0() { // from class: androidx.compose.foundation.gestures.w4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f9238a.Lb());
            }
        });
        this.f8287p2 = g5Var;
        v4 v4Var = new v4(g5Var, z10);
        this.f8288w2 = v4Var;
        androidx.compose.ui.focus.d1.f32041b.getClass();
        androidx.compose.ui.focus.x0 x0VarC = androidx.compose.ui.focus.y0.c(androidx.compose.ui.focus.d1.f32044e, null, 2, null);
        gc(x0VarC);
        this.f8289x2 = x0VarC;
        n0 n0Var = new n0(u3Var, g5Var, z11, k0Var, new Function0() { // from class: androidx.compose.foundation.gestures.x4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a5.pd(this.f9408a);
            }
        });
        gc(n0Var);
        this.f8290y2 = n0Var;
        gc(new androidx.compose.ui.input.nestedscroll.e(v4Var, bVar));
        gc(new androidx.compose.foundation.relocation.l(n0Var));
        if (androidx.compose.foundation.k2.f9698j) {
            return;
        }
        o4 o4Var = new o4(z10);
        gc(o4Var);
        this.D2 = o4Var;
    }

    private static final /* synthetic */ Object Ad(a5 a5Var, long j10, Continuation continuation) {
        a5Var.Bd(j10);
        return Unit.f107790a;
    }

    private final void Bd(long j10) {
        kotlinx.coroutines.k.f(this.f8286p1.f(), null, null, new f(j10, null), 3, null);
    }

    private final void Cd(long j10) {
        kotlinx.coroutines.k.f(this.f8286p1.f(), null, null, new g(j10, null), 3, null);
    }

    private static final boolean Dd(a5 a5Var) {
        return a5Var.Lb();
    }

    private final void Ed() {
        this.f8291z2 = new Function2() { // from class: androidx.compose.foundation.gestures.y4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                a5.qd(this.f9462a, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                return Boolean.TRUE;
            }
        };
        this.A2 = new i(null);
    }

    private static final boolean Fd(a5 a5Var, float f10, float f11) {
        kotlinx.coroutines.k.f(a5Var.Bb(), null, null, a5Var.new h(f10, f11, null), 3, null);
        return true;
    }

    private final void Hd() {
        if (Lb()) {
            this.Q1.d(androidx.compose.ui.node.k.z(this).a());
        }
    }

    public static o0.j pd(a5 a5Var) {
        return androidx.compose.ui.focus.y0.d(a5Var.f8289x2);
    }

    public static /* synthetic */ boolean qd(a5 a5Var, float f10, float f11) {
        Fd(a5Var, f10, f11);
        return true;
    }

    public static boolean rd(a5 a5Var) {
        return a5Var.Lb();
    }

    public static final /* synthetic */ Object sd(a5 a5Var, long j10, Continuation continuation) {
        a5Var.Cd(j10);
        return Unit.f107790a;
    }

    public static final /* synthetic */ Object td(a5 a5Var, long j10, Continuation continuation) {
        a5Var.Bd(j10);
        return Unit.f107790a;
    }

    private final void vd() {
        this.f8291z2 = null;
        this.A2 = null;
    }

    private static final o0.j wd(a5 a5Var) {
        return androidx.compose.ui.focus.y0.d(a5Var.f8289x2);
    }

    private final void xd() {
        if (this.B2 == null) {
            this.B2 = new j3(this.f8287p2, c0.a(this), new b(this), androidx.compose.ui.node.k.z(this).a());
        }
        j3 j3Var = this.B2;
        if (j3Var != null) {
            j3Var.k(Bb());
        }
    }

    private static final /* synthetic */ Object yd(a5 a5Var, long j10, Continuation continuation) {
        a5Var.Cd(j10);
        return Unit.f107790a;
    }

    private final void zd() {
        if (this.C2 == null) {
            this.C2 = new q5(this.f8287p2, new c(this), androidx.compose.ui.node.k.z(this).a());
        }
        q5 q5Var = this.C2;
        if (q5Var != null) {
            q5Var.k(Bb());
        }
    }

    @Override // androidx.compose.ui.input.key.h
    public boolean G9(@qd.l KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (!Ec()) {
            return false;
        }
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        b.a aVar = androidx.compose.ui.input.key.b.f33566b;
        aVar.getClass();
        if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33652p1)) {
            long jA2 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
            aVar.getClass();
            if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33646o1)) {
                return false;
            }
        }
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        androidx.compose.ui.input.key.d.f33718b.getClass();
        if (iB != androidx.compose.ui.input.key.d.f33721e || keyEvent.isCtrlPressed()) {
            return false;
        }
        if (this.f8287p2.v()) {
            int iVc = (int) (this.f8290y2.vc() & 4294967295L);
            long jA3 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
            aVar.getClass();
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33646o1) ? iVc : -iVc)) & 4294967295L);
        } else {
            int iVc2 = (int) (this.f8290y2.vc() >> 32);
            long jA4 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
            aVar.getClass();
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33646o1) ? iVc2 : -iVc2)) << 32);
        }
        kotlinx.coroutines.k.f(Bb(), null, null, new e(jFloatToRawIntBits, null), 3, null);
        return true;
    }

    public final void Gd(@qd.l b5 b5Var, @qd.l u3 u3Var, @qd.m androidx.compose.foundation.f5 f5Var, boolean z10, boolean z11, @qd.m y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m k0 k0Var) throws Throwable {
        boolean z12;
        if (Ec() != z10) {
            this.f8288w2.c(z10);
            o4 o4Var = this.D2;
            if (o4Var != null) {
                o4Var.hc(z10);
            }
            z12 = true;
        } else {
            z12 = false;
        }
        boolean z13 = z12;
        boolean zM = this.f8287p2.M(b5Var, u3Var, f5Var, z11, y2Var == null ? this.Q1 : y2Var, this.f8286p1);
        this.f8290y2.Cc(u3Var, z11, k0Var);
        this.Y = f5Var;
        this.Z = y2Var;
        nd(t4.f(), z10, jVar, this.f8287p2.v() ? u3.Vertical : u3.Horizontal, zM);
        if (z13) {
            vd();
            androidx.compose.ui.node.k.z(this).i1();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f8285p0;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        Hd();
        j3 j3Var = this.B2;
        if (j3Var != null) {
            j3Var.l(androidx.compose.ui.node.k.z(this).a());
        }
        q5 q5Var = this.C2;
        if (q5Var != null) {
            q5Var.l(androidx.compose.ui.node.k.z(this).a());
        }
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Qc(long j10) {
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Rc(@qd.l d1.d dVar) {
        kotlinx.coroutines.k.f(this.f8286p1.f(), null, null, new d(dVar, this, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.t3
    public void S1(long j10) {
        if (Lb()) {
            androidx.compose.ui.node.k.A(this).n0(j10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    @Override // androidx.compose.foundation.gestures.e2, androidx.compose.ui.node.f2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (Cc().invoke(androidx.compose.ui.input.pointer.t0.f(listE.get(i10).G())).booleanValue()) {
                super.f7(sVar, uVar, j10);
                break;
            }
            i10++;
        }
        Hc();
        if (Ec()) {
            androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Initial;
            if (uVar == uVar2) {
                int iJ = sVar.j();
                androidx.compose.ui.input.pointer.w.f33972b.getClass();
                if (iJ == androidx.compose.ui.input.pointer.w.f33979i) {
                    xd();
                }
            }
            j3 j3Var = this.B2;
            if (j3Var != null) {
                j3Var.h(sVar, uVar, j10);
            }
            if (uVar == uVar2) {
                int iJ2 = sVar.j();
                w.a aVar = androidx.compose.ui.input.pointer.w.f33972b;
                aVar.getClass();
                if (iJ2 == androidx.compose.ui.input.pointer.w.f33983m) {
                    zd();
                } else {
                    int iJ3 = sVar.j();
                    aVar.getClass();
                    if (iJ3 != androidx.compose.ui.input.pointer.w.f33984n) {
                        int iJ4 = sVar.j();
                        aVar.getClass();
                        if (iJ4 == androidx.compose.ui.input.pointer.w.f33985o) {
                        }
                    }
                }
            }
            q5 q5Var = this.C2;
            if (q5Var != null) {
                q5Var.h(sVar, uVar, j10);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.e2
    public boolean ld() {
        return this.f8287p2.E();
    }

    @Override // androidx.compose.ui.input.key.h
    public boolean p3(@qd.l KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        s4();
        Hd();
        j3 j3Var = this.B2;
        if (j3Var != null) {
            j3Var.l(androidx.compose.ui.node.k.z(this).a());
        }
        q5 q5Var = this.C2;
        if (q5Var != null) {
            q5Var.l(androidx.compose.ui.node.k.z(this).a());
        }
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        if (Ec() && (this.f8291z2 == null || this.A2 == null)) {
            Ed();
        }
        Function2<? super Float, ? super Float, Boolean> function2 = this.f8291z2;
        if (function2 != null) {
            androidx.compose.ui.semantics.h0.u1(k0Var, null, function2, 1, null);
        }
        Function2<? super o0.g, ? super Continuation<? super o0.g>, ? extends Object> function22 = this.A2;
        if (function22 != null) {
            androidx.compose.ui.semantics.h0.v1(k0Var, function22);
        }
    }

    @Override // androidx.compose.foundation.gestures.e2
    @qd.m
    public Object yc(@qd.l Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        g5 g5Var = this.f8287p2;
        Object objB = g5Var.B(androidx.compose.foundation.z4.UserInput, new a(function2, g5Var, null), continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f107790a;
    }
}