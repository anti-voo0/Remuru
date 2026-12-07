package androidx.compose.material;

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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/material/ci;", "", "Landroidx/compose/foundation/m6;", "scrollState", "Lkotlinx/coroutines/r0;", "coroutineScope", "<init>", "(Landroidx/compose/foundation/m6;Lkotlinx/coroutines/r0;)V", "Landroidx/compose/material/fn;", "Landroidx/compose/ui/unit/e;", "density", "", "edgeOffset", "", "tabPositions", "b", "(Landroidx/compose/material/fn;Landroidx/compose/ui/unit/e;ILjava/util/List;)I", "selectedTab", "", "c", "(Landroidx/compose/ui/unit/e;ILjava/util/List;I)V", "a", "Landroidx/compose/foundation/m6;", "Lkotlinx/coroutines/r0;", "Ljava/lang/Integer;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.m6 f16526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f16527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Integer f16528c;

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ScrollableTabData$onLaidOut$1$1", f = "TabRow.kt", i = {}, l = {452}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16529a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f16531c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16531c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ci.this.new a(this.f16531c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16529a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.m6 m6Var = ci.this.f16526a;
                int i11 = this.f16531c;
                androidx.compose.animation.core.n nVar = xn.f19879b;
                this.f16529a = 1;
                if (m6Var.w(i11, nVar, this) == coroutineSingletons) {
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

    public ci(@qd.l androidx.compose.foundation.m6 m6Var, @qd.l kotlinx.coroutines.r0 r0Var) {
        this.f16526a = m6Var;
        this.f16527b = r0Var;
    }

    private final int b(fn fnVar, androidx.compose.ui.unit.e eVar, int i10, List<fn> list) {
        int iF8 = eVar.f8(((fn) CollectionsKt.u3(list)).b()) + i10;
        int iD = iF8 - this.f16526a.D();
        int iF82 = eVar.f8(fnVar.a()) - ((iD / 2) - (eVar.f8(fnVar.c()) / 2));
        int i11 = iF8 - iD;
        if (i11 < 0) {
            i11 = 0;
        }
        return RangesKt.I(iF82, 0, i11);
    }

    public final void c(@qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.l List<fn> list, int i11) {
        int iB;
        Integer num = this.f16528c;
        if (num != null && num.intValue() == i11) {
            return;
        }
        this.f16528c = Integer.valueOf(i11);
        fn fnVar = (fn) CollectionsKt.b3(list, i11);
        if (fnVar == null || this.f16526a.E() == (iB = b(fnVar, eVar, i10, list))) {
            return;
        }
        kotlinx.coroutines.k.f(this.f16527b, null, null, new a(iB, null), 3, null);
    }
}