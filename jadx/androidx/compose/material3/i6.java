package androidx.compose.material3;

import androidx.compose.material3.i6;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0016\u0010+\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R+\u00103\u001a\u00020,2\u0006\u0010-\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u0010\u0014R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010<\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Landroidx/compose/material3/i6;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/f0;", "Landroidx/compose/material3/k;", "state", "", "autoSwitchToMinute", "Landroidx/compose/material3/h80;", "selection", "Landroidx/compose/animation/core/n;", "", "animationSpec", "<init>", "(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/v;", "size", "", "w", "(J)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "()V", "Dc", "(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;)V", "s", "Landroidx/compose/material3/k;", "t", "Z", "u", "I", "v", "Landroidx/compose/animation/core/n;", "F", "offsetX", "x", "offsetY", "Landroidx/compose/ui/unit/r;", "<set-?>", "y", "Landroidx/compose/runtime/e5;", "Ac", "()J", "Cc", "center", "Landroidx/compose/ui/input/pointer/c1;", "z", "Landroidx/compose/ui/input/pointer/c1;", "pointerInputTapNode", "A", "pointerInputDragNode", "Bc", "()F", "maxDist", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2144:1\n85#2:2145\n117#2,2:2146\n1#3:2148\n54#4:2149\n85#5:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n*L\n1491#1:2145\n1491#1:2146,2\n1553#1:2149\n1553#1:2150\n*E\n"})
public final class i6 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.f2, androidx.compose.ui.node.h, androidx.compose.ui.node.f0 {
    public static final int B = 8;

    @qd.l
    private final androidx.compose.ui.input.pointer.c1 A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private k f22815s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f22816t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22817u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.n<Float> f22818v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f22819w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f22820x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f22821y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.pointer.c1 f22822z;

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.material3.i6$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", f = "TimePicker.kt", i = {}, l = {1532}, m = "invokeSuspend", n = {}, s = {})
        static final class C0168a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f22824a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i6 f22825b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0168a(i6 i6Var, Continuation<? super C0168a> continuation) {
                super(2, continuation);
                this.f22825b = i6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0168a(this.f22825b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f22824a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (this.f22825b.f22816t) {
                        k kVar = this.f22825b.f22815s;
                        h80.f22464b.getClass();
                        kVar.d(h80.f22466d);
                    }
                    k kVar2 = this.f22825b.f22815s;
                    androidx.compose.animation.core.n<Float> nVar = this.f22825b.f22818v;
                    this.f22824a = 1;
                    if (kVar2.B(nVar, this) == coroutineSingletons) {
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
                return ((C0168a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1", f = "TimePicker.kt", i = {}, l = {1539}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n*L\n1537#1:2145\n1538#1:2148\n1537#1:2146\n1538#1:2149\n1537#1:2147\n1538#1:2150\n*E\n"})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f22826a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i6 f22827b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o0.g f22828c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(i6 i6Var, o0.g gVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f22827b = i6Var;
                this.f22828c = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f22827b, this.f22828c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f22826a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    i6 i6Var = this.f22827b;
                    i6Var.f22819w = Float.intBitsToFloat((int) (this.f22828c.B() >> 32)) + i6Var.f22819w;
                    i6 i6Var2 = this.f22827b;
                    i6Var2.f22820x = Float.intBitsToFloat((int) (this.f22828c.B() & 4294967295L)) + i6Var2.f22820x;
                    k kVar = this.f22827b.f22815s;
                    float fE1 = t70.E1(this.f22827b.f22820x - ((int) (this.f22827b.Ac() & 4294967295L)), this.f22827b.f22819w - ((int) (this.f22827b.Ac() >> 32)));
                    androidx.compose.animation.core.n nVar = this.f22827b.f22818v;
                    this.f22826a = 1;
                    if (k.D(kVar, fE1, nVar, false, this, 4, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                t70.O1(this.f22827b.f22815s, this.f22827b.f22819w, this.f22827b.f22820x, this.f22827b.Bc(), this.f22827b.Ac());
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(i6 i6Var) {
            kotlinx.coroutines.k.f(i6Var.Bb(), null, null, new C0168a(i6Var, null), 3, null);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(i6 i6Var, androidx.compose.ui.input.pointer.f0 f0Var, o0.g gVar) {
            kotlinx.coroutines.k.f(i6Var.Bb(), null, null, new b(i6Var, gVar, null), 3, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            final i6 i6Var = i6.this;
            Object objM = androidx.compose.foundation.gestures.x1.M(n0Var, null, new Function0() { // from class: androidx.compose.material3.g6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return i6.a.c(i6Var);
                }
            }, null, new Function2() { // from class: androidx.compose.material3.h6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i6.a.d(i6Var, (androidx.compose.ui.input.pointer.f0) obj, (o0.g) obj2);
                }
            }, continuation, 5, null);
            return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$1\n*L\n1504#1:2145\n1505#1:2148\n1504#1:2146\n1505#1:2149\n1504#1:2147\n1505#1:2150\n*E\n"})
        static final class a extends SuspendLambda implements Function3<androidx.compose.foundation.gestures.v3, o0.g, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f22830a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ long f22831b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i6 f22832c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i6 i6Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f22832c = i6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f22830a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                long j10 = this.f22831b;
                this.f22832c.f22819w = Float.intBitsToFloat((int) (j10 >> 32));
                this.f22832c.f22820x = Float.intBitsToFloat((int) (j10 & 4294967295L));
                return Unit.f107790a;
            }

            public final Object j(androidx.compose.foundation.gestures.v3 v3Var, long j10, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f22832c, continuation);
                aVar.f22831b = j10;
                return aVar.invokeSuspend(Unit.f107790a);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object r(androidx.compose.foundation.gestures.v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
                return j(v3Var, gVar.B(), continuation);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material3.i6$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TimePicker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2$1", f = "TimePicker.kt", i = {}, l = {1509}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n*L\n1510#1:2145\n1511#1:2148\n1510#1:2146\n1511#1:2149\n1510#1:2147\n1511#1:2150\n*E\n"})
        static final class C0169b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f22833a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i6 f22834b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o0.g f22835c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0169b(i6 i6Var, o0.g gVar, Continuation<? super C0169b> continuation) {
                super(2, continuation);
                this.f22834b = i6Var;
                this.f22835c = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0169b(this.f22834b, this.f22835c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f22833a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    k kVar = this.f22834b.f22815s;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f22835c.B() >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f22835c.B() & 4294967295L));
                    float fBc = this.f22834b.Bc();
                    boolean z10 = this.f22834b.f22816t;
                    long jAc = this.f22834b.Ac();
                    androidx.compose.animation.core.n nVar = this.f22834b.f22818v;
                    this.f22833a = 1;
                    if (t70.Q1(kVar, fIntBitsToFloat, fIntBitsToFloat2, fBc, z10, jAc, nVar, this) == coroutineSingletons) {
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
                return ((C0169b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(i6 i6Var, o0.g gVar) {
            kotlinx.coroutines.k.f(i6Var.Bb(), null, null, new C0169b(i6Var, gVar, null), 3, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            a aVar = new a(i6.this, null);
            final i6 i6Var = i6.this;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, aVar, new Function1() { // from class: androidx.compose.material3.j6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i6.b.b(i6Var, (o0.g) obj);
                }
            }, continuation, 3, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$updateNode$1", f = "TimePicker.kt", i = {}, l = {1581}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f22837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f22838c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k kVar, androidx.compose.animation.core.n<Float> nVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f22837b = kVar;
            this.f22838c = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f22837b, this.f22838c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22836a;
            if (i10 == 0) {
                ResultKt.n(obj);
                k kVar = this.f22837b;
                androidx.compose.animation.core.n<Float> nVar = this.f22838c;
                this.f22836a = 1;
                if (kVar.r(nVar, this) == coroutineSingletons) {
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

    public /* synthetic */ i6(k kVar, boolean z10, int i10, androidx.compose.animation.core.n nVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z10, i10, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final long Ac() {
        return ((androidx.compose.ui.unit.r) this.f22821y.getValue()).x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float Bc() {
        return (androidx.compose.ui.node.k.z(this).a().va(t70.f27480n) * r0.f8(this.f22815s.v())) / r0.f8(c0.b3.f66760a.b());
    }

    private final void Cc(long j10) {
        this.f22821y.setValue(androidx.compose.ui.unit.r.c(j10));
    }

    public final void Dc(@qd.l k kVar, boolean z10, int i10, @qd.l androidx.compose.animation.core.n<Float> nVar) {
        this.f22815s = kVar;
        this.f22816t = z10;
        this.f22818v = nVar;
        if (this.f22817u == i10) {
            return;
        }
        this.f22817u = i10;
        kotlinx.coroutines.k.f(Bb(), null, null, new c(kVar, nVar, null), 3, null);
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        this.f22822z.f7(sVar, uVar, j10);
        this.A.f7(sVar, uVar, j10);
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        this.f22822z.s4();
        this.A.s4();
    }

    @Override // androidx.compose.ui.node.f0, androidx.compose.ui.node.e1
    public void w(long j10) {
        Cc(androidx.compose.ui.unit.w.b(j10));
        this.f22815s.E(androidx.compose.ui.node.k.z(this).a().I4((int) (j10 >> 32)));
    }

    private i6(k kVar, boolean z10, int i10, androidx.compose.animation.core.n<Float> nVar) {
        this.f22815s = kVar;
        this.f22816t = z10;
        this.f22817u = i10;
        this.f22818v = nVar;
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f22821y = androidx.compose.runtime.y8.g(androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.r.f37256c), null, 2, null);
        androidx.compose.ui.input.pointer.c1 c1VarA = androidx.compose.ui.input.pointer.a1.a(new b());
        gc(c1VarA);
        this.f22822z = c1VarA;
        androidx.compose.ui.input.pointer.c1 c1VarA2 = androidx.compose.ui.input.pointer.a1.a(new a());
        gc(c1VarA2);
        this.A = c1VarA2;
    }
}