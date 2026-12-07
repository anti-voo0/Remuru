package coil3.util;

import androidx.lifecycle.d0;
import androidx.lifecycle.n0;
import androidx.lifecycle.o0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: lifecycles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/d0;", "", "a", "(Landroidx/lifecycle/d0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/n0;", "observer", "b", "(Landroidx/lifecycle/d0;Landroidx/lifecycle/n0;)V", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nlifecycles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 lifecycles.kt\ncoil3/util/LifecyclesKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n351#2,11:42\n1#3:53\n*S KotlinDebug\n*F\n+ 1 lifecycles.kt\ncoil3/util/LifecyclesKt\n*L\n21#1:42,11\n*E\n"})
public final class u {

    /* JADX INFO: compiled from: lifecycles.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.util.LifecyclesKt", f = "lifecycles.kt", i = {0, 0}, l = {42}, m = "awaitStarted", n = {"$this$awaitStarted", "observer"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f69663d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f69662c = obj;
            this.f69663d |= Integer.MIN_VALUE;
            return u.a(null, this);
        }
    }

    /* JADX INFO: compiled from: lifecycles.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"coil3/util/u$b", "Landroidx/lifecycle/p;", "Landroidx/lifecycle/o0;", "owner", "", "onStart", "(Landroidx/lifecycle/o0;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements androidx.lifecycle.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<Unit> f69664a;

        /* JADX WARN: Multi-variable type inference failed */
        b(kotlinx.coroutines.n<? super Unit> nVar) {
            this.f69664a = nVar;
        }

        @Override // androidx.lifecycle.p
        public void onStart(o0 o0Var) {
            kotlinx.coroutines.n<Unit> nVar = this.f69664a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.lifecycle.n0, coil3.util.u$b] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@qd.l androidx.lifecycle.d0 d0Var, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        androidx.lifecycle.d0 d0Var2;
        Ref.ObjectRef objectRef;
        Throwable th;
        androidx.lifecycle.d0 d0Var3;
        n0 n0Var;
        n0 n0Var2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f69663d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f69663d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f69662c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f69663d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aVar.f69661b;
            d0Var2 = (androidx.lifecycle.d0) aVar.f69660a;
            try {
                ResultKt.n(obj);
                d0Var3 = d0Var2;
                n0Var2 = (n0) objectRef.f108336a;
                if (n0Var2 != null) {
                    d0Var3.g(n0Var2);
                }
                return Unit.f107790a;
            } catch (Throwable th2) {
                th = th2;
                n0Var = (n0) objectRef.f108336a;
                if (n0Var != null) {
                }
                throw th;
            }
        }
        ResultKt.n(obj);
        if (d0Var.d().c(d0.b.STARTED)) {
            return Unit.f107790a;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            aVar.f69660a = d0Var;
            aVar.f69661b = objectRef2;
            aVar.f69663d = 1;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(aVar), 1);
            pVar.j0();
            ?? bVar = new b(pVar);
            objectRef2.f108336a = bVar;
            d0Var.c(bVar);
            if (pVar.x() == coroutineSingletons) {
                return coroutineSingletons;
            }
            d0Var3 = d0Var;
            objectRef = objectRef2;
            n0Var2 = (n0) objectRef.f108336a;
            if (n0Var2 != null) {
            }
            return Unit.f107790a;
        } catch (Throwable th3) {
            d0Var2 = d0Var;
            objectRef = objectRef2;
            th = th3;
            n0Var = (n0) objectRef.f108336a;
            if (n0Var != null) {
                d0Var2.g(n0Var);
            }
            throw th;
        }
    }

    public static final void b(@qd.l androidx.lifecycle.d0 d0Var, @qd.l n0 n0Var) {
        d0Var.g(n0Var);
        d0Var.c(n0Var);
    }
}