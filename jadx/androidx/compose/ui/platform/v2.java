package androidx.compose.ui.platform;

import android.content.Context;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0018¨\u0006$"}, d2 = {"Landroidx/compose/ui/platform/v2;", "Landroidx/compose/ui/h0;", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", "Lkotlinx/coroutines/m2;", "v", "()Lkotlinx/coroutines/m2;", "a", "Landroid/content/Context;", "Lkotlinx/coroutines/r0;", "b", "Lkotlinx/coroutines/r0;", "j", "()Lkotlinx/coroutines/r0;", "n", "(Lkotlinx/coroutines/r0;)V", "coroutineScope", "", "<set-?>", "c", "Landroidx/compose/runtime/b5;", "m", "()F", "s", "(F)V", "_scaleFactor", "d", "Lkotlinx/coroutines/m2;", "l", "q", "(Lkotlinx/coroutines/m2;)V", "job", "g0", "scaleFactor", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowRecomposer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/MotionDurationScaleImpl\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,450:1\n80#2:451\n113#2,2:452\n*S KotlinDebug\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/MotionDurationScaleImpl\n*L\n427#1:451\n427#1:452,2\n*E\n"})
final class v2 implements androidx.compose.ui.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f35729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.r0 f35730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f35731c = androidx.compose.runtime.a6.b(1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f35732d;

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.MotionDurationScaleImpl$startObservingSystemScaleFactor$1", f = "WindowRecomposer.android.kt", i = {}, l = {446}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.x0<Float> f35734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v2 f35735c;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.v2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowRecomposer.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "scaleFactor", "", "a", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
        static final class C0272a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ v2 f35736a;

            C0272a(v2 v2Var) {
                this.f35736a = v2Var;
            }

            public final Object a(float f10, Continuation<? super Unit> continuation) {
                this.f35736a.s(f10);
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Number) obj).floatValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlinx.coroutines.flow.x0<Float> x0Var, v2 v2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35734b = x0Var;
            this.f35735c = v2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35734b, this.f35735c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35733a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.x0<Float> x0Var = this.f35734b;
                C0272a c0272a = new C0272a(this.f35735c);
                this.f35733a = 1;
                if (x0Var.collect(c0272a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public v2(@qd.l Context context) {
        this.f35729a = context;
    }

    private final float m() {
        return this.f35731c.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(float f10) {
        this.f35731c.A(f10);
    }

    private final kotlinx.coroutines.m2 v() {
        kotlinx.coroutines.flow.x0 x0VarF = x5.f(this.f35729a);
        s(((Number) x0VarF.getValue()).floatValue());
        kotlinx.coroutines.r0 r0Var = this.f35730b;
        if (r0Var != null) {
            return kotlinx.coroutines.k.f(r0Var, null, null, new a(x0VarF, this, null), 3, null);
        }
        throw new IllegalStateException("MotionDurationScale scale factor requested before recomposer loop start");
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
        return CoroutineContext.Element.DefaultImpls.c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.m
    public <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // androidx.compose.ui.h0
    public float g0() {
        if (this.f35732d == null) {
            this.f35732d = v();
        }
        return this.f35731c.d();
    }

    @qd.m
    public final kotlinx.coroutines.r0 j() {
        return this.f35730b;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
    }

    @qd.m
    public final kotlinx.coroutines.m2 l() {
        return this.f35732d;
    }

    public final void n(@qd.m kotlinx.coroutines.r0 r0Var) {
        this.f35730b = r0Var;
    }

    public final void q(@qd.m kotlinx.coroutines.m2 m2Var) {
        this.f35732d = m2Var;
    }
}