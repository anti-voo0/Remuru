package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.annotation.x0;
import androidx.work.d0;
import androidx.work.impl.constraints.b;
import androidx.work.impl.model.x;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.channels.h0;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;
import qd.l;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/work/impl/constraints/d;", "Landroidx/work/impl/constraints/controllers/d;", "Landroid/net/ConnectivityManager;", "connManager", "", "timeoutMs", "<init>", "(Landroid/net/ConnectivityManager;J)V", "Landroidx/work/e;", "constraints", "Lkotlinx/coroutines/flow/i;", "Landroidx/work/impl/constraints/b;", "a", "(Landroidx/work/e;)Lkotlinx/coroutines/flow/i;", "Landroidx/work/impl/model/x;", "workSpec", "", "c", "(Landroidx/work/impl/model/x;)Z", "b", "Landroid/net/ConnectivityManager;", "J", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(28)
public final class d implements androidx.work.impl.constraints.controllers.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final ConnectivityManager f65244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f65245b;

    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroidx/work/impl/constraints/b;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", i = {}, l = {w.f117701m3}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<j0<? super androidx.work.impl.constraints.b>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f65247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.e f65248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f65249d;

        /* JADX INFO: renamed from: androidx.work.impl.constraints.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
        static final class C0650a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f65250b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0650a(Function0<Unit> function0) {
                super(0);
                this.f65250b = function0;
            }

            public final void d() {
                this.f65250b.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/impl/constraints/b;", "it", "", "d", "(Landroidx/work/impl/constraints/b;)V"}, k = 3, mv = {1, 8, 0})
        static final class b extends Lambda implements Function1<androidx.work.impl.constraints.b, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m2 f65251b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j0<androidx.work.impl.constraints.b> f65252c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(m2 m2Var, j0<? super androidx.work.impl.constraints.b> j0Var) {
                super(1);
                this.f65251b = m2Var;
                this.f65252c = j0Var;
            }

            public final void d(androidx.work.impl.constraints.b it) {
                Intrinsics.p(it, "it");
                m2.a.b(this.f65251b, null, 1, null);
                this.f65252c.n(it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.work.impl.constraints.b bVar) {
                d(bVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$timeoutJob$1", f = "WorkConstraintsTracker.kt", i = {}, l = {w.J2}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65253a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f65254b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j0<androidx.work.impl.constraints.b> f65255c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(d dVar, j0<? super androidx.work.impl.constraints.b> j0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f65254b = dVar;
                this.f65255c = j0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f65254b, this.f65255c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f65253a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    long j10 = this.f65254b.f65245b;
                    this.f65253a = 1;
                    if (c1.b(j10, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                d0 d0VarE = d0.e();
                String unused = j.f65273a;
                long unused2 = this.f65254b.f65245b;
                d0VarE.getClass();
                this.f65255c.n(new b.C0646b(7));
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.work.e eVar, d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65248c = eVar;
            this.f65249d = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f65248c, this.f65249d, continuation);
            aVar.f65247b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65246a;
            if (i10 == 0) {
                ResultKt.n(obj);
                j0 j0Var = (j0) this.f65247b;
                NetworkRequest networkRequestD = this.f65248c.d();
                if (networkRequestD == null) {
                    m0.a.a(j0Var.c(), null, 1, null);
                    return Unit.f107790a;
                }
                b bVar = new b(kotlinx.coroutines.k.f(j0Var, null, null, new c(this.f65249d, j0Var, null), 3, null), j0Var);
                C0650a c0650a = new C0650a(Build.VERSION.SDK_INT >= 30 ? h.f65260a.c(this.f65249d.f65244a, networkRequestD, bVar) : androidx.work.impl.constraints.c.f65220b.a(this.f65249d.f65244a, networkRequestD, bVar));
                this.f65246a = 1;
                if (h0.b(j0Var, c0650a, this) == coroutineSingletons) {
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
        public final Object invoke(j0<? super androidx.work.impl.constraints.b> j0Var, Continuation<? super Unit> continuation) {
            return ((a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public d(@l ConnectivityManager connManager, long j10) {
        Intrinsics.p(connManager, "connManager");
        this.f65244a = connManager;
        this.f65245b = j10;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    @l
    public kotlinx.coroutines.flow.i<b> a(@l androidx.work.e constraints) {
        Intrinsics.p(constraints, "constraints");
        return kotlinx.coroutines.flow.k.r(new a(constraints, this, null));
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(@l x workSpec) {
        Intrinsics.p(workSpec, "workSpec");
        if (c(workSpec)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean c(@l x workSpec) {
        Intrinsics.p(workSpec, "workSpec");
        return workSpec.f65626j.d() != null;
    }

    public /* synthetic */ d(ConnectivityManager connectivityManager, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectivityManager, (i10 & 2) != 0 ? 1000L : j10);
    }
}