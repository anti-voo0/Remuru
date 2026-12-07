package androidx.compose.foundation.gestures;

import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001Bi\u0012`\u0010\f\u001a\\\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2'\u0010\u0016\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011¢\u0006\u0002\b\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018Rq\u0010\f\u001a\\\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/foundation/gestures/y0;", "Landroidx/compose/foundation/gestures/b6;", "Lkotlin/Function4;", "Lo0/g;", "Lkotlin/ParameterName;", "name", "centroid", "", "zoomChange", "panChange", "rotationChange", "", "onTransformation", "<init>", "(Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/z4;", "transformPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/u5;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function4;", "g", "()Lkotlin/jvm/functions/Function4;", "b", "Landroidx/compose/foundation/gestures/u5;", "transformScope", "Landroidx/compose/foundation/a5;", "Landroidx/compose/foundation/a5;", "transformMutex", "Landroidx/compose/runtime/e5;", "", "d", "Landroidx/compose/runtime/e5;", "isTransformingState", "()Z", "isTransformInProgress", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y0 implements b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function4<o0.g, Float, o0.g, Float, Unit> f9448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u5 f9449b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.a5 f9450c = new androidx.compose.foundation.a5();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<Boolean> f9451d = y8.g(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2", f = "TransformableState.kt", i = {}, l = {691}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9452a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.z4 f9454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<u5, Continuation<? super Unit>, Object> f9455d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.y0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransformableState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2$1", f = "TransformableState.kt", i = {}, l = {694}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0068a extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f9456a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f9457b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ y0 f9458c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<u5, Continuation<? super Unit>, Object> f9459d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0068a(y0 y0Var, Function2<? super u5, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0068a> continuation) {
                super(2, continuation);
                this.f9458c = y0Var;
                this.f9459d = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0068a c0068a = new C0068a(this.f9458c, this.f9459d, continuation);
                c0068a.f9457b = obj;
                return c0068a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f9456a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        u5 u5Var = (u5) this.f9457b;
                        this.f9458c.f9451d.setValue(Boolean.TRUE);
                        Function2<u5, Continuation<? super Unit>, Object> function2 = this.f9459d;
                        this.f9456a = 1;
                        if (function2.invoke(u5Var, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    this.f9458c.f9451d.setValue(Boolean.FALSE);
                    return Unit.f107790a;
                } catch (Throwable th) {
                    this.f9458c.f9451d.setValue(Boolean.FALSE);
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
                return ((C0068a) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.foundation.z4 z4Var, Function2<? super u5, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9454c = z4Var;
            this.f9455d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y0.this.new a(this.f9454c, this.f9455d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9452a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.a5 a5Var = y0.this.f9450c;
                u5 u5Var = y0.this.f9449b;
                androidx.compose.foundation.z4 z4Var = this.f9454c;
                C0068a c0068a = new C0068a(y0.this, this.f9455d, null);
                this.f9452a = 1;
                if (a5Var.f(u5Var, z4Var, c0068a, this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/foundation/gestures/y0$b", "Landroidx/compose/foundation/gestures/u5;", "", "zoomChange", "Lo0/g;", "panChange", "rotationChange", "", "a", "(FJF)V", "centroid", "b", "(JFJF)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements u5 {
        b() {
        }

        @Override // androidx.compose.foundation.gestures.u5
        public void a(float f10, long j10, float f11) {
            o0.g.f114490b.getClass();
            b(o0.g.f114493e, f10, j10, f11);
        }

        @Override // androidx.compose.foundation.gestures.u5
        public void b(long j10, float f10, long j11, float f11) {
            y0.this.g().H(o0.g.d(j10), Float.valueOf(f10), o0.g.d(j11), Float.valueOf(f11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y0(@qd.l Function4<? super o0.g, ? super Float, ? super o0.g, ? super Float, Unit> function4) {
        this.f9448a = function4;
    }

    @Override // androidx.compose.foundation.gestures.b6
    public boolean b() {
        return this.f9451d.getValue().booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.b6
    @qd.m
    public Object c(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function2<? super u5, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new a(z4Var, function2, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.l
    public final Function4<o0.g, Float, o0.g, Float, Unit> g() {
        return this.f9448a;
    }
}