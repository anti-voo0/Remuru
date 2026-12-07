package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DeferredTargetAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R/\u0010\u0019\u001a\u0004\u0018\u00018\u00002\b\u0010\u0012\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\t\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u001e\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016R\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/animation/core/j0;", "T", "Landroidx/compose/animation/core/v;", "V", "", "Landroidx/compose/animation/core/b4;", "vectorConverter", "<init>", "(Landroidx/compose/animation/core/b4;)V", "target", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/animation/core/z0;", "animationSpec", "g", "(Ljava/lang/Object;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/z0;)Ljava/lang/Object;", "a", "Landroidx/compose/animation/core/b4;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "d", "()Ljava/lang/Object;", "f", "(Ljava/lang/Object;)V", "_pendingTarget", "Landroidx/compose/animation/core/c;", "c", "Landroidx/compose/animation/core/c;", "animatable", "pendingTarget", "", "e", "()Z", "isIdle", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@w0
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDeferredTargetAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeferredTargetAnimation.kt\nandroidx/compose/animation/core/DeferredTargetAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n85#2:91\n117#2,2:92\n1#3:94\n*S KotlinDebug\n*F\n+ 1 DeferredTargetAnimation.kt\nandroidx/compose/animation/core/DeferredTargetAnimation\n*L\n51#1:91\n51#1:92,2\n*E\n"})
public final class j0<T, V extends v> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6664d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b4<T, V> f6665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6666b = y8.g(null, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private c<T, V> f6667c;

    /* JADX INFO: compiled from: DeferredTargetAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1", f = "DeferredTargetAnimation.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c<T, V> f6669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j0<T, V> f6670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ T f6671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z0<T> f6672e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c<T, V> cVar, j0<T, V> j0Var, T t10, z0<T> z0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f6669b = cVar;
            this.f6670c = j0Var;
            this.f6671d = t10;
            this.f6672e = z0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6669b, this.f6670c, this.f6671d, this.f6672e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6668a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!Intrinsics.g(this.f6669b.s(), j0.a(this.f6670c))) {
                    c<T, V> cVar = this.f6669b;
                    T t10 = this.f6671d;
                    z0<T> z0Var = this.f6672e;
                    this.f6668a = 1;
                    if (c.i(cVar, t10, z0Var, null, null, this, 12, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    public j0(@qd.l b4<T, V> b4Var) {
        this.f6665a = b4Var;
    }

    public static final Object a(j0 j0Var) {
        return j0Var.f6666b.getValue();
    }

    private final T c() {
        c<T, V> cVar = this.f6667c;
        if (cVar != null) {
            return (T) cVar.s();
        }
        return null;
    }

    private final T d() {
        return this.f6666b.getValue();
    }

    private final void f(T t10) {
        this.f6666b.setValue(t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object h(j0 j0Var, Object obj, kotlinx.coroutines.r0 r0Var, z0 z0Var, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            z0Var = o.r(0.0f, 0.0f, null, 7, null);
        }
        return j0Var.g(obj, r0Var, z0Var);
    }

    @qd.m
    public final T b() {
        return this.f6666b.getValue();
    }

    public final boolean e() {
        if (!Intrinsics.g(this.f6666b.getValue(), c())) {
            return false;
        }
        c<T, V> cVar = this.f6667c;
        return cVar == null || !cVar.y();
    }

    public final T g(T t10, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l z0<T> z0Var) {
        T t11;
        c<T, V> cVar;
        f(t10);
        c<T, V> cVar2 = this.f6667c;
        if (cVar2 == null) {
            t11 = t10;
            c<T, V> cVar3 = new c<>(t11, this.f6665a, null, null, 12, null);
            this.f6667c = cVar3;
            cVar = cVar3;
        } else {
            t11 = t10;
            cVar = cVar2;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new a(cVar, this, t11, z0Var, null), 3, null);
        return (T) cVar.v();
    }
}