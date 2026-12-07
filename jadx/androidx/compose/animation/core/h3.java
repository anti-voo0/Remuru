package androidx.compose.animation.core;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SuspendAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a`\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000f26\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0098\u0001\u0010\u0017\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00152\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018\u001ay\u0010\u001f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0086@¢\u0006\u0004\b\u001f\u0010 \u001ao\u0010\"\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0086@¢\u0006\u0004\b\"\u0010#\u001au\u0010(\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$2\b\b\u0002\u0010'\u001a\u00020&2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0080@¢\u0006\u0004\b(\u0010)\u001aY\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010*\"\u0004\b\u0001\u0010\u0012\"\b\b\u0002\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020$2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(+\u0012\u0004\u0012\u00028\u00000\u001cH\u0082@¢\u0006\u0004\b-\u0010.\u001aC\u00100\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019H\u0000¢\u0006\u0004\b0\u00101\u001a\u008c\u0001\u00104\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010+\u001a\u00020&2\u0006\u00102\u001a\u00020\u00002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0002¢\u0006\u0004\b4\u00105\u001a\u008c\u0001\u00107\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010+\u001a\u00020&2\u0006\u00106\u001a\u00020&2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0002¢\u0006\u0004\b7\u00108\"\u0018\u00102\u001a\u00020\u0000*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006<"}, d2 = {"", "initialValue", "targetValue", "initialVelocity", "Landroidx/compose/animation/core/n;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "velocity", "", "block", "l", "(FFFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/b1;", "x", "(FFLandroidx/compose/animation/core/b1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "typeConverter", "n", "(Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/p;", "", "sequentialAnimation", "Lkotlin/Function1;", "Landroidx/compose/animation/core/m;", "Lkotlin/ExtensionFunctionType;", "C", "(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/g0;", "y", "(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/g;", "animation", "", "startTimeNanos", "m", "(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/g;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "frameTimeNanos", "onFrame", "F", "(Landroidx/compose/animation/core/g;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "K", "(Landroidx/compose/animation/core/m;Landroidx/compose/animation/core/p;)V", "durationScale", "anim", "I", "(Landroidx/compose/animation/core/m;JFLandroidx/compose/animation/core/g;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;)V", "playTimeNanos", "H", "(Landroidx/compose/animation/core/m;JJLandroidx/compose/animation/core/g;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/coroutines/CoroutineContext;", "J", "(Lkotlin/coroutines/CoroutineContext;)F", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSuspendAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendAnimation.kt\nandroidx/compose/animation/core/SuspendAnimationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n*L\n1#1,363:1\n1#2:364\n53#3,4:365\n*S KotlinDebug\n*F\n+ 1 SuspendAnimation.kt\nandroidx/compose/animation/core/SuspendAnimationKt\n*L\n312#1:365,4\n*E\n"})
public final class h3 {

    /* JADX INFO: compiled from: SuspendAnimation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {231, 280}, m = "animate", n = {"$this$animate", "animation", "block", "lateInitScope", "$this$animate", "animation", "block", "lateInitScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class a<T, V extends v> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f6638c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f6639d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f6640e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6641f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f6640e = obj;
            this.f6641f |= Integer.MIN_VALUE;
            return h3.m(null, null, 0L, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Function2 function2, m mVar) {
        function2.invoke(mVar.g(), Float.valueOf(((r) mVar.i()).f()));
        return Unit.f107790a;
    }

    private static final Unit B(m mVar) {
        return Unit.f107790a;
    }

    @qd.m
    public static final <T, V extends v> Object C(@qd.l p<T, V> pVar, T t10, @qd.l n<T> nVar, boolean z10, @qd.l Function1<? super m<T, V>, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        Object objM = m(pVar, new i3(nVar, pVar.z(), pVar.getValue(), t10, pVar.Q()), z10 ? pVar.w() : Long.MIN_VALUE, function1, continuation);
        return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Unit.f107790a;
    }

    public static /* synthetic */ Object D(p pVar, Object obj, n nVar, boolean z10, Function1 function1, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            nVar = o.r(0.0f, 0.0f, null, 7, null);
        }
        n nVar2 = nVar;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            function1 = new g3();
        }
        return C(pVar, obj, nVar2, z11, function1, continuation);
    }

    private static final Unit E(m mVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <R, T, V extends v> Object F(g<T, V> gVar, final Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
        return gVar.b() ? g1.c(function1, continuation) : androidx.compose.runtime.b4.f(new Function1() { // from class: androidx.compose.animation.core.e3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h3.G(function1, ((Long) obj).longValue());
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object G(Function1 function1, long j10) {
        return function1.invoke(Long.valueOf(j10));
    }

    private static final <T, V extends v> void H(m<T, V> mVar, long j10, long j11, g<T, V> gVar, p<T, V> pVar, Function1<? super m<T, V>, Unit> function1) {
        mVar.l(j10);
        mVar.n(gVar.g(j11));
        mVar.o(gVar.i(j11));
        if (gVar.d(j11)) {
            mVar.k(mVar.c());
            mVar.m(false);
        }
        K(mVar, pVar);
        function1.invoke(mVar);
    }

    private static final <T, V extends v> void I(m<T, V> mVar, long j10, float f10, g<T, V> gVar, p<T, V> pVar, Function1<? super m<T, V>, Unit> function1) {
        H(mVar, j10, f10 == 0.0f ? gVar.e() : (long) ((j10 - mVar.d()) / f10), gVar, pVar, function1);
    }

    public static final float J(@qd.l CoroutineContext coroutineContext) {
        androidx.compose.ui.h0 h0Var = (androidx.compose.ui.h0) coroutineContext.e(androidx.compose.ui.h0.P);
        float fG0 = h0Var != null ? h0Var.g0() : 1.0f;
        if (!(fG0 >= 0.0f)) {
            d2.e("negative scale factor");
        }
        return fG0;
    }

    public static final <T, V extends v> void K(@qd.l m<T, V> mVar, @qd.l p<T, V> pVar) {
        pVar.b0(mVar.g());
        w.f(pVar.Q(), mVar.i());
        pVar.Y(mVar.b());
        pVar.Z(mVar.c());
        pVar.a0(mVar.j());
    }

    public static Unit b(m mVar) {
        return Unit.f107790a;
    }

    public static Unit f(m mVar) {
        return Unit.f107790a;
    }

    public static Unit i(m mVar) {
        return Unit.f107790a;
    }

    @qd.m
    public static final Object l(float f10, float f11, float f12, @qd.l n<Float> nVar, @qd.l Function2<? super Float, ? super Float, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objN = n(v4.P(FloatCompanionObject.f108300a), new Float(f10), new Float(f11), new Float(f12), nVar, function2, continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, androidx.compose.animation.core.m] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T, V extends v> Object m(@qd.l final p<T, V> pVar, @qd.l g<T, V> gVar, long j10, @qd.l final Function1<? super m<T, V>, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        final Ref.ObjectRef objectRef;
        final p<T, V> pVar2;
        p<T, V> pVar3;
        final float fJ;
        Ref.ObjectRef objectRef2;
        Function1<? super m<T, V>, Unit> function12;
        m mVar;
        m mVar2;
        Function1 function13;
        final g<T, V> gVar2 = gVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f6641f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f6641f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        a aVar2 = aVar;
        Object obj = aVar2.f6640e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f6641f;
        if (i11 == 0) {
            ResultKt.n(obj);
            final T tG = gVar2.g(0L);
            final v vVarI = gVar2.i(0L);
            objectRef = new Ref.ObjectRef();
            if (j10 == Long.MIN_VALUE) {
                try {
                    fJ = J(aVar2.getContext());
                    pVar2 = pVar;
                } catch (CancellationException e10) {
                    e = e10;
                    pVar2 = pVar;
                }
                try {
                    Function1 function14 = new Function1() { // from class: androidx.compose.animation.core.x2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return h3.t(objectRef, tG, gVar2, vVarI, pVar2, fJ, function1, ((Long) obj2).longValue());
                        }
                    };
                    objectRef2 = objectRef;
                    try {
                        aVar2.f6636a = pVar2;
                        aVar2.f6637b = gVar2;
                        aVar2.f6638c = function1;
                        aVar2.f6639d = objectRef2;
                        aVar2.f6641f = 1;
                        if (F(gVar2, function14, aVar2) != coroutineSingletons) {
                            pVar3 = pVar2;
                            function12 = function1;
                            objectRef = objectRef2;
                        }
                        return coroutineSingletons;
                    } catch (CancellationException e11) {
                        e = e11;
                        pVar3 = pVar2;
                        objectRef = objectRef2;
                        mVar = (m) objectRef.f108336a;
                        if (mVar != null) {
                            mVar.m(false);
                        }
                        mVar2 = (m) objectRef.f108336a;
                        if (mVar2 != null && mVar2.c() == pVar3.w()) {
                            pVar3.a0(false);
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    pVar3 = pVar2;
                    mVar = (m) objectRef.f108336a;
                    if (mVar != null) {
                    }
                    mVar2 = (m) objectRef.f108336a;
                    if (mVar2 != null) {
                    }
                    throw e;
                }
            }
            objectRef2 = objectRef;
            try {
                ?? r12 = (T) new m(tG, gVar2.f(), vVarI, j10, gVar2.c(), j10, true, new Function0() { // from class: androidx.compose.animation.core.y2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return h3.v(pVar);
                    }
                });
                I(r12, j10, J(aVar2.getContext()), gVar2, pVar, function1);
                objectRef2.f108336a = r12;
                pVar3 = pVar;
                gVar2 = gVar;
                function12 = function1;
                objectRef = objectRef2;
            } catch (CancellationException e13) {
                e = e13;
                pVar3 = pVar;
                objectRef = objectRef2;
                mVar = (m) objectRef.f108336a;
                if (mVar != null) {
                }
                mVar2 = (m) objectRef.f108336a;
                if (mVar2 != null) {
                    pVar3.a0(false);
                }
                throw e;
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aVar2.f6639d;
            function12 = (Function1) aVar2.f6638c;
            gVar2 = (g) aVar2.f6637b;
            pVar3 = (p) aVar2.f6636a;
            try {
                ResultKt.n(obj);
            } catch (CancellationException e14) {
                e = e14;
                mVar = (m) objectRef.f108336a;
                if (mVar != null) {
                }
                mVar2 = (m) objectRef.f108336a;
                if (mVar2 != null) {
                }
                throw e;
            }
        }
        do {
            T t10 = objectRef.f108336a;
            Intrinsics.m(t10);
            if (!((m) t10).j()) {
                return Unit.f107790a;
            }
            final float fJ2 = J(aVar2.getContext());
            final Ref.ObjectRef objectRef3 = objectRef;
            final Function1<? super m<T, V>, Unit> function15 = function12;
            final g<T, V> gVar3 = gVar2;
            final p<T, V> pVar4 = pVar3;
            try {
                function13 = new Function1() { // from class: androidx.compose.animation.core.z2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return h3.w(objectRef3, fJ2, gVar3, pVar4, function15, ((Long) obj2).longValue());
                    }
                };
                objectRef = objectRef3;
                gVar2 = gVar3;
                pVar3 = pVar4;
                function12 = function15;
                aVar2.f6636a = pVar3;
                aVar2.f6637b = gVar2;
                aVar2.f6638c = function12;
                aVar2.f6639d = objectRef;
                aVar2.f6641f = 2;
            } catch (CancellationException e15) {
                e = e15;
                objectRef = objectRef3;
                pVar3 = pVar4;
                mVar = (m) objectRef.f108336a;
                if (mVar != null) {
                }
                mVar2 = (m) objectRef.f108336a;
                if (mVar2 != null) {
                }
                throw e;
            }
        } while (F(gVar2, function13, aVar2) != coroutineSingletons);
        return coroutineSingletons;
    }

    @qd.m
    public static final <T, V extends v> Object n(@qd.l final b4<T, V> b4Var, T t10, T t11, @qd.m T t12, @qd.l n<T> nVar, @qd.l final Function2<? super T, ? super T, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        v vVarC;
        if (t12 == null || (vVarC = (v) b4Var.a().invoke(t12)) == null) {
            vVarC = ((v) b4Var.a().invoke(t10)).c();
        }
        v vVar = vVarC;
        Object objP = p(new p(b4Var, t10, vVar, 0L, 0L, false, 56, null), new i3(nVar, b4Var, t10, t11, vVar), 0L, new Function1() { // from class: androidx.compose.animation.core.c3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h3.r(function2, b4Var, (m) obj);
            }
        }, continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    public static /* synthetic */ Object o(float f10, float f11, float f12, n nVar, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            nVar = o.r(0.0f, 0.0f, null, 7, null);
        }
        return l(f10, f11, f12, nVar, function2, continuation);
    }

    public static /* synthetic */ Object p(p pVar, g gVar, long j10, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = Long.MIN_VALUE;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            function1 = new f3();
        }
        return m(pVar, gVar, j11, function1, continuation);
    }

    public static /* synthetic */ Object q(b4 b4Var, Object obj, Object obj2, Object obj3, n nVar, Function2 function2, Continuation continuation, int i10, Object obj4) {
        if ((i10 & 8) != 0) {
            obj3 = null;
        }
        if ((i10 & 16) != 0) {
            nVar = o.r(0.0f, 0.0f, null, 7, null);
        }
        return n(b4Var, obj, obj2, obj3, nVar, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function2 function2, b4 b4Var, m mVar) {
        function2.invoke(mVar.g(), b4Var.b().invoke(mVar.i()));
        return Unit.f107790a;
    }

    private static final Unit s(m mVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, androidx.compose.animation.core.m] */
    public static final Unit t(Ref.ObjectRef objectRef, Object obj, g gVar, v vVar, final p pVar, float f10, Function1 function1, long j10) {
        ?? mVar = new m(obj, gVar.f(), vVar, j10, gVar.c(), j10, true, new Function0() { // from class: androidx.compose.animation.core.b3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h3.u(pVar);
            }
        });
        I(mVar, j10, f10, gVar, pVar, function1);
        objectRef.f108336a = mVar;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(p pVar) {
        pVar.a0(false);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(p pVar) {
        pVar.a0(false);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w(Ref.ObjectRef objectRef, float f10, g gVar, p pVar, Function1 function1, long j10) {
        T t10 = objectRef.f108336a;
        Intrinsics.m(t10);
        I((m) t10, j10, f10, gVar, pVar, function1);
        return Unit.f107790a;
    }

    @qd.m
    public static final Object x(float f10, float f11, @qd.l b1 b1Var, @qd.l final Function2<? super Float, ? super Float, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objP = p(q.c(f10, f11, 0L, 0L, false, 28, null), k.c(b1Var, f10, f11), 0L, new Function1() { // from class: androidx.compose.animation.core.d3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h3.A(function2, (m) obj);
            }
        }, continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    @qd.m
    public static final <T, V extends v> Object y(@qd.l p<T, V> pVar, @qd.l g0<T> g0Var, boolean z10, @qd.l Function1<? super m<T, V>, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        Object objM = m(pVar, new f0((g0) g0Var, (b4<T, v>) pVar.z(), (Object) pVar.getValue(), pVar.Q()), z10 ? pVar.w() : Long.MIN_VALUE, function1, continuation);
        return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Unit.f107790a;
    }

    public static /* synthetic */ Object z(p pVar, g0 g0Var, boolean z10, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            function1 = new a3();
        }
        return y(pVar, g0Var, z10, function1, continuation);
    }
}