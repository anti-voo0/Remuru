package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.d1;
import androidx.compose.foundation.gestures.k4;
import java.util.List;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Scrollable2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011JO\u0010\u001d\u001a\u00020\u000f2=\u0010\u001c\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000f0\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0014H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J;\u0010)\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010\u0011J\u000f\u0010,\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010\u0011J'\u00103\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\u00020\u000f*\u000205H\u0016¢\u0006\u0004\b6\u00107R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010>\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b<\u0010:\u001a\u0004\b=\u0010(R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QRH\u0010X\u001a4\u0012\u0013\u0012\u00110S¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110S¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(U\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR4\u0010Z\u001a \b\u0001\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010W¨\u0006["}, d2 = {"Landroidx/compose/foundation/gestures/k4;", "Landroidx/compose/foundation/gestures/e2;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/foundation/gestures/l4;", "state", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "<init>", "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/interaction/j;)V", "", "xd", "()V", "ud", "sd", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/d1$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "yc", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo0/g;", "startedPosition", "Qc", "(J)V", "Landroidx/compose/foundation/gestures/d1$d;", "event", "Rc", "(Landroidx/compose/foundation/gestures/d1$d;)V", "ld", "()Z", "wd", "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)V", "Pb", "r0", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Y", "Landroidx/compose/foundation/f5;", "Z", "Landroidx/compose/foundation/gestures/y2;", "p0", "Ib", "shouldAutoInvalidate", "Landroidx/compose/ui/input/nestedscroll/b;", "p1", "Landroidx/compose/ui/input/nestedscroll/b;", "nestedScrollDispatcher", "Landroidx/compose/foundation/gestures/o4;", "Q1", "Landroidx/compose/foundation/gestures/o4;", "scrollableContainerNode", "Landroidx/compose/foundation/gestures/v0;", "p2", "Landroidx/compose/foundation/gestures/v0;", "defaultFlingBehavior", "Landroidx/compose/foundation/gestures/i5;", "w2", "Landroidx/compose/foundation/gestures/i5;", "scrollingLogic", "Landroidx/compose/foundation/gestures/v4;", "x2", "Landroidx/compose/foundation/gestures/v4;", "nestedScrollConnection", "", "x", "y", "y2", "Lkotlin/jvm/functions/Function2;", "scrollByAction", "z2", "scrollByOffsetAction", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n103#2:529\n35#2,5:530\n104#2:535\n1#3:536\n*S KotlinDebug\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode\n*L\n273#1:529\n273#1:530,5\n273#1:535\n*E\n"})
public final class k4 extends e2 implements androidx.compose.ui.node.k2 {
    public static final int A2 = 8;

    @qd.m
    private o4 Q1;

    @qd.m
    private androidx.compose.foundation.f5 Y;

    @qd.m
    private y2 Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final boolean f8814p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.nestedscroll.b f8815p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @qd.l
    private final v0 f8816p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @qd.l
    private final i5 f8817w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @qd.l
    private final v4 f8818x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @qd.m
    private Function2<? super Float, ? super Float, Boolean> f8819y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @qd.m
    private Function2<? super o0.g, ? super Continuation<? super o0.g>, ? extends Object> f8820z2;

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DNode$drag$2$1", f = "Scrollable2D.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> f8823c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8823c = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(m3 m3Var, d1.b bVar) {
            long jA = bVar.a();
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            m3Var.a(jA, androidx.compose.ui.input.nestedscroll.g.f33760c);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8823c, continuation);
            aVar.f8822b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8821a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final m3 m3Var = (m3) this.f8822b;
                Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f8823c;
                Function1<? super d1.b, Unit> function1 = new Function1() { // from class: androidx.compose.foundation.gestures.j4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return k4.a.n(m3Var, (d1.b) obj2);
                    }
                };
                this.f8821a = 1;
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

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DNode$onDragStopped$1", f = "Scrollable2D.kt", i = {}, l = {HttpStatus.SC_RESET_CONTENT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8824a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d1.d f8826c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d1.d dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8826c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k4.this.new b(this.f8826c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8824a;
            if (i10 == 0) {
                ResultKt.n(obj);
                i5 i5Var = k4.this.f8817w2;
                long jA = this.f8826c.a();
                this.f8824a = 1;
                if (i5Var.x(jA, this) == coroutineSingletons) {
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DNode$setScrollSemanticsActions$1$1", f = "Scrollable2D.kt", i = {}, l = {290}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode$setScrollSemanticsActions$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,528:1\n30#2:529\n53#3,3:530\n*S KotlinDebug\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/Scrollable2DNode$setScrollSemanticsActions$1$1\n*L\n290#1:529\n290#1:530,3\n*E\n"})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8827a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f8829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f8830d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(float f10, float f11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8829c = f10;
            this.f8830d = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k4.this.new c(this.f8829c, this.f8830d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8827a;
            if (i10 == 0) {
                ResultKt.n(obj);
                i5 i5Var = k4.this.f8817w2;
                float f10 = this.f8829c;
                float f11 = this.f8830d;
                long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(f11);
                this.f8827a = 1;
                if (f4.i(i5Var, (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), this) == coroutineSingletons) {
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
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo0/g;", "offset", "<anonymous>", "(Lo0/g;)Lo0/g;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DNode$setScrollSemanticsActions$2", f = "Scrollable2D.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<o0.g, Continuation<? super o0.g>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f8832b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = k4.this.new d(continuation);
            dVar.f8832b = ((o0.g) obj).B();
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(o0.g gVar, Continuation<? super o0.g> continuation) {
            return j(gVar.B(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8831a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            long j10 = this.f8832b;
            i5 i5Var = k4.this.f8817w2;
            this.f8831a = 1;
            Object objI = f4.i(i5Var, j10, this);
            return objI == coroutineSingletons ? coroutineSingletons : objI;
        }

        public final Object j(long j10, Continuation<? super o0.g> continuation) {
            return ((d) create(o0.g.d(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k4(@qd.l l4 l4Var, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m y2 y2Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar) {
        super(t4.f(), z10, jVar, null);
        this.Y = f5Var;
        this.Z = y2Var;
        androidx.compose.ui.input.nestedscroll.b bVar = new androidx.compose.ui.input.nestedscroll.b();
        this.f8815p1 = bVar;
        v0 v0Var = new v0(androidx.compose.animation.t2.c(t4.i()), null, 2, 0 == true ? 1 : 0);
        this.f8816p2 = v0Var;
        androidx.compose.foundation.f5 f5Var2 = this.Y;
        y2 y2Var2 = this.Z;
        i5 i5Var = new i5(l4Var, f5Var2, y2Var2 == null ? v0Var : y2Var2, bVar, new Function0() { // from class: androidx.compose.foundation.gestures.i4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f8563a.Lb());
            }
        });
        this.f8817w2 = i5Var;
        v4 v4Var = new v4(i5Var, z10);
        this.f8818x2 = v4Var;
        gc(new androidx.compose.ui.input.nestedscroll.e(v4Var, bVar));
        if (androidx.compose.foundation.k2.f9698j) {
            return;
        }
        o4 o4Var = new o4(z10);
        gc(o4Var);
        this.Q1 = o4Var;
    }

    public static boolean pd(k4 k4Var) {
        return k4Var.Lb();
    }

    public static /* synthetic */ boolean qd(k4 k4Var, float f10, float f11) {
        vd(k4Var, f10, f11);
        return true;
    }

    private final void sd() {
        this.f8819y2 = null;
        this.f8820z2 = null;
    }

    private static final boolean td(k4 k4Var) {
        return k4Var.Lb();
    }

    private final void ud() {
        this.f8819y2 = new Function2() { // from class: androidx.compose.foundation.gestures.h4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                k4.qd(this.f8557a, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                return Boolean.TRUE;
            }
        };
        this.f8820z2 = new d(null);
    }

    private static final boolean vd(k4 k4Var, float f10, float f11) {
        kotlinx.coroutines.k.f(k4Var.Bb(), null, null, k4Var.new c(f10, f11, null), 3, null);
        return true;
    }

    private final void xd() {
        if (Lb()) {
            this.f8816p2.d(androidx.compose.ui.node.k.z(this).a());
        }
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f8814p0;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        xd();
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Qc(long j10) {
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Rc(@qd.l d1.d dVar) {
        kotlinx.coroutines.k.f(this.f8815p1.f(), null, null, new b(dVar, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.e2, androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((Boolean) Cc().invoke(androidx.compose.ui.input.pointer.t0.f(listE.get(i10).G()))).booleanValue()) {
                super.f7(sVar, uVar, j10);
                return;
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.e2
    public boolean ld() {
        return this.f8817w2.F();
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        s4();
        xd();
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        if (Ec() && (this.f8819y2 == null || this.f8820z2 == null)) {
            ud();
        }
        Function2<? super Float, ? super Float, Boolean> function2 = this.f8819y2;
        if (function2 != null) {
            androidx.compose.ui.semantics.h0.u1(k0Var, null, function2, 1, null);
        }
        Function2<? super o0.g, ? super Continuation<? super o0.g>, ? extends Object> function22 = this.f8820z2;
        if (function22 != null) {
            androidx.compose.ui.semantics.h0.v1(k0Var, function22);
        }
    }

    public final void wd(@qd.l l4 l4Var, @qd.m androidx.compose.foundation.f5 f5Var, boolean z10, @qd.m y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar) throws Throwable {
        boolean z11;
        if (Ec() != z10) {
            this.f8818x2.c(z10);
            o4 o4Var = this.Q1;
            if (o4Var != null) {
                o4Var.hc(z10);
            }
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z12 = z11;
        boolean zG = this.f8817w2.G(l4Var, f5Var, y2Var == null ? this.f8816p2 : y2Var, this.f8815p1);
        this.Y = f5Var;
        this.Z = y2Var;
        e2.od(this, t4.f(), z10, jVar, null, zG, 8, null);
        if (z12) {
            sd();
            androidx.compose.ui.node.k.z(this).i1();
        }
    }

    @Override // androidx.compose.foundation.gestures.e2
    @qd.m
    public Object yc(@qd.l Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objA = this.f8817w2.A(androidx.compose.foundation.z4.UserInput, new a(function2, null), continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }
}