package coil3.compose;

import androidx.compose.runtime.a9;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.o0;

/* JADX INFO: compiled from: ConstraintsSizeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcoil3/compose/m;", "Lcoil3/size/k;", "Landroidx/compose/ui/layout/t0;", "<init>", "()V", "Lcoil3/size/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "l", "(J)V", "Lkotlinx/coroutines/flow/h0;", "Lkotlinx/coroutines/flow/h0;", "latestConstraints", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m implements coil3.size.k, t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f68846b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.h0<androidx.compose.ui.unit.c> f68847a = o0.b(1, 0, kotlinx.coroutines.channels.j.DROP_OLDEST, 2, null);

    /* JADX INFO: compiled from: ConstraintsSizeResolver.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.compose.ConstraintsSizeResolver", f = "ConstraintsSizeResolver.kt", i = {}, l = {38}, m = "size", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f68848a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68850c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f68848a = obj;
            this.f68850c |= Integer.MIN_VALUE;
            return m.this.a(this);
        }
    }

    /* JADX INFO: compiled from: ConstraintsSizeResolver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/c;", "it", "", "<anonymous>", "(Landroidx/compose/ui/unit/c;)Z"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.compose.ConstraintsSizeResolver$size$2", f = "ConstraintsSizeResolver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<androidx.compose.ui.unit.c, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f68852b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f68852b = ((androidx.compose.ui.unit.c) obj).x();
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(androidx.compose.ui.unit.c cVar, Continuation<? super Boolean> continuation) {
            return j(cVar.x(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f68851a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.valueOf(!androidx.compose.ui.unit.c.v(this.f68852b));
        }

        public final Object j(long j10, Continuation<? super Boolean> continuation) {
            return ((b) create(androidx.compose.ui.unit.c.a(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil3.size.k
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l Continuation<? super coil3.size.i> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f68850c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f68850c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objV0 = aVar.f68848a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f68850c;
        if (i11 == 0) {
            ResultKt.n(objV0);
            kotlinx.coroutines.flow.h0<androidx.compose.ui.unit.c> h0Var = this.f68847a;
            b bVar = new b(2, null);
            aVar.f68850c = 1;
            objV0 = kotlinx.coroutines.flow.k.v0(h0Var, bVar, aVar);
            if (objV0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objV0);
        }
        return coil3.compose.internal.i.t(((androidx.compose.ui.unit.c) objV0).x());
    }

    @Override // androidx.compose.ui.layout.t0
    @qd.l
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        this.f68847a.e(androidx.compose.ui.unit.c.a(j10));
        final t2 t2VarZ0 = e1Var.Z0(j10);
        return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: coil3.compose.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m.k(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final void l(long j10) {
        this.f68847a.e(androidx.compose.ui.unit.c.a(j10));
    }
}