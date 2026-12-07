package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.b4;
import androidx.compose.animation.core.v4;
import androidx.compose.runtime.snapshots.m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: LazyLayoutScrollDeltaBetweenPasses.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u0003R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/foundation/lazy/layout/v1;", "", "<init>", "()V", "", "delta", "Landroidx/compose/ui/unit/e;", "density", "Lkotlinx/coroutines/r0;", "coroutineScope", "", "g", "(FLandroidx/compose/ui/unit/e;Lkotlinx/coroutines/r0;)V", "f", "Lkotlinx/coroutines/m2;", "a", "Lkotlinx/coroutines/m2;", "b", "()Lkotlinx/coroutines/m2;", "e", "(Lkotlinx/coroutines/m2;)V", "job", "Landroidx/compose/animation/core/p;", "Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/p;", "_scrollDeltaBetweenPasses", "c", "()F", "scrollDeltaBetweenPasses", "", "d", "()Z", "isActive", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyLayoutScrollDeltaBetweenPasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutScrollDeltaBetweenPasses.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutScrollDeltaBetweenPasses\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,95:1\n1#2:96\n614#3,7:97\n*S KotlinDebug\n*F\n+ 1 LazyLayoutScrollDeltaBetweenPasses.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutScrollDeltaBetweenPasses\n*L\n68#1:97,7\n*E\n"})
public final class v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11674c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f11675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r> f11676b;

    /* JADX INFO: compiled from: LazyLayoutScrollDeltaBetweenPasses.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1", f = "LazyLayoutScrollDeltaBetweenPasses.kt", i = {}, l = {org.objectweb.asm.w.f117724r1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11677a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v1.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11677a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.p pVar = v1.this.f11676b;
                Float f10 = new Float(0.0f);
                androidx.compose.animation.core.s2 s2VarR = androidx.compose.animation.core.o.r(0.0f, 400.0f, new Float(0.5f), 1, null);
                this.f11677a = 1;
                if (androidx.compose.animation.core.h3.D(pVar, f10, s2VarR, true, null, this, 8, null) == coroutineSingletons) {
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

    public v1() {
        b4 b4VarP = v4.P(FloatCompanionObject.f108300a);
        Float fValueOf = Float.valueOf(0.0f);
        this.f11676b = androidx.compose.animation.core.q.d(b4VarP, fValueOf, fValueOf, 0L, 0L, false, 56, null);
    }

    @qd.m
    public final kotlinx.coroutines.m2 b() {
        return this.f11675a;
    }

    public final float c() {
        return ((Number) this.f11676b.getValue()).floatValue();
    }

    public final boolean d() {
        return !(((Number) this.f11676b.getValue()).floatValue() == 0.0f);
    }

    public final void e(@qd.m kotlinx.coroutines.m2 m2Var) {
        this.f11675a = m2Var;
    }

    public final void f() {
        kotlinx.coroutines.m2 m2Var = this.f11675a;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f11676b = new androidx.compose.animation.core.p<>(v4.P(FloatCompanionObject.f108300a), Float.valueOf(0.0f), null, 0L, 0L, false, 60, null);
    }

    public final void g(float f10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l kotlinx.coroutines.r0 r0Var) {
        if (f10 <= eVar.va(w1.f11680a)) {
            return;
        }
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            float fFloatValue = ((Number) this.f11676b.getValue()).floatValue();
            kotlinx.coroutines.m2 m2Var = this.f11675a;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            if (this.f11676b.X()) {
                this.f11676b = androidx.compose.animation.core.q.g(this.f11676b, fFloatValue - f10, 0.0f, 0L, 0L, false, 30, null);
            } else {
                this.f11676b = new androidx.compose.animation.core.p<>(v4.P(FloatCompanionObject.f108300a), Float.valueOf(-f10), null, 0L, 0L, false, 60, null);
            }
            this.f11675a = kotlinx.coroutines.k.f(r0Var, null, null, new a(null), 3, null);
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }
}