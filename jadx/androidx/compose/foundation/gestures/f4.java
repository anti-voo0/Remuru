package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.f4;
import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import o0.g;

/* JADX INFO: compiled from: Scrollable2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u001aI\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u0010\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001c\u001a\u00020\u0017*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/l4;", "state", "", "enabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "g", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/l4;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/i5;", "Lo0/g;", "offset", "i", "(Landroidx/compose/foundation/gestures/i5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/x3;", "a", "Landroidx/compose/foundation/gestures/x3;", "NoOpScrollScope", "Landroidx/compose/ui/unit/d0;", "", "f", "(J)F", "magnitude", "e", "angle", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final x3 f8450a = new a();

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/f4$a", "Landroidx/compose/foundation/gestures/x3;", "Lo0/g;", "delta", "a", "(J)J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements x3 {
        a() {
        }

        @Override // androidx.compose.foundation.gestures.x3
        public long a(long j10) {
            return j10;
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DKt", f = "Scrollable2D.kt", i = {0}, l = {514}, m = "semanticsScrollBy-d-4ec7I", n = {"previousValue"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8453c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8452b = obj;
            this.f8453c |= Integer.MIN_VALUE;
            return f4.i(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DKt$semanticsScrollBy$2", f = "Scrollable2D.kt", i = {}, l = {515}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f8456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f8457d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, Ref.LongRef longRef, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8456c = j10;
            this.f8457d = longRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.LongRef longRef, m3 m3Var, o0.g gVar, o0.g gVar2) {
            long jV = o0.g.v(gVar.B(), longRef.f108335a);
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            longRef.f108335a = o0.g.w(longRef.f108335a, m3Var.b(jV, androidx.compose.ui.input.nestedscroll.g.f33760c));
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f8456c, this.f8457d, continuation);
            cVar.f8455b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8454a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final m3 m3Var = (m3) this.f8455b;
                g.a aVar = o0.g.f114490b;
                androidx.compose.animation.core.b4 b4VarR = androidx.compose.animation.core.v4.R(aVar);
                aVar.getClass();
                o0.g gVarD = o0.g.d(o0.g.f114491c);
                o0.g gVarD2 = o0.g.d(this.f8456c);
                final Ref.LongRef longRef = this.f8457d;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.gestures.g4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return f4.c.n(longRef, m3Var, (o0.g) obj2, (o0.g) obj3);
                    }
                };
                this.f8454a = 1;
                if (androidx.compose.animation.core.h3.q(b4VarR, gVarD, gVarD2, null, null, function2, this, 24, null) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
            return ((c) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(long j10) {
        return (float) Math.atan2(androidx.compose.ui.unit.d0.n(j10), androidx.compose.ui.unit.d0.l(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(long j10) {
        double d10 = 2;
        return (float) Math.sqrt(((float) Math.pow(androidx.compose.ui.unit.d0.l(j10), d10)) + ((float) Math.pow(androidx.compose.ui.unit.d0.n(j10), d10)));
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @qd.l l4 l4Var, boolean z10, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar) {
        return g0Var.w3(new e4(l4Var, f5Var, z10, y2Var, jVar));
    }

    public static /* synthetic */ androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, l4 l4Var, boolean z10, androidx.compose.foundation.f5 f5Var, y2 y2Var, androidx.compose.foundation.interaction.j jVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return g(g0Var, l4Var, z10, (i10 & 4) != 0 ? null : f5Var, (i10 & 8) != 0 ? null : y2Var, (i10 & 16) != 0 ? null : jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i(i5 i5Var, long j10, Continuation<? super o0.g> continuation) {
        b bVar;
        Ref.LongRef longRef;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f8453c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8453c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f8452b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f8453c;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            o0.g.f114490b.getClass();
            longRef2.f108335a = o0.g.f114491c;
            androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.Default;
            Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> cVar = new c(j10, longRef2, null);
            bVar.f8451a = longRef2;
            bVar.f8453c = 1;
            if (i5Var.A(z4Var, cVar, bVar) == obj2) {
                return obj2;
            }
            longRef = longRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) bVar.f8451a;
            ResultKt.n(obj);
        }
        return o0.g.d(longRef.f108335a);
    }
}