package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0012\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/st;", "", "Landroidx/compose/foundation/m6;", "scrollState", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/animation/core/z0;", "", "animationSpec", "<init>", "(Landroidx/compose/foundation/m6;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/z0;)V", "Landroidx/compose/material3/f30;", "Landroidx/compose/ui/unit/e;", "density", "", "edgeOffset", "", "tabPositions", "c", "(Landroidx/compose/material3/f30;Landroidx/compose/ui/unit/e;ILjava/util/List;)I", "selectedTab", "", "d", "(Landroidx/compose/ui/unit/e;ILjava/util/List;I)V", "a", "Landroidx/compose/foundation/m6;", "b", "Lkotlinx/coroutines/r0;", "Landroidx/compose/animation/core/z0;", "Ljava/lang/Integer;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class st {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.m6 f27237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f27238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<Float> f27239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Integer f27240d;

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ScrollableTabData$onLaidOut$1$1", f = "TabRow.kt", i = {}, l = {1156}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27241a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f27243c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27243c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return st.this.new a(this.f27243c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27241a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.m6 m6Var = st.this.f27237a;
                int i11 = this.f27243c;
                androidx.compose.animation.core.z0 z0Var = st.this.f27239c;
                this.f27241a = 1;
                if (m6Var.w(i11, z0Var, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public st(@qd.l androidx.compose.foundation.m6 m6Var, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f27237a = m6Var;
        this.f27238b = r0Var;
        this.f27239c = z0Var;
    }

    private final int c(f30 f30Var, androidx.compose.ui.unit.e eVar, int i10, List<f30> list) {
        int iF8 = eVar.f8(((f30) CollectionsKt.u3(list)).c()) + i10;
        int iD = iF8 - this.f27237a.D();
        int iF82 = eVar.f8(f30Var.b()) - ((iD / 2) - (eVar.f8(f30Var.d()) / 2));
        int i11 = iF8 - iD;
        if (i11 < 0) {
            i11 = 0;
        }
        return RangesKt.I(iF82, 0, i11);
    }

    public final void d(@qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.l List<f30> list, int i11) {
        int iC;
        Integer num = this.f27240d;
        if (num != null && num.intValue() == i11) {
            return;
        }
        this.f27240d = Integer.valueOf(i11);
        f30 f30Var = (f30) CollectionsKt.b3(list, i11);
        if (f30Var == null || this.f27237a.E() == (iC = c(f30Var, eVar, i10, list))) {
            return;
        }
        kotlinx.coroutines.k.f(this.f27238b, null, null, new a(iC, null), 3, null);
    }
}