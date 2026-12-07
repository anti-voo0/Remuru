package androidx.work.impl.constraints.controllers;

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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.h0;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.flow.k;
import qd.l;

/* JADX INFO: compiled from: ContraintControllers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168$X¤\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroidx/work/impl/constraints/controllers/a;", "T", "Landroidx/work/impl/constraints/controllers/d;", "Landroidx/work/impl/constraints/trackers/g;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/g;)V", "value", "", "g", "(Ljava/lang/Object;)Z", "Landroidx/work/e;", "constraints", "Lkotlinx/coroutines/flow/i;", "Landroidx/work/impl/constraints/b;", "a", "(Landroidx/work/e;)Lkotlinx/coroutines/flow/i;", "Landroidx/work/impl/model/x;", "workSpec", "b", "(Landroidx/work/impl/model/x;)Z", "Landroidx/work/impl/constraints/trackers/g;", "", "e", "()I", "f", "()V", "reason", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a<T> implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final androidx.work.impl.constraints.trackers.g<T> f65225a;

    /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContraintControllers.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/channels/j0;", "Landroidx/work/impl/constraints/b;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class C0648a extends SuspendLambda implements Function2<j0<? super androidx.work.impl.constraints.b>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f65227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<T> f65228c;

        /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContraintControllers.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "", "d", "()V"}, k = 3, mv = {1, 8, 0})
        static final class C0649a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a<T> f65229b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f65230c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0649a(a<T> aVar, b bVar) {
                super(0);
                this.f65229b = aVar;
                this.f65230c = bVar;
            }

            public final void d() {
                ((a) this.f65229b).f65225a.g(this.f65230c);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.a$a$b */
        /* JADX INFO: compiled from: ContraintControllers.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/work/impl/constraints/controllers/a$a$b", "Landroidx/work/impl/constraints/a;", "newValue", "", "a", "(Ljava/lang/Object;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class b implements androidx.work.impl.constraints.a<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a<T> f65231a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j0<androidx.work.impl.constraints.b> f65232b;

            /* JADX WARN: Multi-variable type inference failed */
            b(a<T> aVar, j0<? super androidx.work.impl.constraints.b> j0Var) {
                this.f65231a = aVar;
                this.f65232b = j0Var;
            }

            @Override // androidx.work.impl.constraints.a
            public void a(T t10) {
                this.f65232b.c().n(this.f65231a.g(t10) ? new b.C0646b(this.f65231a.e()) : b.a.f65218a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0648a(a<T> aVar, Continuation<? super C0648a> continuation) {
            super(2, continuation);
            this.f65228c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0648a c0648a = new C0648a(this.f65228c, continuation);
            c0648a.f65227b = obj;
            return c0648a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65226a;
            if (i10 == 0) {
                ResultKt.n(obj);
                j0 j0Var = (j0) this.f65227b;
                a<T> aVar = this.f65228c;
                b bVar = new b(aVar, j0Var);
                ((a) aVar).f65225a.c(bVar);
                C0649a c0649a = new C0649a(this.f65228c, bVar);
                this.f65226a = 1;
                if (h0.b(j0Var, c0649a, this) == coroutineSingletons) {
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
            return ((C0648a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public a(@l androidx.work.impl.constraints.trackers.g<T> tracker) {
        Intrinsics.p(tracker, "tracker");
        this.f65225a = tracker;
    }

    protected static /* synthetic */ void f() {
    }

    @Override // androidx.work.impl.constraints.controllers.d
    @l
    public kotlinx.coroutines.flow.i<androidx.work.impl.constraints.b> a(@l androidx.work.e constraints) {
        Intrinsics.p(constraints, "constraints");
        return k.r(new C0648a(this, null));
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(@l x workSpec) {
        Intrinsics.p(workSpec, "workSpec");
        return c(workSpec) && g(this.f65225a.f());
    }

    protected abstract int e();

    protected boolean g(T t10) {
        return false;
    }
}