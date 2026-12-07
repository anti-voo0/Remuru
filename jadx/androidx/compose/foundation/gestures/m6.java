package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: UpdatableAnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JL\u0010\u000f\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\"\u0010&\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Landroidx/compose/foundation/gestures/m6;", "", "Landroidx/compose/animation/core/n;", "", "animationSpec", "<init>", "(Landroidx/compose/animation/core/n;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "valueDelta", "", "beforeFrame", "Lkotlin/Function0;", "afterFrame", "d", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/w4;", "Landroidx/compose/animation/core/r;", "a", "Landroidx/compose/animation/core/w4;", "vectorizedSpec", "", "b", "J", "lastFrameTime", "c", "Landroidx/compose/animation/core/r;", "lastVelocity", "", "Z", "isRunning", "e", "F", "g", "()F", "h", "(F)V", "value", "f", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nUpdatableAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatableAnimationState.kt\nandroidx/compose/foundation/gestures/UpdatableAnimationState\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,174:1\n51#2,4:175\n*S KotlinDebug\n*F\n+ 1 UpdatableAnimationState.kt\nandroidx/compose/foundation/gestures/UpdatableAnimationState\n*L\n90#1:175,4\n*E\n"})
public final class m6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f8859g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final float f8860h = 0.01f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.w4<androidx.compose.animation.core.r> f8862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8863b = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.r f8864c = f8861i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final a f8858f = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.r f8861i = new androidx.compose.animation.core.r(0.0f);

    /* JADX INFO: compiled from: UpdatableAnimationState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/gestures/m6$a;", "", "<init>", "()V", "", "", "b", "(F)Z", "Landroidx/compose/animation/core/r;", "ZeroVector", "Landroidx/compose/animation/core/r;", "a", "()Landroidx/compose/animation/core/r;", "VisibilityThreshold", "F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.animation.core.r a() {
            return m6.f8861i;
        }

        public final boolean b(float f10) {
            return Math.abs(f10) < 0.01f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: UpdatableAnimationState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", i = {0, 0, 0, 1}, l = {100, org.objectweb.asm.w.L2}, m = "animateToZero", n = {"beforeFrame", "afterFrame", "durationScale", "afterFrame"}, s = {"L$0", "L$1", "F$0", "L$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8870d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8872f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8870d = obj;
            this.f8872f |= Integer.MIN_VALUE;
            return m6.this.d(null, null, this);
        }
    }

    public m6(@qd.l androidx.compose.animation.core.n<Float> nVar) {
        this.f8862a = nVar.a(androidx.compose.animation.core.v4.P(FloatCompanionObject.f108300a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(m6 m6Var, float f10, Function1 function1, long j10) {
        if (m6Var.f8863b == Long.MIN_VALUE) {
            m6Var.f8863b = j10;
        }
        androidx.compose.animation.core.r rVar = new androidx.compose.animation.core.r(m6Var.f8866e);
        long jC = f10 == 0.0f ? m6Var.f8862a.c(new androidx.compose.animation.core.r(m6Var.f8866e), f8861i, m6Var.f8864c) : MathKt.N0((j10 - m6Var.f8863b) / f10);
        androidx.compose.animation.core.w4<androidx.compose.animation.core.r> w4Var = m6Var.f8862a;
        androidx.compose.animation.core.r rVar2 = f8861i;
        float f11 = ((androidx.compose.animation.core.r) w4Var.i(jC, rVar, rVar2, m6Var.f8864c)).f();
        m6Var.f8864c = (androidx.compose.animation.core.r) m6Var.f8862a.g(jC, rVar, rVar2, m6Var.f8864c);
        m6Var.f8863b = j10;
        float f12 = m6Var.f8866e - f11;
        m6Var.f8866e = f11;
        function1.invoke(Float.valueOf(f12));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(m6 m6Var, Function1 function1, long j10) {
        float f10 = m6Var.f8866e;
        m6Var.f8866e = 0.0f;
        function1.invoke(Float.valueOf(f10));
        return Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c6, code lost:
    
        if (androidx.compose.runtime.b4.a(r0.getContext()).z(r14, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: all -> 0x0033, PHI: r12 r13 r14
      0x0075: PHI (r12v4 float) = (r12v2 float), (r12v5 float) binds: [B:29:0x006f, B:36:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r13v8 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>) = 
      (r13v2 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
      (r13v9 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
     binds: [B:29:0x006f, B:36:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r14v16 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r14v8 kotlin.jvm.functions.Function0<kotlin.Unit>), (r14v17 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:29:0x006f, B:36:0x00a0] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002e, B:43:0x00c9, B:20:0x0048, B:35:0x009b, B:30:0x0075, B:32:0x007f, B:37:0x00a2, B:40:0x00ae), top: B:48:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002e, B:43:0x00c9, B:20:0x0048, B:35:0x009b, B:30:0x0075, B:32:0x007f, B:37:0x00a2, B:40:0x00ae), top: B:48:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[Catch: all -> 0x0033, PHI: r13 r14
      0x00a2: PHI (r13v3 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>) = 
      (r13v8 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
      (r13v9 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
     binds: [B:31:0x007d, B:36:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r14v11 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r14v16 kotlin.jvm.functions.Function0<kotlin.Unit>), (r14v17 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:31:0x007d, B:36:0x00a0] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002e, B:43:0x00c9, B:20:0x0048, B:35:0x009b, B:30:0x0075, B:32:0x007f, B:37:0x00a2, B:40:0x00ae), top: B:48:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0098 -> B:35:0x009b). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@qd.l Function1<? super Float, Unit> function1, @qd.l Function0<Unit> function0, @qd.l Continuation<? super Unit> continuation) {
        b bVar;
        final Function1<? super Float, Unit> function12;
        final float f10;
        Function0<Unit> function02;
        Function0<Unit> function03;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f8872f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8872f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f8870d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f8872f;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                if (this.f8865d) {
                    androidx.compose.foundation.internal.g.i("animateToZero called while previous animation is running");
                }
                androidx.compose.ui.h0 h0Var = (androidx.compose.ui.h0) bVar.getContext().e(androidx.compose.ui.h0.P);
                float fG0 = h0Var != null ? h0Var.g0() : 1.0f;
                this.f8865d = true;
                function12 = function1;
                f10 = fG0;
                function02 = function0;
                if (f8858f.b(this.f8866e)) {
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function03 = (Function0) bVar.f8867a;
                ResultKt.n(obj);
                function03.invoke();
                this.f8863b = Long.MIN_VALUE;
                this.f8864c = f8861i;
                this.f8865d = false;
                return Unit.f107790a;
            }
            f10 = bVar.f8869c;
            Function0<Unit> function04 = (Function0) bVar.f8868b;
            Function1<? super Float, Unit> function13 = (Function1) bVar.f8867a;
            ResultKt.n(obj);
            function02 = function04;
            function12 = function13;
            function02.invoke();
            if (f10 == 0.0f) {
                if (f8858f.b(this.f8866e)) {
                    Function1 function14 = new Function1() { // from class: androidx.compose.foundation.gestures.k6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return m6.e(this.f8834a, f10, function12, ((Long) obj2).longValue());
                        }
                    };
                    bVar.f8867a = function12;
                    bVar.f8868b = function02;
                    bVar.f8869c = f10;
                    bVar.f8872f = 1;
                    if (androidx.compose.runtime.b4.a(bVar.getContext()).z(function14, bVar) == coroutineSingletons) {
                    }
                    function02.invoke();
                    if (f10 == 0.0f) {
                    }
                }
                return coroutineSingletons;
            }
            function03 = function02;
            if (Math.abs(this.f8866e) != 0.0f) {
                Function1 function15 = new Function1() { // from class: androidx.compose.foundation.gestures.l6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return m6.f(this.f8847a, function12, ((Long) obj2).longValue());
                    }
                };
                bVar.f8867a = function03;
                bVar.f8868b = null;
                bVar.f8872f = 2;
            }
            this.f8863b = Long.MIN_VALUE;
            this.f8864c = f8861i;
            this.f8865d = false;
            return Unit.f107790a;
        } catch (Throwable th) {
            this.f8863b = Long.MIN_VALUE;
            this.f8864c = f8861i;
            this.f8865d = false;
            throw th;
        }
    }

    public final float g() {
        return this.f8866e;
    }

    public final void h(float f10) {
        this.f8866e = f10;
    }
}