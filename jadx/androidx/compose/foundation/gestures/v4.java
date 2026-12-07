package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/gestures/v4;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroidx/compose/foundation/gestures/c4;", "scrollingLogic", "", "enabled", "<init>", "(Landroidx/compose/foundation/gestures/c4;Z)V", "Lo0/g;", "consumed", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/foundation/gestures/c4;", "b", "()Landroidx/compose/foundation/gestures/c4;", "Z", "()Z", "c", "(Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class v4 implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9184c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c4 f9185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9186b;

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", i = {0}, l = {1008}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f9187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9188b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9190d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9188b = obj;
            this.f9190d |= Integer.MIN_VALUE;
            return v4.this.M0(0L, 0L, this);
        }
    }

    public v4(@qd.l c4 c4Var, boolean z10) {
        this.f9185a = c4Var;
        this.f9186b = z10;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long L2(long j10, long j11, int i10) {
        if (this.f9186b) {
            return this.f9185a.c(j11);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object M0(long j10, long j11, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        a aVar;
        long jP;
        long jV;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9190d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9190d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objA = aVar.f9188b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f9190d;
        if (i11 == 0) {
            ResultKt.n(objA);
            if (!this.f9186b) {
                androidx.compose.ui.unit.d0.f37227b.getClass();
                jP = androidx.compose.ui.unit.d0.f37228c;
                return androidx.compose.ui.unit.d0.b(jP);
            }
            if (this.f9185a.b()) {
                androidx.compose.ui.unit.d0.f37227b.getClass();
                jV = androidx.compose.ui.unit.d0.f37228c;
                jP = androidx.compose.ui.unit.d0.p(j11, jV);
                return androidx.compose.ui.unit.d0.b(jP);
            }
            c4 c4Var = this.f9185a;
            aVar.f9187a = j11;
            aVar.f9190d = 1;
            objA = c4Var.a(j11, aVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = aVar.f9187a;
            ResultKt.n(objA);
        }
        jV = ((androidx.compose.ui.unit.d0) objA).v();
        jP = androidx.compose.ui.unit.d0.p(j11, jV);
        return androidx.compose.ui.unit.d0.b(jP);
    }

    public final boolean a() {
        return this.f9186b;
    }

    @qd.l
    public final c4 b() {
        return this.f9185a;
    }

    public final void c(boolean z10) {
        this.f9186b = z10;
    }
}