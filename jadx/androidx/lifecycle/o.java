package androidx.lifecycle;

import java.time.Duration;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080@¢\u0006\u0004\b\u0005\u0010\u0006\u001a^\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2-\u0010\u0011\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\\\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\b\u001a\u00020\u00072-\u0010\u0011\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018*`\b\u0000\u0010\u001a\u001a\u0004\b\u0000\u0010\u0000\")\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b¢\u0006\u0002\b\u00102)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b¢\u0006\u0002\b\u0010¨\u0006\u001b"}, d2 = {"T", "Landroidx/lifecycle/z0;", "Landroidx/lifecycle/v0;", "source", "Landroidx/lifecycle/t;", "a", "(Landroidx/lifecycle/z0;Landroidx/lifecycle/v0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/x0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "d", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)Landroidx/lifecycle/v0;", "Ljava/time/Duration;", "timeout", "b", "(Ljava/time/Duration;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Landroidx/lifecycle/v0;", "J", "DEFAULT_TIMEOUT", "Block", "lifecycle-livedata_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f46884a = 5000;

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/lifecycle/t;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/lifecycle/t;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super t>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0<T> f46886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v0<T> f46887c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z0<T> z0Var, v0<T> v0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46886b = z0Var;
            this.f46887c = v0Var;
        }

        public static Unit j(z0 z0Var, Object obj) {
            z0Var.r(obj);
            return Unit.f107790a;
        }

        private static final Unit n(z0 z0Var, Object obj) {
            z0Var.r(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46886b, this.f46887c, continuation);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f46885a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            final z0<T> z0Var = this.f46886b;
            z0Var.s(this.f46887c, new b(new Function1() { // from class: androidx.lifecycle.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    z0Var.r(obj2);
                    return Unit.f107790a;
                }
            }));
            return new t(this.f46887c, this.f46886b);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super t> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements c1, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f46888a;

        b(Function1 function) {
            Intrinsics.p(function, "function");
            this.f46888a = function;
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof c1) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f46888a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.c1
        public final /* synthetic */ void onChanged(Object obj) {
            this.f46888a.invoke(obj);
        }
    }

    @qd.m
    public static final <T> Object a(@qd.l z0<T> z0Var, @qd.l v0<T> v0Var, @qd.l Continuation<? super t> continuation) {
        return kotlinx.coroutines.i.h(kotlinx.coroutines.j1.e().U0(), new a(z0Var, v0Var, null), continuation);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.x0(26)
    public static final <T> v0<T> b(@qd.l Duration timeout, @qd.l CoroutineContext context, @qd.l Function2<? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.p(timeout, "timeout");
        Intrinsics.p(context, "context");
        Intrinsics.p(block, "block");
        d.f46721a.getClass();
        return new m(context, timeout.toMillis(), block);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.x0(26)
    public static final <T> v0<T> c(@qd.l Duration timeout, @qd.l Function2<? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.p(timeout, "timeout");
        Intrinsics.p(block, "block");
        return g(timeout, null, block, 2, null);
    }

    @JvmOverloads
    @qd.l
    public static final <T> v0<T> d(@qd.l CoroutineContext context, long j10, @qd.l Function2<? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.p(context, "context");
        Intrinsics.p(block, "block");
        return new m(context, j10, block);
    }

    @JvmOverloads
    @qd.l
    public static final <T> v0<T> e(@qd.l CoroutineContext context, @qd.l Function2<? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.p(context, "context");
        Intrinsics.p(block, "block");
        return h(context, 0L, block, 2, null);
    }

    @JvmOverloads
    @qd.l
    public static final <T> v0<T> f(@qd.l Function2<? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.p(block, "block");
        return h(null, 0L, block, 3, null);
    }

    public static /* synthetic */ v0 g(Duration duration, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        return b(duration, coroutineContext, function2);
    }

    public static /* synthetic */ v0 h(CoroutineContext coroutineContext, long j10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 2) != 0) {
            j10 = 5000;
        }
        return d(coroutineContext, j10, function2);
    }
}