package androidx.compose.foundation.gestures;

import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scrollable2DState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JA\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072'\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t¢\u0006\u0002\b\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/gestures/w0;", "Landroidx/compose/foundation/gestures/l4;", "Lkotlin/Function1;", "Lo0/g;", "onDelta", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/x3;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "f", "(J)J", "offset", "", "e", "(J)Z", "a", "Lkotlin/jvm/functions/Function1;", "i", "()Lkotlin/jvm/functions/Function1;", "b", "Landroidx/compose/foundation/gestures/x3;", "scrollScope", "Landroidx/compose/foundation/a5;", "Landroidx/compose/foundation/a5;", "scrollMutex", "Landroidx/compose/runtime/e5;", "d", "Landroidx/compose/runtime/e5;", "isScrollingState", "()Z", "isScrollInProgress", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class w0 implements l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<o0.g, o0.g> f9195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x3 f9196b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.a5 f9197c = new androidx.compose.foundation.a5();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<Boolean> f9198d = y8.g(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: Scrollable2DState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultScrollable2DState$scroll$2", f = "Scrollable2DState.kt", i = {}, l = {org.objectweb.asm.w.G2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9199a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.z4 f9201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<x3, Continuation<? super Unit>, Object> f9202d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.w0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Scrollable2DState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/x3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/x3;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultScrollable2DState$scroll$2$1", f = "Scrollable2DState.kt", i = {}, l = {org.objectweb.asm.w.J2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0066a extends SuspendLambda implements Function2<x3, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f9203a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f9204b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ w0 f9205c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<x3, Continuation<? super Unit>, Object> f9206d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0066a(w0 w0Var, Function2<? super x3, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0066a> continuation) {
                super(2, continuation);
                this.f9205c = w0Var;
                this.f9206d = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0066a c0066a = new C0066a(this.f9205c, this.f9206d, continuation);
                c0066a.f9204b = obj;
                return c0066a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f9203a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        x3 x3Var = (x3) this.f9204b;
                        this.f9205c.f9198d.setValue(Boolean.TRUE);
                        Function2<x3, Continuation<? super Unit>, Object> function2 = this.f9206d;
                        this.f9203a = 1;
                        if (function2.invoke(x3Var, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    this.f9205c.f9198d.setValue(Boolean.FALSE);
                    return Unit.f107790a;
                } catch (Throwable th) {
                    this.f9205c.f9198d.setValue(Boolean.FALSE);
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(x3 x3Var, Continuation<? super Unit> continuation) {
                return ((C0066a) create(x3Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.foundation.z4 z4Var, Function2<? super x3, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9201c = z4Var;
            this.f9202d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w0.this.new a(this.f9201c, this.f9202d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9199a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.a5 a5Var = w0.this.f9197c;
                x3 x3Var = w0.this.f9196b;
                androidx.compose.foundation.z4 z4Var = this.f9201c;
                C0066a c0066a = new C0066a(w0.this, this.f9202d, null);
                this.f9199a = 1;
                if (a5Var.f(x3Var, z4Var, c0066a, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Scrollable2DState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/w0$b", "Landroidx/compose/foundation/gestures/x3;", "Lo0/g;", "delta", "a", "(J)J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScrollable2DState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2DState.kt\nandroidx/compose/foundation/gestures/DefaultScrollable2DState$scrollScope$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,165:1\n65#2:166\n69#2:169\n60#3:167\n70#3:170\n23#4:168\n*S KotlinDebug\n*F\n+ 1 Scrollable2DState.kt\nandroidx/compose/foundation/gestures/DefaultScrollable2DState$scrollScope$1\n*L\n133#1:166\n133#1:169\n133#1:167\n133#1:170\n133#1:168\n*E\n"})
    public static final class b implements x3 {
        b() {
        }

        @Override // androidx.compose.foundation.gestures.x3
        public long a(long j10) {
            if (!Float.isNaN(Float.intBitsToFloat((int) (j10 >> 32))) && !Float.isNaN(Float.intBitsToFloat((int) (4294967295L & j10)))) {
                return w0.this.i().invoke(o0.g.d(j10)).B();
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w0(@qd.l Function1<? super o0.g, o0.g> function1) {
        this.f9195a = function1;
    }

    @Override // androidx.compose.foundation.gestures.l4
    public boolean a() {
        return this.f9198d.getValue().booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.l4
    @qd.m
    public Object c(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function2<? super x3, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new a(z4Var, function2, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.gestures.l4
    public boolean e(long j10) {
        return true;
    }

    @Override // androidx.compose.foundation.gestures.l4
    public long f(long j10) {
        return this.f9195a.invoke(o0.g.d(j10)).B();
    }

    @qd.l
    public final Function1<o0.g, o0.g> i() {
        return this.f9195a;
    }
}